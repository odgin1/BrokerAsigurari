package com.odgi.broker.api.model;

import com.odgi.broker.services.model.RcaInsuranceModel;
import java.time.LocalDateTime;

public record RCAInsuranceWebModelResponse(
  String contractNr, LocalDateTime startDate, LocalDateTime expireDate,
  PhysicalPersonWebModel physicalPerson, JuridicalPersonWebModel juridicalPerson, VehicleWebModel vehicle
) {

  public static RCAInsuranceWebModelResponse from(RcaInsuranceModel rcaInsuranceModel) {

    String id;
    String firstName;
    String lastName;
    String companyName;
    String idno;
    PhysicalPersonWebModel physicalPersonWebModel = null;
    JuridicalPersonWebModel juridicalPersonWebModel = null;
    if (rcaInsuranceModel.getPhysicalPersonModel() != null) {
      id = rcaInsuranceModel.getPhysicalPersonModel().id().toString();
      lastName = rcaInsuranceModel.getPhysicalPersonModel().lastName();
      firstName = rcaInsuranceModel.getPhysicalPersonModel().firstName();
      physicalPersonWebModel = new PhysicalPersonWebModel(id, firstName, lastName);
    } else if (rcaInsuranceModel.getJuridicalPersonModel() != null) {
      id = rcaInsuranceModel.getJuridicalPersonModel().id().toString();
      companyName = rcaInsuranceModel.getJuridicalPersonModel().companyName();
      idno = rcaInsuranceModel.getJuridicalPersonModel().idnx().value();
      juridicalPersonWebModel = new JuridicalPersonWebModel(id, companyName, idno);
    }

    VehicleWebModel vehicleWebModel = new VehicleWebModel(
      rcaInsuranceModel.getInsuredVehicleModel().id().toString(),
      rcaInsuranceModel.getInsuredVehicleModel().plateNr(),
      rcaInsuranceModel.getInsuredVehicleModel().brand(),
      rcaInsuranceModel.getInsuredVehicleModel().model(),
      String.valueOf(rcaInsuranceModel.getInsuredVehicleModel().manufactureYear().getValue())
    );
    return new RCAInsuranceWebModelResponse(
      rcaInsuranceModel.getContractNr(),
      rcaInsuranceModel.getStartDate(),
      rcaInsuranceModel.getExpireDate(),
      physicalPersonWebModel,
      juridicalPersonWebModel,
      vehicleWebModel
    );
  }
}
