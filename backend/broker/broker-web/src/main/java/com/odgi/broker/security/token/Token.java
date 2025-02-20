package com.odgi.broker.security.token;

import com.odgi.broker.security.user.User;
import java.util.Objects;

public final class Token {

  private String id;
  private final String token;
  private final TokenType tokenType;
  private boolean revoked;
  private boolean expired;
  private final User user;

  public Token(String token, boolean revoked, boolean expired, User user) {
    this.token = token;
    this.revoked = revoked;
    this.expired = expired;
    this.user = user;
    this.tokenType = TokenType.BEARER;
  }

  public Token(String id, String token, boolean revoked, boolean expired, User user) {
    this.id = id;
    this.token = token;
    this.revoked = revoked;
    this.expired = expired;
    this.user = user;
    this.tokenType = TokenType.BEARER;
  }

  public String id() {
    return id;
  }

  public String token() {
    return token;
  }

  public TokenType tokenType() {
    return tokenType;
  }

  public boolean revoked() {
    return revoked;
  }

  public boolean expired() {
    return expired;
  }

  public void setExpired(boolean expired) {
    this.expired = expired;
  }

  public void setRevoked(boolean revoked) {
    this.revoked = revoked;
  }

  public User getUserModel() {
    return user;
  }

  @Override
  public boolean equals(Object obj) {
    if (obj == this) {
      return true;
    }
    if (obj == null || obj.getClass() != this.getClass()) {
      return false;
    }
    var that = (Token) obj;
    return Objects.equals(this.id, that.id) &&
      Objects.equals(this.token, that.token) &&
      Objects.equals(this.tokenType, that.tokenType) &&
      this.revoked == that.revoked &&
      this.expired == that.expired &&
      Objects.equals(this.user, that.user);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, token, tokenType, revoked, expired, user);
  }

  @Override
  public String toString() {
    return "Token[" +
      "id=" + id + ", " +
      "token=" + token + ", " +
      "tokenType=" + tokenType + ", " +
      "revoked=" + revoked + ", " +
      "expired=" + expired + ", " +
      "userModel=" + user + ']';
  }

  public static TokenBuilder builder() {
    return new TokenBuilder();
  }


  public static final class TokenBuilder {

    private String token;
    private boolean revoked;
    private boolean expired;
    private User user;

    private TokenBuilder() {
    }

    public TokenBuilder token(String token) {
      this.token = token;
      return this;
    }

    public TokenBuilder revoked(boolean revoked) {
      this.revoked = revoked;
      return this;
    }

    public TokenBuilder expired(boolean expired) {
      this.expired = expired;
      return this;
    }

    public TokenBuilder userModel(User user) {
      this.user = user;
      return this;
    }

    public Token build() {
      return new Token(token, revoked, expired, user);
    }
  }
}
