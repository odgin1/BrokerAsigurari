package com.odgi.broker.services.model;

import java.time.LocalDate;

public record RcaInsuranceDto(
  String personId,
  String vehicleId,
  String companyId,
  LocalDate startDate,
  LocalDate paymentDate
) {

}
