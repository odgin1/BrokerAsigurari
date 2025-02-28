package com.odgi.broker.wsdl;

import jakarta.xml.ws.Holder;
import md.rcaapi.generated.AuthorizationInfo;
import md.rcaapi.generated.RcaExportService;
import md.rcaapi.generated.RcaExportServiceSoap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class RcaTokenHandler implements RcaTokenHolder {

  private static final String USERNAME = "USER474TEST6927";
  private static final String PASSWORD = "gbdkEPEs8k32Zj";
  private static final AuthorizationInfo authorizationInfo;
  private static final Logger LOGGER = LoggerFactory.getLogger(RcaTokenHandler.class);

  private final RcaExportServiceSoap port;
  private final ScheduledExecutorService scheduler;
  private String token = INVALID_TOKEN_UUID;
  private final long tokenLifetime; // in seconds
  private volatile boolean running;
  private volatile boolean renewing;
  ScheduledFuture<?> scheduledFuture;
  public static String username = USERNAME;
  public static String password = PASSWORD;

  public RcaTokenHandler(long tokenLifetime, RcaExportServiceSoap port, ScheduledExecutorService scheduler) {
    this.tokenLifetime = tokenLifetime;
    this.port = port;
    this.scheduler = scheduler;
    this.running = true;
    this.renewing = false;
  }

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
    authorizationInfo.setUserPassword(password);  //TODO move auth settings to bean properties
  }

  public void startTokenManagement() {
    // Schedule token renewal if renewing is true
    scheduledFuture = scheduler.scheduleAtFixedRate(() -> {
      if (renewing && running) {
        createToken();
      }
      LOGGER.debug("renewing token: {}, running: {}", renewing, running);
    }, tokenLifetime, tokenLifetime, TimeUnit.SECONDS);
  }

  public synchronized String getToken() {
    return token;
  }

  private void createToken() {
    try {
      Holder<String> authenticationResult = new Holder<>();
      port.authenticate(new Holder<>(authorizationInfo), authenticationResult);
      token = authenticationResult.value;
      LOGGER.debug(String.format("Token created successfully, token: %s, thread: %s", token, Thread.currentThread().getName()));
    } catch (Exception e) {
      LOGGER.error(String.format("Failed to generate new token, old token %s, thread: %s", token, Thread.currentThread().getName()), e);
      token = INVALID_TOKEN_UUID;
    }

  }

  private void clearToken() {
    LOGGER.debug("Token cleared: {}", token);
    token = INVALID_TOKEN_UUID; // Clear the expired token
  }

  public void stopRenewal() {
    renewing = false; // Stop renewing tokens
    clearToken();
    LOGGER.debug("Token renewal stopped.");
  }

  public void startRenewal() {
    renewing = true; // Start renewing tokens
    LOGGER.debug("Token renewal started.");
    createToken(); // Create a token immediately
  }

  public void stop() {
    running = false; // Stop the token handler
    scheduler.shutdown(); // Shut down the scheduler
  }

  public static void main(String[] args) {

    //TODO: expose token creation management as rest api

    RcaTokenHandler rcaTokenHandler = new RcaTokenHandler(55, new RcaExportService().getRcaExportServiceSoap(), Executors.newScheduledThreadPool(1));
    rcaTokenHandler.startTokenManagement();

    // Start a thread to handle user input for starting/stopping renewal
    new Thread(() -> {
      Scanner scanner = new Scanner(System.in);
      while (rcaTokenHandler.running) {
        String input = scanner.nextLine();
        if (input.equalsIgnoreCase("q")) {
          rcaTokenHandler.stopRenewal();
        } else if (input.equalsIgnoreCase("s")) {
            rcaTokenHandler.startRenewal();
        }
      }
      scanner.close();
    }).start();

    // Simulate multiple threads accessing the token
    new Thread(() -> {
      while (rcaTokenHandler.running) {
        LOGGER.info("Current token: {}", rcaTokenHandler.getToken());
        try {
          Thread.sleep(1000); // Print token every second
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
        }
      }
    }).start();

    // Keep the main thread alive until the user decides to quit
    while (rcaTokenHandler.running) {
      try {
        Thread.sleep(100); // Prevent main thread from exiting
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    }
  }
}
