package com.odgi.broker.services.model;

import java.time.LocalDate;

public record GreenCardInsuranceModel(
  EmployeeModel employeeModel,
  CompanyModel brokerModel,
  CompanyModel companyModel,
  PhysicalPersonModel physicalPersonModel,
  JuridicalPersonModel juridicalPersonModel,
  VehicleModel vehicleModel,
  LocalDate startDate,
  LocalDate paymentDate,
  GreenCardZoneId greenCardZoneId
) {

  public enum GreenCardZoneId {
    EU, UKRAINE
  }
}
