package com.odgi.broker.security.token;

import java.util.List;
import java.util.Optional;

public interface TokenRepository {

  List<Token> findAllValidTokenByUser(String id);

  Optional<Token> findByToken(String token);

  void saveNew(Token token);

  void save(Token token);

  void saveAll(List<Token> validUserTokens);
}
