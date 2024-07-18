package com.odgi.broker.wsdl;

import jakarta.xml.ws.Holder;
import md.rcaapi.generated.AuthorizationInfo;
import md.rcaapi.generated.RcaExportServiceSoap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class RcaAuthorizer {

  private static final AuthorizationInfo authorizationInfo;
  private static final RcaExportServiceSoap port;
  private static final String DEFAULT_INVALID_TOKEN_UUID = "00000000-0000-0000-0000-000000000000";
  private static final String USERNAME = "USER474TEST6927";
  private static final String PASSWORD = "gbdkEPEs8k32Zj";

  private static String token = DEFAULT_INVALID_TOKEN_UUID;
  private static final ReadWriteLock lock = new ReentrantReadWriteLock();
  private static final Lock writeLock = lock.writeLock();
  private static final Lock readLock = lock.readLock();
  private static final Logger logger = Logger.getLogger(RcaAuthorizer.class.getName());
  public static String username = USERNAME;
  public static String password = PASSWORD;

  static {
    if (System.getenv("USE_CREDENTIALS") != null && !System.getenv("USE_CREDENTIALS").isBlank()) {
      username = System.getenv("USERNAME");
      password = System.getenv("PASSWORD");
      if (username == null || password == null) {
        throw new IllegalStateException("Environment variables USERNAME and PASSWORD must be set");
      }
    }
    authorizationInfo = new AuthorizationInfo();
    authorizationInfo.setUserName(username);
    authorizationInfo.setUserPassword(password);
    port = RcaServiceHolder.getPort();
  }

  private RcaAuthorizer() {
  }

  public static String getToken() {
    try {
      readLock.lock();
      if (!DEFAULT_INVALID_TOKEN_UUID.equals(token)) {
        return token;
      }
    } finally {
      readLock.unlock();
    }
    createNewToken();
    try {
      readLock.lock();
      return token;
    } finally {
      readLock.unlock();
    }
  }

  private static void createNewToken() {
    try {
      writeLock.lock();
      if (!DEFAULT_INVALID_TOKEN_UUID.equals(token)) {
        return;
      }
      Holder<String> authenticationResult = new Holder<>();
      try {
        port.authenticate(new Holder<>(authorizationInfo), authenticationResult);
        token = authenticationResult.value;
      } catch (Exception e) {
        logger.log(Level.SEVERE, "Failed to authenticate", e);
        token = DEFAULT_INVALID_TOKEN_UUID;
      }
    } finally {
      writeLock.unlock();
    }
  }
}
