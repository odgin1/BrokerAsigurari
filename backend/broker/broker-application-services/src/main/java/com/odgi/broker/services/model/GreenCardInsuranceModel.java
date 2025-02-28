package com.odgi.broker.services.model;

import java.time.LocalDateTime;

public final class GreenCardInsuranceModel {

  private final GreenCardZoneId greenCardZoneId;
  private final TermInsurancePeriod termInsurancePeriod;
  private final BaseInsuranceModel baseInsuranceModel;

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
  public GreenCardInsuranceModel(
    EmployeeModel employeeModel,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    PhysicalPersonModel physicalPersonModel,
    JuridicalPersonModel juridicalPersonModel,
    InsuredVehicleModel insuredVehicleModel,
    LocalDateTime startDate,
    LocalDateTime paymentDate,
    GreenCardZoneId greenCardZoneId,
    TermInsurancePeriod termInsurancePeriod
    ) {
    this(0, null, employeeModel, brokerModel, companyModel,
      physicalPersonModel, juridicalPersonModel, insuredVehicleModel,
      startDate, null, paymentDate, greenCardZoneId, termInsurancePeriod, null);
  }

  /**
   * Constructor used for response
   *
   * @param documentId internal identifier of gc system, returned by response
   * @param contractNr insurance contract number
   * @param brokerModel info about broker agent
   * @param companyModel info about insurance company
   * @param physicalPersonModel info about physical person
   * @param juridicalPersonModel info about juridical person
   * @param insuredVehicleModel info about the car
   * @param startDate the date when insurance is active
   * @param expireDate the date when insurance expires
   * @param canceledModel is cancelled
   */
  public GreenCardInsuranceModel(
    long documentId,
    String contractNr,
    CompanyModel brokerModel,
    CompanyModel companyModel,
    PhysicalPersonModel physicalPersonModel,
    JuridicalPersonModel juridicalPersonModel,
    InsuredVehicleModel insuredVehicleModel,
    LocalDateTime startDate,
    LocalDateTime expireDate,
    CanceledModel canceledModel
  ) {
    this(documentId, contractNr, null, brokerModel, companyModel,
      physicalPersonModel, juridicalPersonModel, insuredVehicleModel,
      startDate, expireDate, null, null, null, canceledModel);
  }

  private GreenCardInsuranceModel(
    long documentId,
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
    GreenCardZoneId greenCardZoneId,
    TermInsurancePeriod termInsurancePeriod,
    CanceledModel canceledModel
  ) {
    this.baseInsuranceModel = new BaseInsuranceModel(
      documentId,
      contractNr,
      startDate,
      expireDate,
      paymentDate,
      employeeModel,
      brokerModel,
      companyModel,
      physicalPersonModel,
      juridicalPersonModel,
      insuredVehicleModel,
      canceledModel
    );
    this.greenCardZoneId = greenCardZoneId;
    this.termInsurancePeriod = termInsurancePeriod;
  }

  public LocalDateTime getStartDate() {
    return baseInsuranceModel.getStartDate();
  }

  public LocalDateTime getPaymentDate() {
    return baseInsuranceModel.getPaymentDate();
  }

  public GreenCardZoneId getGreenCardZoneId() {
    return greenCardZoneId;
  }

  public TermInsurancePeriod getTermInsurancePeriod() {
    return termInsurancePeriod;
  }

  public LocalDateTime getExpireDate() {
    return baseInsuranceModel.getExpireDate();
  }

  public CanceledModel getCanceledModel() {
    return baseInsuranceModel.getCanceledModel();
  }

  public BaseInsuranceModel getBaseInsuranceModel() {
    return baseInsuranceModel;
  }

  @Override
  public String toString() {
    return "GreenCardInsuranceModel{" +
      "greenCardZoneId=" + greenCardZoneId +
      ", termInsurancePeriod=" + termInsurancePeriod +
      ", baseInsuranceModel=" + baseInsuranceModel +
      '}';
  }
}
