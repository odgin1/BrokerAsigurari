package com.odgi.broker.security.auth;

public record AuthenticationRequest(String email,
                                    String password) {

}
