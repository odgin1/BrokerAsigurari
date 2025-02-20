package com.odgi.broker.security.user;

import com.odgi.broker.security.token.Token;
import java.util.List;
import java.util.Optional;

public interface UserRepository {

  Optional<User> findByEmail(String email);

  User save(User user);

  User update(User user);

  List<Token> getTokens(String userId);
}
