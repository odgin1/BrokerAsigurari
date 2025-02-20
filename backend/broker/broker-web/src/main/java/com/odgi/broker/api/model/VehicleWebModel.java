package com.odgi.broker.api.model;

import com.odgi.broker.services.model.InsuredVehicleModel;
import jakarta.validation.constraints.NotNull;
import java.time.Year;
import java.util.UUID;

public record VehicleWebModel(
  UUID id,
  @NotNull String registrationCertificateNr,
  @NotNull String plateNr,
  String brand,
  String model,
  Year manufactureYear,
  String vinCode
  ) {

  public static VehicleWebModel toWebModel(InsuredVehicleModel model) {
    if (model == null) {
      return null;
    }
    return new VehicleWebModel(
      model.id(),
      model.registrationCertificateNr(),
      model.plateNr(),
      model.brand(),
      model.model(),
      model.manufactureYear(),
      model.vinCode()
    );
  }

  public static InsuredVehicleModel toModel(VehicleWebModel webModel) {
    if (webModel == null) {
      return null;
    }
    InsuredVehicleModel model = new InsuredVehicleModel();
    model.setId(webModel.id());
    model.setRegistrationCertificateNr(webModel.registrationCertificateNr());
    model.setPlateNr(webModel.plateNr());
    model.setBrand(webModel.brand());
    model.setModel(webModel.model());
    model.setManufactureYear(webModel.manufactureYear());
    model.setVinCode(webModel.vinCode());

    // You could also set model.setIdnv(...) here if you need to handle IDNX
    return model;
  }
}
