package com.odgi.broker.wsdl;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.GregorianCalendar;

public class DateUtils {

  private static final DatatypeFactory datatypeFactory;

  public static final String EUROPE_CHISINAU_ZONE = "Europe/Chisinau";

  static {
    try {
      datatypeFactory = DatatypeFactory.newInstance();
    } catch (Exception e) {
      throw new RuntimeException("Error initializing DatatypeFactory", e);
    }
  }

  public static ZonedDateTime toZonedDateTime(XMLGregorianCalendar xmlGregorianCalendar) {
    GregorianCalendar gregorianCalendar = xmlGregorianCalendar.toGregorianCalendar();
    return gregorianCalendar.toZonedDateTime().withZoneSameInstant(ZoneId.of(EUROPE_CHISINAU_ZONE));
  }

  public static XMLGregorianCalendar toXMLGregorianCalendar(ZonedDateTime zonedDateTime) {
    ZonedDateTime now = ZonedDateTime.now(ZoneId.of(EUROPE_CHISINAU_ZONE));
    GregorianCalendar gregorianCalendar = GregorianCalendar.from(now);
    return datatypeFactory.newXMLGregorianCalendar(gregorianCalendar);
  }
}
