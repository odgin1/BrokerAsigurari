package com.odgi.broker.services.model;

public record CalculateRCAEPremiumModel(
  EmployeeModel employeeModel,
  boolean personIsJuridical,
  IDNX personIdnx,
  String vehicleRegistrationCertificateNumber,
  TermInsurancePeriod termInsurance,
  GreenCardZoneId greenCardZoneId
) {

}
