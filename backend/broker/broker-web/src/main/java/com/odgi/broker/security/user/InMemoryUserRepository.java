package com.odgi.broker.security.user;

import com.odgi.broker.security.token.Token;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryUserRepository implements UserRepository {

  List<User> users = new ArrayList<>();

  @Override
  public Optional<User> findByEmail(String email) {
    return users.stream().filter(u-> u.getEmail().equals(email)).findFirst();
  }

  @Override
  public User save(User user) {
    users.add(user);
    return user;
  }

  @Override
  public User update(User user) {
    return null;
  }

  @Override
  public List<Token> getTokens(String userId) {
    return List.of();
  }
}
