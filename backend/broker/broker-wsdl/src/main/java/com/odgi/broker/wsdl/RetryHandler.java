package com.odgi.broker.wsdl;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RetryHandler<T, E> {

  private static final int MAX_RETRIES = 2;
  private static final long DELAY_IN_MS = 1000; // Delay between retries in milliseconds
  private static final Logger logger = Logger.getLogger(RetryHandler.class.getName());

  public record Result<T, E>(E errorMessage, T data) {

  }

  public Result<T, E> tryCall(Callable<Result<T, E>> callable, Predicate<Result<T, E>> resultValidator, Runnable onFail) throws Exception {
    int attempt = 0;

    while (attempt < MAX_RETRIES) {
      Result<T, E> result = callable.call();
      if (resultValidator.test(result)) {
        return result;
      }
      onFail.run();
      attempt++;
      if (attempt < MAX_RETRIES) {
        logger.log(Level.INFO, "Attempt {0} failed. Retrying...", attempt);
        TimeUnit.MILLISECONDS.sleep(DELAY_IN_MS);
      }
    }

    // If all retries fail, return the last result or handle as needed
    return callable.call();
  }
}
