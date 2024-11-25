package com.odgi.broker.api.model;

import com.odgi.broker.services.model.CalculateRCAEPremiumResultModel;
import java.math.BigDecimal;

public record CalculateRCAEPremiumWebModelResponse(
  BigDecimal primeSum,
  BigDecimal primeSumMDL,
  BigDecimal exchangeRate,
  String vehicleCategory,
  String personName,
  String vehicleMark,
  String vehicleModel,
  String vehicleRegistrationNumber
) {

  public static CalculateRCAEPremiumWebModelResponse from(CalculateRCAEPremiumResultModel calculateRCAIPremiumResultModel) {
    return new CalculateRCAEPremiumWebModelResponse(
      calculateRCAIPremiumResultModel.primeSum(),
      calculateRCAIPremiumResultModel.primeSumMDL(),
      calculateRCAIPremiumResultModel.exchangeRate(),
      calculateRCAIPremiumResultModel.personName(),
      calculateRCAIPremiumResultModel.vehicleCategory().value(),
      calculateRCAIPremiumResultModel.vehicleMark(),
      calculateRCAIPremiumResultModel.vehicleModel(),
      calculateRCAIPremiumResultModel.vehicleRegistrationNumber()
    );
  }
}
