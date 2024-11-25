package com.odgi.broker.services.model;

import java.time.LocalDate;

public record GreenCardInsuranceDto (
  String personId,
  String vehicleId,
  String companyId,
  LocalDate startDate,
  LocalDate paymentDate,
  TermInsurancePeriod termInsurancePeriod,
  GreenCardZoneId greenCardZoneId
  ) {

}
