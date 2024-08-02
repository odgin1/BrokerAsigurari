package com.odgi.broker;

import com.odgi.broker.dao.PersonRepository;
import com.odgi.broker.dao.PersonRepositoryImpl;
import com.odgi.broker.dao.VehicleRepository;
import com.odgi.broker.dao.VehicleRepositoryImpl;
import com.odgi.broker.services.PersonService;
import com.odgi.broker.services.PersonServiceImpl;
import com.odgi.broker.services.VehicleService;
import com.odgi.broker.services.VehicleServiceImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BrokerApplication {

  public static void main(String[] args) {
    SpringApplication.run(BrokerApplication.class, args);
  }

  @Bean
  public PersonService personService(PersonRepository personRepository) {
    return new PersonServiceImpl(personRepository);
  }

  @Bean
  public PersonRepository personRepository() {
    return new PersonRepositoryImpl();
  }

  @Bean
  public VehicleService vehicleService(VehicleRepository vehicleRepository) {
    return new VehicleServiceImpl(vehicleRepository);
  }

  @Bean
  public VehicleRepository vehicleRepository() {
    return new VehicleRepositoryImpl();
  }
}
