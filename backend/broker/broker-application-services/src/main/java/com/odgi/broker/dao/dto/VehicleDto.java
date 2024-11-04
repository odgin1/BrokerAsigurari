package com.odgi.broker.dao.dto;

import java.time.Year;
import java.util.UUID;

public record VehicleDto(
  UUID id,
  String registrationCertificateNr,
  String plateNr,
  String brand,
  String model,
  Year manufactureYear,
  String vinCode
) {
}
