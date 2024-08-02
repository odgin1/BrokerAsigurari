package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.PersonDto;
import java.util.List;
import java.util.UUID;

public interface PersonRepository {

  PersonDto getPersonById(UUID id);

  PersonDto createPerson(PersonDto person);

  PersonDto updatePerson(UUID id, PersonDto person);

  void deletePerson(UUID id);

  List<PersonDto> getAllPersons();

}
