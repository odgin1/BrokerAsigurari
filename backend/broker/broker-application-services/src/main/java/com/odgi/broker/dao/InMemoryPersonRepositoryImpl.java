package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.PersonDto;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class InMemoryPersonRepositoryImpl implements PersonRepository {

  private final List<PersonDto> personDtos;

  public InMemoryPersonRepositoryImpl() {
    this.personDtos = new ArrayList<>();
  }

  @Override
  public Optional<PersonDto> getPersonById(UUID id) {
    return personDtos.stream().filter(v -> v.id().equals(id)).findFirst();
  }

  @Override
  public PersonDto createPerson(String id, PersonDto person) {
    personDtos.add(person);
    return person;
  }

  @Override
  public PersonDto updatePerson(PersonDto person) {
    return null;
  }

  @Override
  public void deletePerson(UUID id) {
    personDtos.removeIf(personDto -> personDto.id().equals(id));
  }

  @Override
  public List<PersonDto> getAllPersons() {
    return personDtos;
  }
}
