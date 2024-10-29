package com.odgi.broker.wsdl;

import java.util.List;

public class RcaDataException extends RuntimeException {

  public RcaDataException(String message) {
    super(message);
  }

  public RcaDataException(String message, Exception e) {
    super(message, e);
  }

  //TODO: add the rest of exceptions
  public static RcaDataException of(String systemMessage, String message) {
    if (message.equals("PhysicalPerson ambiguous data")) {
      return new PhysicalPersonAmbiguousDataException(systemMessage);
    }
    return new RcaDataException("%s. %s".formatted(systemMessage, message));
  }

  public static RcaDataException of(String systemMessage, List<String> messages) {
    if (messages == null || messages.isEmpty()) {
      return new RcaDataException(systemMessage);
    } else if (messages.size() == 1) {
      return RcaDataException.of(systemMessage, messages.get(0));
    } else {
      return new RcaDataException("%s. %s".formatted(systemMessage, messages));
    }
  }

  public static class PhysicalPersonAmbiguousDataException extends RcaDataException {

    public PhysicalPersonAmbiguousDataException(String message) {
      super(message);
    }
  }
}
