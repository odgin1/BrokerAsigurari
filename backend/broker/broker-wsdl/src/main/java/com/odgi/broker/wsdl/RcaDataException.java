package com.odgi.broker.wsdl;

public class RcaDataException extends RuntimeException {

  public RcaDataException(String message) {
    super(message);
  }

  public RcaDataException(String message, Exception e) {
    super(message, e);
  }
}
