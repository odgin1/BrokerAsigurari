package com.odgi.broker.api.model;

import com.odgi.broker.services.model.RcaInsuranceModel;
import java.time.LocalDateTime;

public record RCAInsuranceWebModelResponse(
  String contractNr, LocalDateTime startDate, LocalDateTime expireDate,
  PhysicalPersonWebModel physicalPerson, JuridicalPersonWebModel juridicalPerson, VehicleWebModel vehicle
) {

  public static RCAInsuranceWebModelResponse from(RcaInsuranceModel rcaInsuranceModel) {

    String id = null;
    String firstName = null;
    String lastName = null;
    String companyName = null;
    String idno = null;
    PhysicalPersonWebModel physicalPersonWebModel = null;
    JuridicalPersonWebModel juridicalPersonWebModel = null;
    if (rcaInsuranceModel.physicalPersonModel() != null) {
      id = rcaInsuranceModel.physicalPersonModel().id().toString();
      lastName = rcaInsuranceModel.physicalPersonModel().lastName();
      firstName = rcaInsuranceModel.physicalPersonModel().firstName();
      physicalPersonWebModel = new PhysicalPersonWebModel(id, firstName, lastName);
    } else if (rcaInsuranceModel.juridicalPersonModel() != null) {
      id = rcaInsuranceModel.juridicalPersonModel().id().toString();
      companyName = rcaInsuranceModel.juridicalPersonModel().companyName();
      idno = rcaInsuranceModel.juridicalPersonModel().idnx().value();
      juridicalPersonWebModel = new JuridicalPersonWebModel(id, companyName, idno);
    }

    VehicleWebModel vehicleWebModel = new VehicleWebModel(
      rcaInsuranceModel.insuredVehicleModel().id().toString(),
      rcaInsuranceModel.insuredVehicleModel().plateNr(),
      rcaInsuranceModel.insuredVehicleModel().brand(),
      rcaInsuranceModel.insuredVehicleModel().model(),
      String.valueOf(rcaInsuranceModel.insuredVehicleModel().manufactureYear().getValue())
    );
    return new RCAInsuranceWebModelResponse(
      rcaInsuranceModel.contractNr(),
      rcaInsuranceModel.startDate(),
      rcaInsuranceModel.expireDate(),
      physicalPersonWebModel,
      juridicalPersonWebModel,
      vehicleWebModel
    );
  }
}
