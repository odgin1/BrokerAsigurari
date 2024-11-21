package com.odgi.broker.services.model;

import java.math.BigDecimal;

public record CalculateRCAIPremiumResultModel(
  BigDecimal primeSum,
  int bonusMalusClass,
  String territory,
  String personFirstName,
  String personLastName,
  String vehicleMark,
  String vehicleModel,
  String vehicleRegistrationNumber
) {

}
