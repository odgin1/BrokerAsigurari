package com.odgi.broker.security.user;

import com.odgi.broker.security.token.Token;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.sql.DataSource;

public class UserRepositoryImpl implements UserRepository {

  private final DataSource dataSource;

  public UserRepositoryImpl(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  @Override
  public Optional<User> findByEmail(String email) {
    String query = "SELECT * FROM _user WHERE email = ?";
    try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
      stmt.setString(1, email);
      try (ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
          User user = mapRowToUser(rs);
          return Optional.of(user);
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return Optional.empty();
  }

  @Override
  public User save(User user) {
    String query = "INSERT INTO _user (id, firstname, lastname, email, password, role) VALUES (?, ?, ?, ?, ?, ?)";
    try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
      stmt.setString(1, user.getId());
      stmt.setString(2, user.getFirstname());
      stmt.setString(3, user.getLastname());
      stmt.setString(4, user.getEmail());
      stmt.setString(5, user.getPassword());
      stmt.setString(6, user.getRole().name());
      stmt.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return user;
  }

  @Override
  public User update(User user) {
    String query = "UPDATE _user " +
      "SET firstname = ?, lastname = ?, email = ?, password = ?, role = ? " +
      "WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
      stmt.setString(1, user.getFirstname());
      stmt.setString(2, user.getLastname());
      stmt.setString(3, user.getEmail());
      stmt.setString(4, user.getPassword());
      stmt.setString(5, user.getRole().name());
      stmt.setString(6, user.getId());

      stmt.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return user;
  }

  @Override
  public List<Token> getTokens(String userId) {
    return fetchTokensLazily(userId);
  }

  private User mapRowToUser(ResultSet rs) throws SQLException {
    User user = new User();
    user.setId(rs.getString("id"));
    user.setFirstname(rs.getString("firstname"));
    user.setLastname(rs.getString("lastname"));
    user.setEmail(rs.getString("email"));
    user.setPassword(rs.getString("password"));
    user.setRole(Role.valueOf(rs.getString("role")));
    return user;
  }

  private List<Token> fetchTokensLazily(String userId) {
    List<Token> tokens = new ArrayList<>();
    String query = "SELECT token, revoked, expired FROM token WHERE user_id = ?";
    try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {

      stmt.setString(1, userId);
      try (ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
          String tokenValue = rs.getString("token");
          boolean revoked = rs.getBoolean("revoked");
          boolean expired = rs.getBoolean("expired");
          tokens.add(new Token(tokenValue, revoked, expired, null));
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return tokens;
  }

  private Connection getConnection() throws SQLException {
    return dataSource.getConnection();
  }

}
