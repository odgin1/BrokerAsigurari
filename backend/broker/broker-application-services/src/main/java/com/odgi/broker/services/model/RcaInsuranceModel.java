package com.odgi.broker.services.model;

import java.time.LocalDate;

public record RcaInsuranceModel(
  long id,
  String contractNr,
  EmployeeModel employeeModel,
  CompanyModel brokerModel,
  CompanyModel companyModel,
  PhysicalPersonModel physicalPersonModel,
  JuridicalPersonModel juridicalPersonModel,
  VehicleModel vehicleModel,
  LocalDate startDate,
  LocalDate paymentDate
) {

  public RcaInsuranceModel(long id, String contractNr) {
    this(id, contractNr, null, null, null, null, null, null, null, null);
  }

  public RcaInsuranceModel(EmployeeModel employeeModel, CompanyModel brokerModel, CompanyModel companyModel,
    PhysicalPersonModel physicalPersonModel, JuridicalPersonModel juridicalPersonModel, VehicleModel vehicleModel, LocalDate startDate,
    LocalDate paymentDate) {
    this(0, null, employeeModel, brokerModel, companyModel, physicalPersonModel, juridicalPersonModel, vehicleModel, startDate, paymentDate);
  }
}
