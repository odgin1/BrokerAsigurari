package com.odgi.broker.services;

import com.odgi.broker.IDValidator;
import com.odgi.broker.dao.PersonInsuranceRepository;
import com.odgi.broker.dao.dto.PersonInsuranceDto;
import com.odgi.broker.services.model.CalculateRCAEPremiumModel;
import com.odgi.broker.services.model.CalculateRCAEPremiumResultModel;
import com.odgi.broker.services.model.CompanyModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.EmployeeModel;
import com.odgi.broker.services.model.GreenCardInsuranceDto;
import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.GreenCardZoneId;
import com.odgi.broker.services.model.IDNX;
import com.odgi.broker.services.model.InsuredVehicleModel;
import com.odgi.broker.services.model.PhysicalPersonModel;
import com.odgi.broker.services.model.TermInsurancePeriod;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;
import java.util.UUID;

public class GreenCardInsuranceServiceImpl implements GreenCardInsuranceService {

  private final GreenCardDataService greenCardDataService;
  private final PersonService personService;
  private final VehicleService vehicleService;
  private final InsuranceCompanyProviderService insuranceProviderService;
  private final GeneralSettingsService generalSettingsService;
  private final PersonInsuranceRepository personInsuranceRepository;

  public GreenCardInsuranceServiceImpl(GreenCardDataService greenCardDataService, PersonService personService, VehicleService vehicleService,
    InsuranceCompanyProviderService insuranceProviderService, GeneralSettingsService generalSettingsService,
    PersonInsuranceRepository personInsuranceRepository) {
    this.greenCardDataService = greenCardDataService;
    this.personService = personService;
    this.vehicleService = vehicleService;
    this.insuranceProviderService = insuranceProviderService;
    this.generalSettingsService = generalSettingsService;
    this.personInsuranceRepository = personInsuranceRepository;
  }

  @Override
  public GreenCardInsuranceModel createGreenCardInsurance(GreenCardInsuranceDto gcInsuranceDto){
    Optional<PhysicalPersonModel> physicalPersonModel = personService.getPersonById(UUID.fromString(gcInsuranceDto.personId()));
    Optional<InsuredVehicleModel> vehicleModel = vehicleService.getVehicleById(UUID.fromString(gcInsuranceDto.vehicleId()));
    if (physicalPersonModel.isEmpty()) {
      throw new RuntimeException("No person found with id " + gcInsuranceDto.personId()); //TODO add exception handling
    }
    if (vehicleModel.isEmpty()) {
      throw new RuntimeException("No vehicle found with id " + gcInsuranceDto.vehicleId()); //TODO add exception handling
    }
    IDNX registeredIDNP = generalSettingsService.getRegisteredEmployeeSettings().idnp();
    EmployeeModel employeeModel = new EmployeeModel(registeredIDNP);

    IDNX registeredIDNO = generalSettingsService.getRegisteredBrokerSettings().idno();
    CompanyModel brokerModel = new CompanyModel(registeredIDNO);

    IDNX insuranceCompanyIDNO = insuranceProviderService.getIDNO(UUID.fromString(gcInsuranceDto.companyId()));
    CompanyModel companyModel = new CompanyModel(insuranceCompanyIDNO);

    LocalDateTime startDate = LocalDateTime.of(gcInsuranceDto.startDate(), LocalTime.MIDNIGHT);
    LocalDateTime paymentDate = LocalDateTime.now();  //TODO payment implementation

    PhysicalPersonModel physicalPerson = physicalPersonModel.get();
    GreenCardInsuranceModel gcInsuranceModel = new GreenCardInsuranceModel(
      employeeModel,
      brokerModel,
      companyModel,
      physicalPerson,
      null,
      vehicleModel.get(),
      startDate,
      paymentDate,
      gcInsuranceDto.greenCardZoneId(),
      gcInsuranceDto.termInsurancePeriod()
    );

    GreenCardInsuranceModel createdGreenCardInsurance = greenCardDataService.createGreenCardInsurance(gcInsuranceModel);
    try {
      personInsuranceRepository.save(PersonInsuranceDto.create(physicalPerson.id(), createdGreenCardInsurance.getBaseInsuranceModel().getDocumentId()));
    } catch (Exception e) {
      //TODO Add error logging
    }
    return createdGreenCardInsurance;
  }

  @Override
  public DocumentFile getDocumentFile(long documentId) {
    return greenCardDataService.getDocumentFile(documentId);
  }

  @Override
  public CalculateRCAEPremiumResultModel calculateRCAEPremium(String vehicleRegistrationCertificateNumber, String idnx,
    TermInsurancePeriod termInsurance, GreenCardZoneId greenCardZoneId){
    IDNX registeredIDNP = generalSettingsService.getRegisteredEmployeeSettings().idnp();
    EmployeeModel employeeModel = new EmployeeModel(registeredIDNP);

    boolean isJuridical = IDValidator.validateIDNO(idnx);

    CalculateRCAEPremiumModel calculateRCAIPremiumModel = new CalculateRCAEPremiumModel(
      employeeModel,
      isJuridical,
      new IDNX(idnx),
      vehicleRegistrationCertificateNumber,
      termInsurance,
      greenCardZoneId
    );
    return greenCardDataService.calculateRCAEPremium(calculateRCAIPremiumModel);
  }

}
