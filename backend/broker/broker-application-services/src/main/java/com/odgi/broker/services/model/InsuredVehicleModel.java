package com.odgi.broker.services.model;

import java.time.Year;
import java.util.Objects;
import java.util.UUID;

public class InsuredVehicleModel implements IDNXIdentifiable {

  private final UUID id;
  private final String registrationCertificateNr;
  private final String plateNr;
  private final String brand;
  private final String model;
  private final Year manufactureYear;
  private final String vinCode;
  private final IDNX idnv;

  public InsuredVehicleModel(
    UUID id,
    String registrationCertificateNr,
    String plateNr,
    String brand,
    String model,
    Year manufactureYear,
    String vinCode,
    IDNX idnv
  ) {
    this.id = id;
    this.registrationCertificateNr = registrationCertificateNr;
    this.plateNr = plateNr;
    this.brand = brand;
    this.model = model;
    this.manufactureYear = manufactureYear;
    this.vinCode = vinCode;
    this.idnv = idnv;
  }

  public InsuredVehicleModel(String registrationCertificateNr, String plateNr) {
    this(null, registrationCertificateNr, plateNr, null, null, null, null);
  }

  public InsuredVehicleModel(UUID id,
    String registrationCertificateNr,
    String plateNr,
    String brand,
    String model,
    Year manufactureYear,
    String vinCode
  ) {
    this(id, registrationCertificateNr, plateNr, brand, model, manufactureYear, vinCode, null);
  }

  public UUID id() {
    return id;
  }

  public String registrationCertificateNr() {
    return registrationCertificateNr;
  }

  public String plateNr() {
    return plateNr;
  }

  public String brand() {
    return brand;
  }

  public String model() {
    return model;
  }

  public Year manufactureYear() {
    return manufactureYear;
  }

  public String vinCode() {
    return vinCode;
  }

  public IDNX idnx() {
    return idnv;
  }

  @Override
  public boolean equals(Object obj) {
    if (obj == this) {
      return true;
    }
    if (obj == null || obj.getClass() != this.getClass()) {
      return false;
    }
    var that = (InsuredVehicleModel) obj;
    return Objects.equals(this.id, that.id) &&
      Objects.equals(this.registrationCertificateNr, that.registrationCertificateNr) &&
      Objects.equals(this.plateNr, that.plateNr) &&
      Objects.equals(this.brand, that.brand) &&
      Objects.equals(this.model, that.model) &&
      Objects.equals(this.manufactureYear, that.manufactureYear) &&
      Objects.equals(this.vinCode, that.vinCode) &&
      Objects.equals(this.idnv, that.idnv);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, registrationCertificateNr, plateNr, brand, model, manufactureYear, vinCode, idnv);
  }

  @Override
  public String toString() {
    return "InsuredVehicleModel[" +
      "id=" + id + ", " +
      "registrationCertificateNr=" + registrationCertificateNr + ", " +
      "plateNr=" + plateNr + ", " +
      "brand=" + brand + ", " +
      "model=" + model + ", " +
      "manufactureYear=" + manufactureYear + ", " +
      "vinCode=" + vinCode + ", " +
      "idnv=" + idnv + ']';
  }


}
