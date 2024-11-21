package com.odgi.broker.services.model;

import java.time.LocalDateTime;

public record RcaInsuranceModel(
  long rcaDocumentId,
  String contractNr,
  EmployeeModel employeeModel,
  CompanyModel brokerModel,
  CompanyModel companyModel,
  PhysicalPersonModel physicalPersonModel,
  JuridicalPersonModel juridicalPersonModel,
  InsuredVehicleModel insuredVehicleModel,
  LocalDateTime startDate,
  LocalDateTime expireDate,
  LocalDateTime paymentDate,
  Boolean isUnlimitedPersons,
  CanceledModel canceledModel
  //TODO add Trailer info???
) {

  /**
   * Constructor used for request
   *
   * @param employeeModel the employee user responsible for using rca services
   * @param brokerModel the broker on behalf of who issues the insurance policies
   * @param companyModel the insurance company who issues the insurance policies
   * @param physicalPersonModel info about physical person
   * @param juridicalPersonModel info about juridical person
   * @param insuredVehicleModel info about the car
   * @param startDate the date when insurance is active
   * @param paymentDate the date when the payment was made
   */
  public RcaInsuranceModel(
    EmployeeModel employeeModel,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    PhysicalPersonModel physicalPersonModel,
    JuridicalPersonModel juridicalPersonModel,
    InsuredVehicleModel insuredVehicleModel,
    LocalDateTime startDate,
    LocalDateTime paymentDate
  ) {
    this(0, null, employeeModel, brokerModel, companyModel, physicalPersonModel, juridicalPersonModel, insuredVehicleModel, startDate, null,
      paymentDate, null, null);
  }

  /**
   * Constructor used for response
   *
   * @param rcaDocumentId internal identifier of rca system, returned by response
   * @param contractNr insurance contract number
   * @param brokerModel info about broker agent
   * @param companyModel info about insurance company
   * @param physicalPersonModel info about physical person
   * @param juridicalPersonModel info about juridical person
   * @param insuredVehicleModel info about the car
   * @param startDate the date when insurance is active
   * @param expireDate the date when insurance expires
   * @param isUnlimitedPersons is unlimited
   * @param canceledModel is cancelled
   */
  public RcaInsuranceModel(
    long rcaDocumentId,
    String contractNr,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    PhysicalPersonModel physicalPersonModel,
    JuridicalPersonModel juridicalPersonModel,
    InsuredVehicleModel insuredVehicleModel,
    LocalDateTime startDate,
    LocalDateTime expireDate,
    Boolean isUnlimitedPersons,
    CanceledModel canceledModel
  ) {
    this(rcaDocumentId, contractNr, null, brokerModel, companyModel, physicalPersonModel, juridicalPersonModel, insuredVehicleModel, startDate, expireDate,
      null, isUnlimitedPersons, canceledModel);
  }
}
