package com.odgi.broker.security.user;

public record ChangePasswordRequest(
  String currentPassword,
  String newPassword,
  String confirmationPassword
) {

}
