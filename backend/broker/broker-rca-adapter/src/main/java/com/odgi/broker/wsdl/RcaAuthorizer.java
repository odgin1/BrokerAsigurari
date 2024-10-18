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

  public static final String NOT_AUTHORIZED_FOR_IP_ERROR_MESSAGE = "Not authorized for IP";
  private static final AuthorizationInfo authorizationInfo;
  private static final RcaExportServiceSoap port;
  private static final String INVALID_TOKEN_UUID = "00000000-0000-0000-0000-000000000000";
  private static final String USERNAME = "USER474TEST6927";
  private static final String PASSWORD = "gbdkEPEs8k32Zj";
  private static final ReadWriteLock lock = new ReentrantReadWriteLock();
  private static final Lock writeLock = lock.writeLock();
  private static final Lock readLock = lock.readLock();
  private static final Logger logger = Logger.getLogger(RcaAuthorizer.class.getName());
  private static String token = INVALID_TOKEN_UUID;

  public static String username = USERNAME;
  public static String password = PASSWORD;

  public static volatile boolean newTokenTrigger;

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
      if (!INVALID_TOKEN_UUID.equals(token)) {
        logger.log(Level.CONFIG, String.format("Reading token: %s, thread: %s", token, Thread.currentThread().getName()));
        return token;
      }
    } finally {
      readLock.unlock();
    }
    createNewToken();
    try {
      readLock.lock();
      logger.log(Level.CONFIG, String.format("Reading token: %s, thread: %s", token, Thread.currentThread().getName()));
      return token;
    } finally {
      readLock.unlock();
    }
  }

  private static void createNewToken() {
    try {
      writeLock.lock();
      if (!INVALID_TOKEN_UUID.equals(token)) {
        return;
      }
      Holder<String> authenticationResult = new Holder<>();
      try {
        port.authenticate(new Holder<>(authorizationInfo), authenticationResult);
        token = authenticationResult.value;
        newTokenTrigger = false;
        logger.log(Level.CONFIG, String.format("Authentication completed successfully, token: %s, thread: %s", token, Thread.currentThread().getName()));
      } catch (Exception e) {
        logger.log(Level.SEVERE, String.format("Failed to generate new token, old token %s, thread: %s", token, Thread.currentThread().getName()), e);
        token = INVALID_TOKEN_UUID;
      }
    } finally {
      writeLock.unlock();
    }
  }

  public static void triggerNewTokenCreation() {
    newTokenTrigger = true;
    getToken();
  }
}
