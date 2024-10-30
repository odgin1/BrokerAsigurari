package com.odgi.broker.api.model;

import com.odgi.broker.services.model.RcaInsuranceDto;
import java.time.LocalDate;

public record RCAInsuranceWebModel(
  String personId,
  String vehicleId,
  String companyId,
  LocalDate startDate,
  LocalDate paymentDate
) {

  public static RCAInsuranceWebModel from(RcaInsuranceDto rcaInsuranceDto) {
    return new RCAInsuranceWebModel(
      rcaInsuranceDto.personId(),
      rcaInsuranceDto.vehicleId(),
      rcaInsuranceDto.companyId(),
      rcaInsuranceDto.startDate(),
      rcaInsuranceDto.paymentDate()
    );
  }

  public RcaInsuranceDto toRcaInsuranceDto() {
    return new RcaInsuranceDto(personId, vehicleId, companyId, startDate, paymentDate);
  }
}
