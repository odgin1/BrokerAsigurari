package com.odgi.broker.wsdl;

import md.rcaapi.generated.AuthorizationInfo;
import md.rcaapi.generated.RcaExportService;
import md.rcaapi.generated.RcaExportServiceSoap;

import javax.xml.ws.Holder;
import java.util.logging.Logger;

public class SoapClientExample {


  private static final String USERNAME = "USER474TEST6927";
  private static final String PASSWORD = "gbdkEPEs8k32Zj";
  private static final String SECURITY_TOKEN = "e020c0dd-c7ca-47e8-8787-6f4d378f415b";
  private static final Logger logger = Logger.getLogger(SoapClientExample.class.getName());

  public static void main(String[] args) {
    try {
      RcaAuthorizer.username = USERNAME;
      RcaAuthorizer.password = PASSWORD;

      String token = RcaAuthorizer.getToken();
      logger.info("Token: " + token);


    } catch (Exception e) {
      e.printStackTrace();
      System.err.println("SOAP Request Error: " + e.getMessage());
    }
  }

}
