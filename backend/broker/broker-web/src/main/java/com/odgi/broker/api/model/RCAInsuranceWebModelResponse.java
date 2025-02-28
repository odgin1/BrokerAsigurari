package com.odgi.broker.api.model;

import com.odgi.broker.services.model.BaseInsuranceModel;
import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.JuridicalPersonModel;
import com.odgi.broker.services.model.PhysicalPersonModel;
import com.odgi.broker.services.model.RcaInsuranceModel;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record RCAInsuranceWebModelResponse(
  long documentId,
  String contractNr,
  LocalDateTime startDate,
  LocalDateTime expireDate,
  PhysicalPersonWebModel physicalPerson,
  JuridicalPersonWebModel juridicalPerson,
  VehicleWebModel vehicle
) {

  public static RCAInsuranceWebModelResponse from(RcaInsuranceModel rcaInsuranceModel) {
    return getRcaInsuranceWebModelResponse(rcaInsuranceModel.getBaseInsuranceModel());
  }

  public static RCAInsuranceWebModelResponse from(GreenCardInsuranceModel greenCardInsuranceModel) {
    return getRcaInsuranceWebModelResponse(greenCardInsuranceModel.getBaseInsuranceModel());
  }

  private static RCAInsuranceWebModelResponse getRcaInsuranceWebModelResponse(BaseInsuranceModel baseInsuranceModel) {
    PhysicalPersonWebModel physicalPersonWebModel = null;
    JuridicalPersonWebModel juridicalPersonWebModel = null;
    if (baseInsuranceModel.getPhysicalPersonModel() != null) {
      physicalPersonWebModel = getPhysicalPersonWebModel(baseInsuranceModel.getPhysicalPersonModel());
    } else if (baseInsuranceModel.getJuridicalPersonModel() != null) {
      juridicalPersonWebModel = getJuridicalPersonWebModel(baseInsuranceModel.getJuridicalPersonModel());
    }

    VehicleWebModel vehicleWebModel = new VehicleWebModel(
      baseInsuranceModel.getInsuredVehicleModel().id(),
      baseInsuranceModel.getInsuredVehicleModel().registrationCertificateNr(),
      baseInsuranceModel.getInsuredVehicleModel().plateNr(),
      baseInsuranceModel.getInsuredVehicleModel().brand(),
      baseInsuranceModel.getInsuredVehicleModel().model(),
      baseInsuranceModel.getInsuredVehicleModel().manufactureYear(),
      baseInsuranceModel.getInsuredVehicleModel().vinCode()
    );
    return new RCAInsuranceWebModelResponse(
      baseInsuranceModel.getDocumentId(),
      baseInsuranceModel.getContractNr(),
      baseInsuranceModel.getStartDate(),
      baseInsuranceModel.getExpireDate(),
      physicalPersonWebModel,
      juridicalPersonWebModel,
      vehicleWebModel
    );
  }

  private static JuridicalPersonWebModel getJuridicalPersonWebModel(JuridicalPersonModel juridicalPersonModel) {
    String id = juridicalPersonModel.id() == null ? null : juridicalPersonModel.id().toString();
    String companyName = juridicalPersonModel.companyName();
    String idno = juridicalPersonModel.idnx() == null ? null : juridicalPersonModel.idnx().value();
    return new JuridicalPersonWebModel(id, companyName, idno);
  }

  private static PhysicalPersonWebModel getPhysicalPersonWebModel(PhysicalPersonModel physicalPersonModel) {
    String id = physicalPersonModel.id() == null ? null : physicalPersonModel.id().toString();
    String lastName = physicalPersonModel.lastName();
    String firstName = physicalPersonModel.firstName();
    String idno = physicalPersonModel.idnx() == null ? null : physicalPersonModel.idnx().value();
    LocalDate birthDate = physicalPersonModel.birthDate();
    return new PhysicalPersonWebModel(id, firstName, lastName, idno, birthDate);
  }
}
