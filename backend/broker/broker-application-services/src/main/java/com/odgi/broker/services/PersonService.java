package com.odgi.broker.services;

import com.odgi.broker.services.model.Person;
import java.util.List;
import java.util.UUID;

public interface PersonService {

  Person getPersonById(UUID id);

  Person createPerson(Person person);

  Person updatePerson(UUID id, Person person);

  void deletePerson(UUID id);

  List<Person> getAllPersons();
}
