package com.odgi.broker.services;

import com.odgi.broker.services.model.CompanyModel;
import com.odgi.broker.services.model.EmployeeModel;
import com.odgi.broker.services.model.IDNX;
import com.odgi.broker.services.model.PhysicalPersonModel;
import com.odgi.broker.services.model.RcaInsuranceDto;
import com.odgi.broker.services.model.RcaInsuranceModel;
import com.odgi.broker.services.model.VehicleModel;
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

  public RcaInsuranceServiceImpl(RcaDataService rcaDataService, PersonService personService, VehicleService vehicleService,
    InsuranceCompanyProviderService insuranceProviderService, GeneralSettingsService generalSettingsService) {
    this.rcaDataService = rcaDataService;
    this.personService = personService;
    this.vehicleService = vehicleService;
    this.insuranceProviderService = insuranceProviderService;
    this.generalSettingsService = generalSettingsService;
  }

  @Override
  public RcaInsuranceDto createRCAInsurance(RcaInsuranceDto rcaInsurancedto) {
    Optional<PhysicalPersonModel> physicalPersonModel = personService.getPersonById(UUID.fromString(rcaInsurancedto.personId()));
    Optional<VehicleModel> vehicleModel = vehicleService.getVehicleById(UUID.fromString(rcaInsurancedto.vehicleId()));
    if (physicalPersonModel.isEmpty()) {
      throw new RuntimeException("No person found with id " + rcaInsurancedto.personId()); //TODO add exception handling
    }
    if (vehicleModel.isEmpty()) {
      throw new RuntimeException("No vehicle found with id " + rcaInsurancedto.vehicleId()); //TODO add exception handling
    }
    IDNX registeredIDNP = generalSettingsService.getRegisteredEmployeeSettings().idnp();
    IDNX registeredIDNO = generalSettingsService.getRegisteredBrokerSettings().idno();
    EmployeeModel employeeModel = new EmployeeModel(registeredIDNP);
    CompanyModel brokerModel = new CompanyModel(registeredIDNO);

    IDNX insuranceCompanyIDNO = insuranceProviderService.getIDNO(UUID.fromString(rcaInsurancedto.companyId()));
    CompanyModel companyModel = new CompanyModel(insuranceCompanyIDNO);

    LocalDateTime startDate = LocalDateTime.of(rcaInsurancedto.startDate(), LocalTime.MIDNIGHT);
    LocalDateTime paymentDate = LocalDateTime.now();  //TODO payment implementation

    RcaInsuranceModel rcaInsuranceModel = new RcaInsuranceModel(
      employeeModel,
      brokerModel,
      companyModel,
      physicalPersonModel.get(),
      null,
      vehicleModel.get(),
      startDate,
      paymentDate
    );

    RcaInsuranceModel createdRcaInsuranceModel = rcaDataService.createRCAInsurance(rcaInsuranceModel);
    return null;
  }
}
