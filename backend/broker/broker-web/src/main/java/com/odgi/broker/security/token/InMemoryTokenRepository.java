package com.odgi.broker.security.token;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryTokenRepository implements TokenRepository {

  List<Token> tokens = new ArrayList<>();

  @Override
  public List<Token> findAllValidTokenByUser(String userId) {
    return tokens.stream().filter(t -> t.getUserModel().getId().equals(userId)).toList();
  }

  @Override
  public Optional<Token> findByToken(String token) {
    return tokens.stream().filter(t -> t.token().equals(token)).findFirst();
  }

  @Override
  public void saveNew(Token token) {

  }

  @Override
  public void save(Token token) {
    tokens.add(token);
  }

  @Override
  public void saveAll(List<Token> validUserTokens) {
    tokens.addAll(validUserTokens);
  }
}
