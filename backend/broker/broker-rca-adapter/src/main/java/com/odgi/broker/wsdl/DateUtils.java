package com.odgi.broker.wsdl;

import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
    GregorianCalendar gregorianCalendar = GregorianCalendar.from(zonedDateTime);
    return datatypeFactory.newXMLGregorianCalendar(gregorianCalendar);
  }

  public static XMLGregorianCalendar toXMLGregorianCalendar(LocalDateTime localDateTime) {
    ZonedDateTime zonedDateTime = ZonedDateTime.of(localDateTime, ZoneId.of(EUROPE_CHISINAU_ZONE));
    return toXMLGregorianCalendar(zonedDateTime);
  }

  public static XMLGregorianCalendar toXMLGregorianCalendar(LocalDate localDate) {
    // Create a GregorianCalendar with only the date part
    return datatypeFactory.newXMLGregorianCalendar(
      localDate.getYear(),
      localDate.getMonthValue(),
      localDate.getDayOfMonth(),
      0,
      0,
      0,
      0,
      DatatypeConstants.FIELD_UNDEFINED // No time zone information
    );
  }

  public static XMLGregorianCalendar nowToXMLGregorianCalendar() {
    ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDate.now(), LocalTime.MIDNIGHT, ZoneId.of(EUROPE_CHISINAU_ZONE));
    return toXMLGregorianCalendar(zonedDateTime);
  }


  public static LocalDateTime toLocalDateTime(XMLGregorianCalendar dateTime) {
    if (dateTime == null) {
      return null;
    }
    return dateTime.toGregorianCalendar().toZonedDateTime().toLocalDateTime();
  }
}
