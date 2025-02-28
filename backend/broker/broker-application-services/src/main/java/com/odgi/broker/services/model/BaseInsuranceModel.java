package com.odgi.broker.services.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class BaseInsuranceModel {
  private final long documentId;
  private LocalDateTime startDate;
  private LocalDateTime expireDate;
  private LocalDateTime paymentDate;
  private final String contractNr;
  private final EmployeeModel employeeModel;
  private final CompanyModel brokerModel;
  private final CompanyModel companyModel;
  private final PhysicalPersonModel physicalPersonModel;
  private final JuridicalPersonModel juridicalPersonModel;
  private final InsuredVehicleModel insuredVehicleModel;
  private CanceledModel canceledModel;

  protected BaseInsuranceModel(
    long documentId,
    String contractNr,
    LocalDateTime startDate,
    LocalDateTime expireDate,
    LocalDateTime paymentDate,
    EmployeeModel employeeModel,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    PhysicalPersonModel physicalPersonModel,
    JuridicalPersonModel juridicalPersonModel,
    InsuredVehicleModel insuredVehicleModel,
    CanceledModel canceledModel
  ) {

    this.documentId = documentId;
    this.contractNr = contractNr;
    this.startDate = startDate;
    this.expireDate = expireDate;
    this.paymentDate = paymentDate;
    this.employeeModel = employeeModel;
    this.brokerModel = brokerModel;
    this.companyModel = companyModel;
    this.physicalPersonModel = physicalPersonModel;
    this.juridicalPersonModel = juridicalPersonModel;
    this.insuredVehicleModel = insuredVehicleModel;
    this.canceledModel = canceledModel;
  }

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

  public LocalDateTime getStartDate() {
    return startDate;
  }

  public LocalDateTime getExpireDate() {
    return expireDate;
  }

  public LocalDateTime getPaymentDate() {
    return paymentDate;
  }

  public CanceledModel getCanceledModel() {
    return canceledModel;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    BaseInsuranceModel that = (BaseInsuranceModel) o;
    return documentId == that.documentId && Objects.equals(startDate, that.startDate) && Objects.equals(expireDate, that.expireDate)
      && Objects.equals(paymentDate, that.paymentDate) && Objects.equals(contractNr, that.contractNr) && Objects.equals(employeeModel,
      that.employeeModel) && Objects.equals(brokerModel, that.brokerModel) && Objects.equals(companyModel, that.companyModel)
      && Objects.equals(physicalPersonModel, that.physicalPersonModel) && Objects.equals(juridicalPersonModel, that.juridicalPersonModel)
      && Objects.equals(insuredVehicleModel, that.insuredVehicleModel) && Objects.equals(canceledModel, that.canceledModel);
  }

  @Override
  public int hashCode() {
    return Objects.hash(documentId, startDate, expireDate, paymentDate, contractNr, employeeModel, brokerModel, companyModel,
      physicalPersonModel, juridicalPersonModel, insuredVehicleModel, canceledModel);
  }

  @Override
  public String toString() {
    return "BaseInsuranceModel{" +
      "documentId=" + documentId +
      ", startDate=" + startDate +
      ", expireDate=" + expireDate +
      ", paymentDate=" + paymentDate +
      ", contractNr='" + contractNr + '\'' +
      ", employeeModel=" + employeeModel +
      ", brokerModel=" + brokerModel +
      ", companyModel=" + companyModel +
      ", physicalPersonModel=" + physicalPersonModel +
      ", juridicalPersonModel=" + juridicalPersonModel +
      ", insuredVehicleModel=" + insuredVehicleModel +
      ", canceledModel=" + canceledModel +
      '}';
  }
}
