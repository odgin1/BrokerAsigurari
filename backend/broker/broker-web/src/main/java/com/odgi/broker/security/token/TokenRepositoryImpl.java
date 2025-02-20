package com.odgi.broker.security.token;

import com.odgi.broker.security.user.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import javax.sql.DataSource;

public class TokenRepositoryImpl implements TokenRepository {

  private final DataSource dataSource;

  public TokenRepositoryImpl(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  @Override
  public List<Token> findAllValidTokenByUser(String userId) {
    List<Token> tokens = new ArrayList<>();
    String query = "SELECT t.* FROM token t inner join _user u on t.user_id = u.id WHERE t.user_id = ? AND (t.expired = false OR t.revoked = false)";

    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
      pstmt.setString(1, userId);
      try (ResultSet rs = pstmt.executeQuery()) {
        while (rs.next()) {
          tokens.add(mapRowToToken(rs));
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return tokens;
  }

  @Override
  public Optional<Token> findByToken(String tokenValue) {
    String query = "SELECT * FROM token WHERE token = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
      pstmt.setString(1, tokenValue);
      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          return Optional.of(mapRowToToken(rs));
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return Optional.empty();
  }

  @Override
  public void saveNew(Token token) {
    String uuid = UUID.randomUUID().toString();
    save(uuid, token);
  }

  @Override
  public void save(Token token) {
    if (token.id() == null) {
      throw new IllegalArgumentException("Token must have an ID");
    }
    save(token.id(), token);
  }

  @Override
  public void saveAll(List<Token> tokens) {
    List<Token> newTokens = new ArrayList<>();
    List<Token> existingTokens = new ArrayList<>();

    for (Token token : tokens) {
      if (token.id() == null) {
        newTokens.add(token);
      } else {
        existingTokens.add(token);
      }
    }

    try {
      try (Connection conn = getConnection()) {
        // Insert new tokens
        if (!newTokens.isEmpty()) {
          String insertQuery = "INSERT INTO token (id, token, token_type, revoked, expired, user_id) VALUES (?, ?, ?, ?, ?, ?)";
          try (PreparedStatement stmt = conn.prepareStatement(insertQuery)) {
            for (Token token : newTokens) {
              stmt.setString(1, UUID.randomUUID().toString());
              stmt.setString(2, token.token());
              stmt.setString(3, token.tokenType().name());
              stmt.setBoolean(4, token.revoked());
              stmt.setBoolean(5, token.expired());
              stmt.setString(6, token.getUserModel().getId());
              stmt.addBatch();
            }
            stmt.executeBatch();
          }
        }
        if (!existingTokens.isEmpty()) {
          try {
            // Update existing tokens
            String updateQuery = "UPDATE token SET token = ?, token_type = ?, revoked = ?, expired = ?, user_id = ? WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(updateQuery)) {
              for (Token token : existingTokens) {
                stmt.setString(1, token.token());
                stmt.setString(2, token.tokenType().name());
                stmt.setBoolean(3, token.revoked());
                stmt.setBoolean(4, token.expired());
                stmt.setString(5, token.getUserModel().getId());
                stmt.setString(6, token.id());
                stmt.addBatch();
              }
              stmt.executeBatch();
            }
          } finally {
            conn.close();
          }
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  private void save(String id, Token token) {
    String query = "INSERT INTO token (id, token, token_type, revoked, expired, user_id) VALUES (?, ?, ?, ?, ?, ?)";
    try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
      stmt.setString(1, id);
      stmt.setString(2, token.token());
      stmt.setString(3, token.tokenType().name());
      stmt.setBoolean(4, token.revoked());
      stmt.setBoolean(5, token.expired());
      stmt.setString(6, token.getUserModel().getId());
      stmt.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  private Token mapRowToToken(ResultSet rs) throws SQLException {
    String id = rs.getString("id");
    String tokenValue = rs.getString("token");
    boolean revoked = rs.getBoolean("revoked");
    boolean expired = rs.getBoolean("expired");
    String userId = rs.getString("user_id");
    User user = new User();
    user.setId(userId);
    return new Token(id, tokenValue, revoked, expired, user);
  }

  private Connection getConnection() throws SQLException {
    return dataSource.getConnection();
  }

}
