package com.odgi.broker.services;

import java.util.UUID;

public class NotExecutedOperationException extends Exception {

  public NotExecutedOperation notExecutedOperation;

  public NotExecutedOperationException(String resourceName, UUID id, String operation) {
    notExecutedOperation = new NotExecutedOperation("not-executed-crud-operation", resourceName, id, operation);
  }

  @Override
  public String toString() {
    return notExecutedOperation.toString();
  }

  public NotExecutedOperation get() {
    return notExecutedOperation;
  }

  public record NotExecutedOperation(String name, String resourceName, UUID id, String operation) {

  }
}
