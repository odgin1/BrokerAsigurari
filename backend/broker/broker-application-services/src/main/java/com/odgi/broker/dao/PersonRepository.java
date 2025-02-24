package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.PersonDto;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PersonRepository {

  Optional<PersonDto> getPersonById(UUID id);

  PersonDto createPerson(String id, PersonDto person);

  PersonDto updatePerson(PersonDto person);

  void deletePerson(UUID id);

  List<PersonDto> getAllPersons();

}
