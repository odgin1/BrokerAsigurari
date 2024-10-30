package com.odgi.broker.services.model;

import java.time.LocalDate;

public record RcaInsuranceModel(
  EmployeeModel employeeModel,
  CompanyModel brokerModel,
  CompanyModel companyModel,
  PhysicalPersonModel physicalPersonModel,
  JuridicalPersonModel juridicalPersonModel,
  VehicleModel vehicleModel,
  LocalDate startDate,
  LocalDate paymentDate
) {

}
