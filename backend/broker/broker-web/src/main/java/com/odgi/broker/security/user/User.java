package com.odgi.broker.security.user;

import com.odgi.broker.security.token.Token;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class User implements UserDetails {

  private String id;
  private String firstname;
  private String lastname;
  private String email;
  private String password;

  private Role role;

  private List<Token> tokens;

  public String getId() {
    return id;
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return role.getAuthorities();
  }

  @Override
  public String getPassword() {
    return password;
  }

  public Role getRole() {
    return role;
  }

  public List<Token> getTokens() {
    return tokens;
  }

  public void setId(String id) {
    this.id = id;
  }

  public void setFirstname(String firstname) {
    this.firstname = firstname;
  }

  public void setLastname(String lastname) {
    this.lastname = lastname;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setRole(Role role) {
    this.role = role;
  }

  public void setTokens(List<Token> tokens) {
    this.tokens = tokens;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  @Override
  public String getUsername() {
    return email;
  }

  public String getEmail() {
    return email;
  }

  public String getFirstname() {
    return firstname;
  }

  public String getLastname() {
    return lastname;
  }

  public static UserModelBuilder builder() {
    return UserModelBuilder.anUserModel();
  }

  public static final class UserModelBuilder {

    private String firstname;
    private String lastname;
    private String email;
    private String password;
    private Role role;

    private UserModelBuilder() {
    }

    public static UserModelBuilder anUserModel() {
      return new UserModelBuilder();
    }

    public UserModelBuilder firstname(String firstname) {
      this.firstname = firstname;
      return this;
    }

    public UserModelBuilder lastname(String lastname) {
      this.lastname = lastname;
      return this;
    }

    public UserModelBuilder email(String email) {
      this.email = email;
      return this;
    }

    public UserModelBuilder password(String password) {
      this.password = password;
      return this;
    }

    public UserModelBuilder role(Role role) {
      this.role = role;
      return this;
    }

    public User build() {
      User user = new User();
      user.id = UUID.randomUUID().toString();
      user.role = this.role;
      user.firstname = this.firstname;
      user.lastname = this.lastname;
      user.email = this.email;
      user.password = this.password;
      return user;
    }
  }
}
