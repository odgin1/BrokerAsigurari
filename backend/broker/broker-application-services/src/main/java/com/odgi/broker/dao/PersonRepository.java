package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.PersonDto;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PersonRepository {

  Optional<PersonDto> getPersonById(UUID id);

  int createPerson(String id, PersonDto person);

  int updatePerson(PersonDto person);

  int deletePerson(UUID id);

  List<PersonDto> getAllPersons();

}
