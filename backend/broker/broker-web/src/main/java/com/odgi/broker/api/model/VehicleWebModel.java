package com.odgi.broker.api.model;

public record VehicleWebModel(
  String id,
  String plateNr,
  String brand,
  String model,
  String manufactureYear
) {

}
