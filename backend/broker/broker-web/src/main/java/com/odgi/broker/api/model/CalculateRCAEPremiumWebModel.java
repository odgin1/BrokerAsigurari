package com.odgi.broker.api.model;

public record CalculateRCAEPremiumWebModel(
  String vehicleRegistrationCertificateNumber,
  String idnx,
  String gcZoneId,
  String insurancePeriod
) {

}
