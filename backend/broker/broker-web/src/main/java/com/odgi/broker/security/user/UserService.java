package com.odgi.broker.security.user;

import java.security.Principal;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserService {

  private final PasswordEncoder passwordEncoder;
  private final UserRepository repository;

  public UserService(PasswordEncoder passwordEncoder, UserRepository repository) {
    this.passwordEncoder = passwordEncoder;
    this.repository = repository;
  }

  public void changePassword(ChangePasswordRequest request, Principal connectedUser) {

    var user = (User) ((UsernamePasswordAuthenticationToken) connectedUser).getPrincipal();

    // check if the current password is correct
    if (!passwordEncoder.matches(request.currentPassword(), user.getPassword())) {
      throw new IllegalStateException("Wrong password");
    }
    // check if the two new passwords are the same
    if (!request.newPassword().equals(request.confirmationPassword())) {
      throw new IllegalStateException("Password are not the same");
    }

    // update the password
    user.setPassword(passwordEncoder.encode(request.newPassword()));

    // save the new password
    if (repository.findByEmail(user.getEmail()).isPresent()) {
      repository.update(user);
    } else {
      repository.save(user);
    }
  }
}
