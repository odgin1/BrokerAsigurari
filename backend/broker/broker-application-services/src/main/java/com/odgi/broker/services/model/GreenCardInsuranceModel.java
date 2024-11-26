package com.odgi.broker.services.model;

import java.time.LocalDateTime;

public final class GreenCardInsuranceModel extends BaseInsuranceModel {

  private final LocalDateTime startDate;
  private final LocalDateTime paymentDate;
  private final LocalDateTime expireDate;
  private final GreenCardZoneId greenCardZoneId;
  private final TermInsurancePeriod termInsurancePeriod;
  private final CanceledModel canceledModel;

  public GreenCardInsuranceModel(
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
    super(documentId, contractNr, employeeModel, brokerModel, companyModel, physicalPersonModel, juridicalPersonModel, insuredVehicleModel);
    this.startDate = startDate;
    this.paymentDate = paymentDate;
    this.greenCardZoneId = greenCardZoneId;
    this.termInsurancePeriod = termInsurancePeriod;
    this.expireDate = expireDate;
    this.canceledModel = canceledModel;
  }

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

  public LocalDateTime getStartDate() {
    return startDate;
  }

  public LocalDateTime getPaymentDate() {
    return paymentDate;
  }

  public GreenCardZoneId getGreenCardZoneId() {
    return greenCardZoneId;
  }

  public TermInsurancePeriod getTermInsurancePeriod() {
    return termInsurancePeriod;
  }

  public LocalDateTime getExpireDate() {
    return expireDate;
  }

  public CanceledModel getCanceledModel() {
    return canceledModel;
  }

  @Override
  public String toString() {
    return "GreenCardInsuranceModel{" +
      "startDate=" + startDate +
      ", paymentDate=" + paymentDate +
      ", greenCardZoneId=" + greenCardZoneId +
      ", termInsurancePeriod=" + termInsurancePeriod +
      "} " + super.toString();
  }

}
