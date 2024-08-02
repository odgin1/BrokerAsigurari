package com.odgi.broker.dao.dto;

import java.time.Year;
import java.util.UUID;

public record VehicleDto(
  UUID id,
  String registrationCertificateNr,
  String registrationNr,
  String brand,
  String model,
  Year manufactureYear,
  String plateNr,
  String vinCode
) {
}
