package com.odgi.broker.services.model;

import java.time.Year;
import java.util.UUID;

public record Vehicle(
  UUID id,
  String registrationCertificateNr,
  String registrationNr,
  String brand,
  String model,
  Year manufactureYear,
  String plateNr,
  String vinCode
) {

  public Vehicle(String registrationCertificateNr, String registrationNr) {
    this(null, registrationCertificateNr, registrationNr, null, null, null, null, null);
  }

  public static Vehicle createVehicle(String registrationCertificateNr, String registrationNr) {
    return new Vehicle(UUID.randomUUID(), registrationCertificateNr, registrationNr, null, null, null, null, null);
  }
}
