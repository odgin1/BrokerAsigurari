package com.odgi.broker.wsdl;

import md.rcaapi.generated.RcaExportServiceSoap;
import javax.xml.datatype.XMLGregorianCalendar;
import java.util.GregorianCalendar;

public class RcaRepository {

  RcaExportServiceSoap port;

  public RcaRepository() {
    port = RcaServiceHolder.getPort();
  }

  public void getRcaDocumentListRange() {
//    XMLGregorianCalendar startDate = new com.sun.org.apache.xerces.internal.jaxp.datatype.XMLGregorianCalendarImpl();
//    startDate.setYear(2017);
//    port.getRcaDocumentKeysList()
  }
}
