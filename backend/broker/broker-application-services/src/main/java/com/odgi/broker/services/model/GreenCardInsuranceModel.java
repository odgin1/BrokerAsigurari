package com.odgi.broker.services.model;

import java.time.LocalDate;

public record GreenCardInsuranceModel(
  long id,
  String contractNr,
  EmployeeModel employeeModel,
  CompanyModel brokerModel,
  CompanyModel companyModel,
  PhysicalPersonModel physicalPersonModel,
  JuridicalPersonModel juridicalPersonModel,
  InsuredVehicleModel insuredVehicleModel,
  LocalDate startDate,
  LocalDate paymentDate,
  GreenCardZoneId greenCardZoneId
) {

  public GreenCardInsuranceModel(long id, String contractNr) {
    this(id, contractNr, null, null, null, null, null, null, null, null, null);
  }

  public enum GreenCardZoneId {
    EU, UKRAINE
  }
}
