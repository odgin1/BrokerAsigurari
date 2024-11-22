package com.odgi.broker.services.model;

import java.math.BigDecimal;

public record CalculateRCAEPremiumResultModel(
  BigDecimal primeSum,
  BigDecimal primeSumMDL,
  BigDecimal exchangeRate,
  GreenCardVehicleCategory vehicleCategory,
  String personName,
  String vehicleMark,
  String vehicleModel,
  String vehicleRegistrationNumber
) {

}
