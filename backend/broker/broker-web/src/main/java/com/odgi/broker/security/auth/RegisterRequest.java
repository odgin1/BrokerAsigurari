package com.odgi.broker.security.auth;

import com.odgi.broker.security.user.Role;

public record RegisterRequest(
  String firstname,
  String lastname,
  String email,
  String password,
  Role role
) {

}
