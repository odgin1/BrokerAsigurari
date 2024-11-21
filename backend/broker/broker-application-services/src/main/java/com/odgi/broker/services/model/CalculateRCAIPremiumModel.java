package com.odgi.broker.services.model;

public record CalculateRCAIPremiumModel(
  EmployeeModel employeeModel,
  short operatingMode,
  boolean personIsJuridical,
  IDNX personIdnx,
  String vehicleRegistrationCertificateNumber,
  String territory
) {

}
