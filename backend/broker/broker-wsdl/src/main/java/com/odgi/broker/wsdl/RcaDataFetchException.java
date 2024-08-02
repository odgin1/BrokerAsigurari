package com.odgi.broker.wsdl;

public class RcaDataFetchException extends RuntimeException {

  public RcaDataFetchException(String message) {
    super(message);
  }

  public RcaDataFetchException(String message, Exception e) {
    super(message, e);
  }
}
