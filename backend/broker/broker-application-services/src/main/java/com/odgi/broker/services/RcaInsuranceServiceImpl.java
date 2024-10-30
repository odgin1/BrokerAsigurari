package com.odgi.broker.services;

import com.odgi.broker.services.model.IDNX;
import com.odgi.broker.services.model.Person;
import com.odgi.broker.services.model.RcaInsuranceDto;
import com.odgi.broker.services.model.RcaInsuranceModel;
import com.odgi.broker.services.model.Vehicle;
import java.time.LocalDate;
import java.util.UUID;

public class RcaInsuranceServiceImpl implements RcaInsuranceService {

  private final RcaDataService rcaDataService;
  private final PersonService personService;
  private final VehicleService vehicleService;
  private final InsuranceCompanyProviderService insuranceProviderService;

  public RcaInsuranceServiceImpl(RcaDataService rcaDataService, PersonService personService, VehicleService vehicleService,
    InsuranceCompanyProviderService insuranceProviderService) {
    this.rcaDataService = rcaDataService;
    this.personService = personService;
    this.vehicleService = vehicleService;
    this.insuranceProviderService = insuranceProviderService;
  }

  @Override
  public RcaInsuranceDto createRCAInsurance(RcaInsuranceDto rcaInsurancedto) {
    Person person = personService.getPersonById(UUID.fromString(rcaInsurancedto.personId()));
    Vehicle vehicle = vehicleService.getVehicleById(UUID.fromString(rcaInsurancedto.vehicleId()));
    IDNX companyIDNO = insuranceProviderService.getIDNO(UUID.fromString(rcaInsurancedto.companyId()));
    LocalDate startDate = rcaInsurancedto.startDate();
    LocalDate paymentDate = rcaInsurancedto.paymentDate();

    RcaInsuranceModel rcaInsuranceModel = new RcaInsuranceModel();

    RcaInsuranceModel createdRcaInsuranceModel = rcaDataService.createRCAInsurance(rcaInsuranceModel);
    return null;
  }
}
