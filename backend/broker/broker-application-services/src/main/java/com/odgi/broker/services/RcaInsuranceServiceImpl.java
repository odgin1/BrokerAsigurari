package com.odgi.broker.services;

import com.odgi.broker.IDValidator;
import com.odgi.broker.dao.PersonInsuranceRepository;
import com.odgi.broker.dao.dto.PersonInsuranceDto;
import com.odgi.broker.services.model.CalculateRCAIPremiumModel;
import com.odgi.broker.services.model.CalculateRCAIPremiumResultModel;
import com.odgi.broker.services.model.CompanyModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.EmployeeModel;
import com.odgi.broker.services.model.IDNX;
import com.odgi.broker.services.model.PhysicalPersonModel;
import com.odgi.broker.services.model.RcaInsuranceDto;
import com.odgi.broker.services.model.RcaInsuranceModel;
import com.odgi.broker.services.model.InsuredVehicleModel;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;
import java.util.UUID;

public class RcaInsuranceServiceImpl implements RcaInsuranceService {

  private final RcaDataService rcaDataService;
  private final PersonService personService;
  private final VehicleService vehicleService;
  private final InsuranceCompanyProviderService insuranceProviderService;
  private final GeneralSettingsService generalSettingsService;
  private final PersonInsuranceRepository personInsuranceRepository;

  public RcaInsuranceServiceImpl(RcaDataService rcaDataService, PersonService personService, VehicleService vehicleService,
    InsuranceCompanyProviderService insuranceProviderService, GeneralSettingsService generalSettingsService,
    PersonInsuranceRepository personInsuranceRepository) {
    this.rcaDataService = rcaDataService;
    this.personService = personService;
    this.vehicleService = vehicleService;
    this.insuranceProviderService = insuranceProviderService;
    this.generalSettingsService = generalSettingsService;
    this.personInsuranceRepository = personInsuranceRepository;
  }

  @Override
  public RcaInsuranceModel createRCAInsurance(RcaInsuranceDto rcaInsurancedto) {
    Optional<PhysicalPersonModel> physicalPersonModel = personService.getPersonById(UUID.fromString(rcaInsurancedto.personId()));
    Optional<InsuredVehicleModel> vehicleModel = vehicleService.getVehicleById(UUID.fromString(rcaInsurancedto.vehicleId()));
    if (physicalPersonModel.isEmpty()) {
      throw new RuntimeException("No person found with id " + rcaInsurancedto.personId()); //TODO add exception handling
    }
    if (vehicleModel.isEmpty()) {
      throw new RuntimeException("No vehicle found with id " + rcaInsurancedto.vehicleId()); //TODO add exception handling
    }
    IDNX registeredIDNP = generalSettingsService.getRegisteredEmployeeSettings().idnp();
    EmployeeModel employeeModel = new EmployeeModel(registeredIDNP);

    IDNX registeredIDNO = generalSettingsService.getRegisteredBrokerSettings().idno();
    CompanyModel brokerModel = new CompanyModel(registeredIDNO);

    IDNX insuranceCompanyIDNO = insuranceProviderService.getIDNO(UUID.fromString(rcaInsurancedto.companyId()));
    CompanyModel companyModel = new CompanyModel(insuranceCompanyIDNO);

    LocalDateTime startDate = LocalDateTime.of(rcaInsurancedto.startDate(), LocalTime.MIDNIGHT);
    LocalDateTime paymentDate = LocalDateTime.now();  //TODO payment implementation

    PhysicalPersonModel physicalPerson = physicalPersonModel.get();
    RcaInsuranceModel rcaInsuranceModel = new RcaInsuranceModel(
      employeeModel,
      brokerModel,
      companyModel,
      physicalPerson,
      null,
      vehicleModel.get(),
      startDate,
      paymentDate
    );

    RcaInsuranceModel createdRcaInsuranceModel = rcaDataService.createRCAInsurance(rcaInsuranceModel);
    try {
      personInsuranceRepository.save(PersonInsuranceDto.create(physicalPerson.id(), createdRcaInsuranceModel.getBaseInsuranceModel().getDocumentId()));
    } catch (Exception e) {
      //TODO Add error logging
    }
    return createdRcaInsuranceModel;
  }

  @Override
  public DocumentFile getDocumentFile(long documentId) {
    return rcaDataService.getDocumentFile(documentId);
  }

  @Override
  public CalculateRCAIPremiumResultModel calculateRCAIPremium(String vehicleRegistrationCertificateNumber, String idnx) {
    IDNX registeredIDNP = generalSettingsService.getRegisteredEmployeeSettings().idnp();
    EmployeeModel employeeModel = new EmployeeModel(registeredIDNP);

    boolean isJuridical = IDValidator.validateIDNO(idnx);

    CalculateRCAIPremiumModel calculateRCAIPremiumModel = new CalculateRCAIPremiumModel(
      employeeModel,
      (short) 1,//TODO is it constant, or exposed to API
      isJuridical,
      new IDNX(idnx),
      vehicleRegistrationCertificateNumber,
      "C"//TODO is it constant, or exposed to API
    );
    return rcaDataService.calculateRCAIPremium(calculateRCAIPremiumModel);
  }
}
