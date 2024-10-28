package com.odgi.broker.wsdl;

import md.rcaapi.generated.RcaExportService;
import md.rcaapi.generated.RcaExportServiceSoap;

public final class RcaServiceHolder {

  private static RcaExportServiceSoap port;
  private static final RcaExportService rcaExportService;
  static {
    rcaExportService = new RcaExportService();
    port = rcaExportService.getRcaExportServiceSoap12();
  }

  private RcaServiceHolder() {
  }

  public static synchronized RcaExportServiceSoap getPort() {
    if (port == null) {
      port = rcaExportService.getRcaExportServiceSoap12();
    }
    return port;
  }
}
