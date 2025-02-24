package com.odgi.broker.api.model;

import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.RcaInsuranceModel;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record RCAInsuranceWebModelResponse(
  String contractNr,
  LocalDateTime startDate,
  LocalDateTime expireDate,
  PhysicalPersonWebModel physicalPerson,
  JuridicalPersonWebModel juridicalPerson,
  VehicleWebModel vehicle
) {

  public static RCAInsuranceWebModelResponse from(RcaInsuranceModel rcaInsuranceModel) {
    String id;
    String firstName;
    String lastName;
    String companyName;
    LocalDate birthDate;
    String idno;
    PhysicalPersonWebModel physicalPersonWebModel = null;
    JuridicalPersonWebModel juridicalPersonWebModel = null;
    if (rcaInsuranceModel.getPhysicalPersonModel() != null) {
      id = rcaInsuranceModel.getPhysicalPersonModel().id().toString();
      lastName = rcaInsuranceModel.getPhysicalPersonModel().lastName();
      firstName = rcaInsuranceModel.getPhysicalPersonModel().firstName();
      idno = rcaInsuranceModel.getPhysicalPersonModel().idnx().value();
      birthDate = rcaInsuranceModel.getPhysicalPersonModel().birthDate();
      physicalPersonWebModel = new PhysicalPersonWebModel(id, firstName, lastName, idno, birthDate);
    } else if (rcaInsuranceModel.getJuridicalPersonModel() != null) {
      id = rcaInsuranceModel.getJuridicalPersonModel().id().toString();
      companyName = rcaInsuranceModel.getJuridicalPersonModel().companyName();
      idno = rcaInsuranceModel.getJuridicalPersonModel().idnx().value();
      juridicalPersonWebModel = new JuridicalPersonWebModel(id, companyName, idno);
    }

    VehicleWebModel vehicleWebModel = new VehicleWebModel(
      rcaInsuranceModel.getInsuredVehicleModel().id(),
      rcaInsuranceModel.getInsuredVehicleModel().registrationCertificateNr(),
      rcaInsuranceModel.getInsuredVehicleModel().plateNr(),
      rcaInsuranceModel.getInsuredVehicleModel().brand(),
      rcaInsuranceModel.getInsuredVehicleModel().model(),
      rcaInsuranceModel.getInsuredVehicleModel().manufactureYear(),
      rcaInsuranceModel.getInsuredVehicleModel().vinCode()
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

  public static RCAInsuranceWebModelResponse from(GreenCardInsuranceModel greenCardInsuranceModel) {
    String id;
    String firstName;
    String lastName;
    String companyName;
    LocalDate birthDate;
    String idno;
    PhysicalPersonWebModel physicalPersonWebModel = null;
    JuridicalPersonWebModel juridicalPersonWebModel = null;
    if (greenCardInsuranceModel.getPhysicalPersonModel() != null) {
      id = greenCardInsuranceModel.getPhysicalPersonModel().id().toString();
      lastName = greenCardInsuranceModel.getPhysicalPersonModel().lastName();
      firstName = greenCardInsuranceModel.getPhysicalPersonModel().firstName();
      idno = greenCardInsuranceModel.getPhysicalPersonModel().idnx().value();
      birthDate = greenCardInsuranceModel.getPhysicalPersonModel().birthDate();
      physicalPersonWebModel = new PhysicalPersonWebModel(id, firstName, lastName, idno, birthDate);
    } else if (greenCardInsuranceModel.getJuridicalPersonModel() != null) {
      id = greenCardInsuranceModel.getJuridicalPersonModel().id().toString();
      companyName = greenCardInsuranceModel.getJuridicalPersonModel().companyName();
      idno = greenCardInsuranceModel.getJuridicalPersonModel().idnx().value();
      juridicalPersonWebModel = new JuridicalPersonWebModel(id, companyName, idno);
    }

    VehicleWebModel vehicleWebModel = new VehicleWebModel(
      greenCardInsuranceModel.getInsuredVehicleModel().id(),
      greenCardInsuranceModel.getInsuredVehicleModel().registrationCertificateNr(),
      greenCardInsuranceModel.getInsuredVehicleModel().plateNr(),
      greenCardInsuranceModel.getInsuredVehicleModel().brand(),
      greenCardInsuranceModel.getInsuredVehicleModel().model(),
      greenCardInsuranceModel.getInsuredVehicleModel().manufactureYear(),
      greenCardInsuranceModel.getInsuredVehicleModel().vinCode()
    );
    return new RCAInsuranceWebModelResponse(
      greenCardInsuranceModel.getContractNr(),
      greenCardInsuranceModel.getStartDate(),
      greenCardInsuranceModel.getExpireDate(),
      physicalPersonWebModel,
      juridicalPersonWebModel,
      vehicleWebModel
    );
  }
}
