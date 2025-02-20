package com.odgi.broker.security.auth;

public class UserAlreadyExistException extends Exception {


  private final String email;

  public UserAlreadyExistException(String email) {
    this.email = email;
  }

  public String getEmail() {
    return email;
  }
}
