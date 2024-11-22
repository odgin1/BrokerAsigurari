package com.odgi.broker.services.model;

import java.util.Objects;

public abstract class BaseInsuranceModel {
  private final long documentId;
  private final String contractNr;
  private final EmployeeModel employeeModel;
  private final CompanyModel brokerModel;
  private final CompanyModel companyModel;
  private final PhysicalPersonModel physicalPersonModel;
  private final JuridicalPersonModel juridicalPersonModel;
  private final InsuredVehicleModel insuredVehicleModel;

  protected BaseInsuranceModel(
    long documentId,
    String contractNr,
    EmployeeModel employeeModel,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    PhysicalPersonModel physicalPersonModel,
    JuridicalPersonModel juridicalPersonModel,
    InsuredVehicleModel insuredVehicleModel
  ) {
    this.documentId = documentId;
    this.contractNr = contractNr;
    this.employeeModel = employeeModel;
    this.brokerModel = brokerModel;
    this.companyModel = companyModel;
    this.physicalPersonModel = physicalPersonModel;
    this.juridicalPersonModel = juridicalPersonModel;
    this.insuredVehicleModel = insuredVehicleModel;
  }

  public long getDocumentId() {
    return documentId;
  }

  public String getContractNr() {
    return contractNr;
  }

  public EmployeeModel getEmployeeModel() {
    return employeeModel;
  }

  public CompanyModel getBrokerModel() {
    return brokerModel;
  }

  public CompanyModel getCompanyModel() {
    return companyModel;
  }

  public PhysicalPersonModel getPhysicalPersonModel() {
    return physicalPersonModel;
  }

  public JuridicalPersonModel getJuridicalPersonModel() {
    return juridicalPersonModel;
  }

  public InsuredVehicleModel getInsuredVehicleModel() {
    return insuredVehicleModel;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    BaseInsuranceModel that = (BaseInsuranceModel) obj;
    return documentId == that.documentId &&
      Objects.equals(contractNr, that.contractNr) &&
      Objects.equals(employeeModel, that.employeeModel) &&
      Objects.equals(brokerModel, that.brokerModel) &&
      Objects.equals(companyModel, that.companyModel) &&
      Objects.equals(physicalPersonModel, that.physicalPersonModel) &&
      Objects.equals(juridicalPersonModel, that.juridicalPersonModel) &&
      Objects.equals(insuredVehicleModel, that.insuredVehicleModel);
  }

  @Override
  public int hashCode() {
    return Objects.hash(documentId, contractNr, employeeModel, brokerModel, companyModel, physicalPersonModel, juridicalPersonModel, insuredVehicleModel);
  }

  @Override
  public String toString() {
    return "BaseInsuranceModel{" +
      "documentId=" + documentId +
      ", contractNr='" + contractNr + '\'' +
      ", employeeModel=" + employeeModel +
      ", brokerModel=" + brokerModel +
      ", companyModel=" + companyModel +
      ", physicalPersonModel=" + physicalPersonModel +
      ", juridicalPersonModel=" + juridicalPersonModel +
      ", insuredVehicleModel=" + insuredVehicleModel +
      '}';
  }

}
