package com.odgi.broker.services;

import com.odgi.broker.services.model.Person;
import com.odgi.broker.dao.PersonRepository;
import com.odgi.broker.dao.dto.PersonDto;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class PersonServiceImpl implements PersonService {

  private final PersonRepository personRepository;

  public PersonServiceImpl(PersonRepository personRepository) {
    this.personRepository = personRepository;
  }

  @Override
  public Person getPersonById(UUID id) {
    PersonDto personDto = personRepository.getPersonById(id);
    return personDto != null ? toPerson(personDto) : null;
  }

  @Override
  public Person createPerson(Person person) {
    PersonDto personDto = toPersonDto(person);
    PersonDto createdPersonDto = personRepository.createPerson(personDto);
    return toPerson(createdPersonDto);
  }

  @Override
  public Person updatePerson(UUID id, Person person) {
    PersonDto personDto = toPersonDto(person);
    PersonDto updatedPersonDto = personRepository.updatePerson(id, personDto);
    return updatedPersonDto != null ? toPerson(updatedPersonDto) : null;
  }

  @Override
  public void deletePerson(UUID id) {
    personRepository.deletePerson(id);
  }

  @Override
  public List<Person> getAllPersons() {
    List<PersonDto> personDtos = personRepository.getAllPersons();
    return personDtos.stream().map(this::toPerson).collect(Collectors.toList());
  }

  private Person toPerson(PersonDto personDto) {
    return new Person(personDto.id(), personDto.name(), personDto.surname(), personDto.civilNumber(), personDto.birthDate());
  }

  private PersonDto toPersonDto(Person person) {
    return new PersonDto(person.id(), person.name(), person.surname(), person.civilNumber(), person.birthDate());
  }
}
