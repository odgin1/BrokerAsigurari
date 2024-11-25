package com.odgi.broker;

import com.odgi.broker.dao.GeneralSettingsRepository;
import com.odgi.broker.dao.GeneralSettingsRepositoryImpl;
import com.odgi.broker.dao.InMemoryGeneralSettingsRepositoryImpl;
import com.odgi.broker.dao.InMemoryInsuranceProviderCompanyRepository;
import com.odgi.broker.dao.InMemoryPersonRepositoryImpl;
import com.odgi.broker.dao.InMemoryVehicleRepositoryImpl;
import com.odgi.broker.dao.InsuranceProviderCompanyRepository;
import com.odgi.broker.dao.PersonInsuranceRepository;
import com.odgi.broker.dao.PersonRepository;
import com.odgi.broker.dao.PersonRepositoryImpl;
import com.odgi.broker.dao.VehicleRepository;
import com.odgi.broker.dao.VehicleRepositoryImpl;
import com.odgi.broker.dao.dto.PersonInsuranceDto;
import com.odgi.broker.services.GeneralSettingsService;
import com.odgi.broker.services.GeneralSettingsServiceImpl;
import com.odgi.broker.services.GreenCardDataService;
import com.odgi.broker.services.GreenCardInsuranceService;
import com.odgi.broker.services.GreenCardInsuranceServiceImpl;
import com.odgi.broker.services.InsuranceCompanyProviderService;
import com.odgi.broker.services.InsuranceCompanyProviderServiceImpl;
import com.odgi.broker.services.PersonService;
import com.odgi.broker.services.PersonServiceImpl;
import com.odgi.broker.services.RcaDataService;
import com.odgi.broker.services.RcaInsuranceService;
import com.odgi.broker.services.RcaInsuranceServiceImpl;
import com.odgi.broker.services.VehicleService;
import com.odgi.broker.services.VehicleServiceImpl;
import com.odgi.broker.wsdl.GreenCardDataServicePort;
import com.odgi.broker.wsdl.RcaDataServicePort;
import com.odgi.broker.wsdl.RcaTokenHandler;
import com.odgi.broker.wsdl.RcaTokenHolder;
import md.rcaapi.generated.RcaExportService;
import md.rcaapi.generated.RcaExportServiceSoap;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.concurrent.Executors;

@SpringBootApplication
public class BrokerApplication {

  public static final int TOKEN_REFRESH_ATTEMPT_55_SECONDS = 3300;

  public static void main(String[] args) {
    SpringApplication.run(BrokerApplication.class, args);
  }

  @Bean
  public PersonService personService(PersonRepository personRepository) {
    return new PersonServiceImpl(personRepository);
  }

  @Bean
  public PersonRepository personRepository() {
//    return new PersonRepositoryImpl();
    return new InMemoryPersonRepositoryImpl();
  }

  @Bean
  public VehicleService vehicleService(VehicleRepository vehicleRepository) {
    return new VehicleServiceImpl(vehicleRepository);
  }

  @Bean
  public VehicleRepository vehicleRepository() {
//    return new VehicleRepositoryImpl();
    return new InMemoryVehicleRepositoryImpl();
  }

  @Bean
  PersonInsuranceRepository personInsuranceRepository() {
    return new PersonInsuranceRepository() {
      @Override
      public PersonInsuranceDto save(PersonInsuranceDto personInsuranceDto) {
        return null; //TODO Add implementation
      }
    };
  }

  @Bean
  public RcaInsuranceService rcaInsuranceService(RcaDataService rcaDataService, PersonService personService, VehicleService vehicleService,
    InsuranceCompanyProviderService insuranceProviderService, GeneralSettingsService generalSettingsService,
    PersonInsuranceRepository personInsuranceRepository) {
    return new RcaInsuranceServiceImpl(rcaDataService, personService, vehicleService, insuranceProviderService, generalSettingsService,
      personInsuranceRepository);
  }

  @Bean
  public RcaDataService rcaDataService(RcaTokenHolder rcaTokenHolder, RcaExportServiceSoap rcaServicePort) {
    return new RcaDataServicePort(rcaTokenHolder, rcaServicePort);
  }

  @Bean
  public RcaExportServiceSoap rcaServicePort() {
    return new RcaExportService().getRcaExportServiceSoap();
  }

  @Bean
  public RcaTokenHolder rcaTokenHolder(RcaExportServiceSoap rcaServicePort) {
    return new RcaTokenHandler(TOKEN_REFRESH_ATTEMPT_55_SECONDS, rcaServicePort, Executors.newScheduledThreadPool(1));
  }

  @Bean
  public GreenCardInsuranceService greenCardInsuranceService(GreenCardDataService greenCardDataService, PersonService personService, VehicleService vehicleService,
    InsuranceCompanyProviderService insuranceProviderService, GeneralSettingsService generalSettingsService,
    PersonInsuranceRepository personInsuranceRepository) {
    return new GreenCardInsuranceServiceImpl(greenCardDataService, personService, vehicleService, insuranceProviderService, generalSettingsService,
      personInsuranceRepository);
  }

  @Bean
  public GreenCardDataService greenCardDataService (RcaTokenHolder rcaTokenHolder, RcaExportServiceSoap rcaServicePort) {
    return new GreenCardDataServicePort(rcaTokenHolder, rcaServicePort);
  }

  @Bean
  public InsuranceCompanyProviderService insuranceProviderService(InsuranceProviderCompanyRepository insuranceProviderCompanyRepository) {
    return new InsuranceCompanyProviderServiceImpl(insuranceProviderCompanyRepository);
  }

  @Bean
  public InsuranceProviderCompanyRepository insuranceProviderCompanyRepository() {
    return new InMemoryInsuranceProviderCompanyRepository(); //TODO add proper repo
  }

  @Bean
  public GeneralSettingsService generalSettingsService(GeneralSettingsRepository generalSettingsRepository) {
    return new GeneralSettingsServiceImpl(generalSettingsRepository);
  }

  @Bean
  public GeneralSettingsRepository generalSettingsRepository() {
    //    return new GeneralSettingsRepositoryImpl();
    return new InMemoryGeneralSettingsRepositoryImpl();
  }
}
