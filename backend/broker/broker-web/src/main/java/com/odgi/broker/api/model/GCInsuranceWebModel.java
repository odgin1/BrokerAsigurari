package com.odgi.broker.api.model;

import com.odgi.broker.services.model.GreenCardInsuranceDto;
import com.odgi.broker.services.model.GreenCardZoneId;
import com.odgi.broker.services.model.TermInsurancePeriod;

import java.time.LocalDate;

public record GCInsuranceWebModel(
  String personId,
  String vehicleId,
  String companyId,
  LocalDate startDate,
  LocalDate paymentDate,
  InsurancePeriodWebModel period,
  GCZoneIdWebModel zoneId
) {

  public static GCInsuranceWebModel from(GreenCardInsuranceDto greenCardInsuranceDto) {
    return new GCInsuranceWebModel(
      greenCardInsuranceDto.personId(),
      greenCardInsuranceDto.vehicleId(),
      greenCardInsuranceDto.companyId(),
      greenCardInsuranceDto.startDate(),
      greenCardInsuranceDto.paymentDate(),
      InsurancePeriodWebModel.fromValue(greenCardInsuranceDto.termInsurancePeriod().value()),
      GCZoneIdWebModel.fromValue(greenCardInsuranceDto.greenCardZoneId().value())
    );
  }

  public GreenCardInsuranceDto toGreenCardInsuranceDto() {
    return new GreenCardInsuranceDto(
      personId,
      vehicleId,
      companyId,
      startDate,
      paymentDate,
      TermInsurancePeriod.fromValue(period.value()),
      GreenCardZoneId.fromValue(zoneId.value())
    );
  }
}
