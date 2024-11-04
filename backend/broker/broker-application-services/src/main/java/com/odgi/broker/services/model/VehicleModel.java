package com.odgi.broker.services.model;

import java.time.Year;
import java.util.UUID;

public record VehicleModel(
  UUID id,
  String registrationCertificateNr,
  String plateNr,
  String brand,
  String model,
  Year manufactureYear,
  String vinCode
) {

  public VehicleModel(String registrationCertificateNr, String plateNr) {
    this(null, registrationCertificateNr, plateNr, null, null, null, null);
  }

}
