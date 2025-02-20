package com.odgi.broker;

import static com.odgi.broker.security.user.Role.ADMIN;
import static com.odgi.broker.security.user.Role.MANAGER;

import com.odgi.broker.dao.GeneralSettingsRepository;
import com.odgi.broker.dao.InMemoryGeneralSettingsRepositoryImpl;
import com.odgi.broker.dao.InMemoryInsuranceProviderCompanyRepository;
import com.odgi.broker.dao.InsuranceProviderCompanyRepository;
import com.odgi.broker.dao.PersonInsuranceRepository;
import com.odgi.broker.dao.PersonRepository;
import com.odgi.broker.dao.PersonRepositoryImpl;
import com.odgi.broker.dao.VehicleRepository;
import com.odgi.broker.dao.VehicleRepositoryImpl;
import com.odgi.broker.dao.dto.PersonInsuranceDto;
import com.odgi.broker.security.auth.AuthenticationService;
import com.odgi.broker.security.auth.JwtAuthenticationFilter;
import com.odgi.broker.security.auth.JwtService;
import com.odgi.broker.security.auth.RegisterRequest;
import com.odgi.broker.security.auth.UserAlreadyExistException;
import com.odgi.broker.security.auth.config.LogoutService;
import com.odgi.broker.security.token.TokenRepository;
import com.odgi.broker.security.token.TokenRepositoryImpl;
import com.odgi.broker.security.user.UserRepository;
import com.odgi.broker.security.user.UserRepositoryImpl;
import com.odgi.broker.security.user.UserService;
import com.odgi.broker.services.GeneralSettingsService;
import com.odgi.broker.services.GeneralSettingsServiceImpl;
import com.odgi.broker.services.GreenCardDataService;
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
import java.util.concurrent.Executors;
import javax.sql.DataSource;
import md.rcaapi.generated.RcaExportService;
import md.rcaapi.generated.RcaExportServiceSoap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@ConfigurationPropertiesScan
public class BrokerConfiguration {

  public static final int TOKEN_REFRESH_ATTEMPT_55_SECONDS = 3300;
  private static final Logger LOGGER = LoggerFactory.getLogger(BrokerConfiguration.class);

  @Bean
  public CommandLineRunner commandLineRunner(AuthenticationService authenticationService) {
    return args -> {
      try {
        var admin = new RegisterRequest(
          "Admin",
          "Admin",
          "admin@mail.com",
          "password",
          ADMIN
        );

        String accessToken = authenticationService.register(admin).accessToken();
        System.out.println("Admin token: " + accessToken);
        var manager = new RegisterRequest(
          "Admin",
          "Admin",
          "manager@mail.com",
          "password",
          MANAGER
        );
        accessToken = authenticationService.register(manager).accessToken();
        System.out.println("Manager token: " + accessToken);
      } catch (UserAlreadyExistException e) {
        LOGGER.warn("User already exists: {}", e.getEmail());
      }
    };
  }

  @Bean
  public JwtAuthenticationFilter jwtAuthenticationFilter(JwtService jwtService, UserDetailsService userDetailsService,
    TokenRepository tokenRepository) {
    return new JwtAuthenticationFilter(jwtService, userDetailsService, tokenRepository);
  }

  @Bean
  public LogoutService logoutService(TokenRepository tokenRepository) {
    return new LogoutService(tokenRepository);
  }

  @Bean
  public AuthenticationService authenticationService(
    UserRepository repository, TokenRepository tokenRepository, PasswordEncoder passwordEncoder,
    JwtService jwtService, AuthenticationManager authenticationManager) {
    return new AuthenticationService(repository, tokenRepository, passwordEncoder, jwtService, authenticationManager);
  }

  @Bean
  public TokenRepository tokenRepository(DataSource dataSource) {
    return new TokenRepositoryImpl(dataSource);
//    return new InMemoryTokenRepository();
  }

  @Bean
  public JwtService jwtService() {
    return new JwtService();
  }

  @Bean
  public UserService userService(PasswordEncoder passwordEncoder, UserRepository repository) {
    return new UserService(passwordEncoder, repository);
  }

  @Bean
  public PersonService personService(PersonRepository personRepository) {
    return new PersonServiceImpl(personRepository);
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

//  @Bean
//  public AuditorAware<Integer> auditorAware() {
//    return new ApplicationAuditAware();
//  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
    return config.getAuthenticationManager();
  }

  @Bean
  public UserDetailsService userDetailsService(UserRepository repository) {
    return username -> repository.findByEmail(username)
      .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }

  @Bean
  public AuthenticationProvider authenticationProvider(UserRepository repository) {
    DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
    authProvider.setUserDetailsService(userDetailsService(repository));
    authProvider.setPasswordEncoder(passwordEncoder());
    return authProvider;
  }

  @Bean
  public UserRepository userRepository(DataSource dataSource) {
    return new UserRepositoryImpl(dataSource);
//    return new InMemoryUserRepository();
  }

  @Bean
  public PersonRepository personRepository(DataSource dataSource) {
    return new PersonRepositoryImpl(dataSource);
//    return new InMemoryPersonRepositoryImpl();
  }

  @Bean
  public VehicleService vehicleService(VehicleRepository vehicleRepository) {
    return new VehicleServiceImpl(vehicleRepository);
  }

  @Bean
  public VehicleRepository vehicleRepository(DataSource dataSource) {
    return new VehicleRepositoryImpl(dataSource);
//    return new InMemoryVehicleRepositoryImpl();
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
  public GreenCardInsuranceServiceImpl greenCardInsuranceService(GreenCardDataService greenCardDataService, PersonService personService,
    VehicleService vehicleService,
    InsuranceCompanyProviderService insuranceProviderService, GeneralSettingsService generalSettingsService,
    PersonInsuranceRepository personInsuranceRepository) {
    return new GreenCardInsuranceServiceImpl(greenCardDataService, personService, vehicleService, insuranceProviderService,
      generalSettingsService,
      personInsuranceRepository);
  }

  @Bean
  public GreenCardDataService greenCardDataService(RcaTokenHolder rcaTokenHolder, RcaExportServiceSoap rcaServicePort) {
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

//  @Bean
//  public DataSource dataSource(DataSourceProperties dataSourceProperties) {
//    HikariConfig config = new HikariConfig();
//    config.setJdbcUrl(dataSourceProperties.getUrl());
//    config.setDataSourceClassName(dataSourceProperties.getDriverClassName());
//    config.setUsername(dataSourceProperties.getUsername());
//    config.setPassword(dataSourceProperties.getPassword());
//    config.addDataSourceProperty("cachePrepStmts", dataSourceProperties.isCachePrepStmts());
//    config.addDataSourceProperty("prepStmtCacheSize", dataSourceProperties.getPrepStmtCacheSize());
//    config.addDataSourceProperty("prepStmtCacheSqlLimit", dataSourceProperties.getPrepStmtCacheSqlLimit());
//
//    return new HikariDataSource(config);
//  }
}
