package com.odgi.broker.services.model;

import java.time.Year;
import java.util.UUID;

public record VehicleModel(
  UUID id,
  String registrationCertificateNr,
  String registrationNr,
  String brand,
  String model,
  Year manufactureYear,
  String plateNr,
  String vinCode
) {

  public VehicleModel(String registrationCertificateNr, String registrationNr) {
    this(null, registrationCertificateNr, registrationNr, null, null, null, null, null);
  }

  public static VehicleModel createVehicle(String registrationCertificateNr, String registrationNr) {
    return new VehicleModel(UUID.randomUUID(), registrationCertificateNr, registrationNr, null, null, null, null, null);
  }
}
