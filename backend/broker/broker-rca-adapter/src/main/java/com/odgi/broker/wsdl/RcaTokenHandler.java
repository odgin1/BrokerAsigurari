package com.odgi.broker.wsdl;

import jakarta.xml.ws.Holder;
import md.rcaapi.generated.AuthorizationInfo;
import md.rcaapi.generated.RcaExportServiceSoap;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RcaTokenHandler implements RcaTokenHolder{

  public static final String NOT_AUTHORIZED_FOR_IP_ERROR_MESSAGE = "Not authorized for IP";
  private static final String USERNAME = "USER474TEST6927";
  private static final String PASSWORD = "gbdkEPEs8k32Zj";
  private static final AuthorizationInfo authorizationInfo;
  private static final RcaExportServiceSoap port;
  private static final Logger logger = Logger.getLogger(RcaTokenHandler.class.getName());

  private final ScheduledExecutorService scheduler;
  private String token = INVALID_TOKEN_UUID;
  private final long tokenLifetime; // in seconds
  private volatile boolean running;
  private volatile boolean renewing;

  public static String username = USERNAME;
  public static String password = PASSWORD;

  public RcaTokenHandler(long tokenLifetime) {
    this.tokenLifetime = tokenLifetime;
    this.scheduler = Executors.newScheduledThreadPool(1);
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
    authorizationInfo.setUserPassword(password);
    port = RcaServiceHolder.getPort();
  }

  private static final class InstanceHolder {

    private static final RcaTokenHandler INSTANCE = new RcaTokenHandler(3300);
  }

  public static RcaTokenHandler getInstance() {
    return InstanceHolder.INSTANCE;
  }

  public void startTokenManagement() {
    // Schedule token renewal if renewing is true
    scheduler.scheduleAtFixedRate(() -> {
      if (renewing && running) {
        createToken();
      }
    }, tokenLifetime, tokenLifetime, TimeUnit.SECONDS);
  }

  public synchronized String getToken() {
    return token; // Return the current token
  }

  private void createToken() {
    try {
      Holder<String> authenticationResult = new Holder<>();
      port.authenticate(new Holder<>(authorizationInfo), authenticationResult);
      token = authenticationResult.value;
      System.out.println("Token created: " + token);
      logger.log(
        Level.CONFIG, String.format("Token created successfully, token: %s, thread: %s", token, Thread.currentThread().getName()));
    } catch (Exception e) {
      logger.log(Level.SEVERE,
        String.format("Failed to generate new token, old token %s, thread: %s", token, Thread.currentThread().getName()), e);
      token = INVALID_TOKEN_UUID;
    }

  }

  private void clearToken() {
    System.out.println("Token cleared: " + token);
    token = INVALID_TOKEN_UUID; // Clear the expired token
  }

  public void stopRenewal() {
    renewing = false; // Stop renewing tokens
    clearToken();
    System.out.println("Token renewal stopped.");
  }

  public void startRenewal() {
    renewing = true; // Start renewing tokens
    System.out.println("Token renewal started.");
    createToken(); // Create a token immediately
  }

  public void stop() {
    running = false; // Stop the token handler
    scheduler.shutdown(); // Shut down the scheduler
  }

  public static void main(String[] args) {
    RcaTokenHandler rcaTokenHandler = RcaTokenHandler.getInstance();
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
        System.out.println("Current token: " + rcaTokenHandler.getToken());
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
