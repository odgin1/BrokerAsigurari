package com.odgi.broker.services;

import com.odgi.broker.dao.PersonInsuranceRepository;
import com.odgi.broker.services.model.CalculateRCAEPremiumResultModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.GreenCardInsuranceDto;
import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.GreenCardZoneId;
import com.odgi.broker.services.model.TermInsurancePeriod;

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
    return null;
  }

  @Override
  public DocumentFile getDocumentFile(long documentId){
    return null;
  }

  @Override
  public CalculateRCAEPremiumResultModel calculateRCAEPremium(String vehicleRegistrationCertificateNumber, String idnx,
    TermInsurancePeriod termInsurance, GreenCardZoneId greenCardZoneId){
    return null;
  }

}
