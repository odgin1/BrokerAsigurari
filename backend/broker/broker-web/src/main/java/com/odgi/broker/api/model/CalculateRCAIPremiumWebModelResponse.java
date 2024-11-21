package com.odgi.broker.api.model;

import com.odgi.broker.services.model.CalculateRCAIPremiumResultModel;
import java.math.BigDecimal;

public record CalculateRCAIPremiumWebModelResponse(
  BigDecimal primeSum,
  int bonusMalusClass,
  String territory,
  String personFirstName,
  String personLastName,
  String vehicleMark,
  String vehicleModel,
  String vehicleRegistrationNumber
) {

  public static CalculateRCAIPremiumWebModelResponse from(CalculateRCAIPremiumResultModel calculateRCAIPremiumResultModel) {
    return new CalculateRCAIPremiumWebModelResponse(
      calculateRCAIPremiumResultModel.primeSum(),
      calculateRCAIPremiumResultModel.bonusMalusClass(),
      calculateRCAIPremiumResultModel.territory(),
      calculateRCAIPremiumResultModel.personFirstName(),
      calculateRCAIPremiumResultModel.personLastName(),
      calculateRCAIPremiumResultModel.vehicleMark(),
      calculateRCAIPremiumResultModel.vehicleModel(),
      calculateRCAIPremiumResultModel.vehicleRegistrationNumber()
    );
  }
}
