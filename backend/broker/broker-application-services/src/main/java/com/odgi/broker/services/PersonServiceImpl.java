package com.odgi.broker.services;

import com.odgi.broker.services.model.IDNX;
import com.odgi.broker.services.model.PhysicalPersonModel;
import com.odgi.broker.dao.PersonRepository;
import com.odgi.broker.dao.dto.PersonDto;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class PersonServiceImpl implements PersonService {

  private final PersonRepository personRepository;

  public PersonServiceImpl(PersonRepository personRepository) {
    this.personRepository = personRepository;
  }

  @Override
  public Optional<PhysicalPersonModel> getPersonById(UUID id) {
    Optional<PersonDto> personDto = personRepository.getPersonById(id);
    return personDto.map(this::toPerson);
  }

  @Override
  public PhysicalPersonModel createPerson(PhysicalPersonModel physicalPersonModel) {
    PersonDto personDto = toPersonDto(physicalPersonModel);
    PersonDto createdPersonDto = personRepository.createPerson(UUID.randomUUID().toString(), personDto);
    return toPerson(createdPersonDto);
  }

  @Override
  public PhysicalPersonModel updatePerson(PhysicalPersonModel physicalPersonModel) {
    PersonDto personDto = toPersonDto(physicalPersonModel);
    PersonDto updatedPersonDto = personRepository.updatePerson(personDto);
    return updatedPersonDto != null ? toPerson(updatedPersonDto) : null;
  }

  @Override
  public void deletePerson(UUID id) {
    personRepository.deletePerson(id);
  }

  @Override
  public List<PhysicalPersonModel> getAllPersons() {
    List<PersonDto> personDtos = personRepository.getAllPersons();
    return personDtos.stream().map(this::toPerson).collect(Collectors.toList());
  }

  private PhysicalPersonModel toPerson(PersonDto personDto) {
    return new PhysicalPersonModel(personDto.id(), personDto.firstName(), personDto.lastName(), new IDNX(personDto.civilNumber()),
      personDto.birthDate());
  }

  private PersonDto toPersonDto(PhysicalPersonModel physicalPersonModel) {
    return new PersonDto(physicalPersonModel.id(), physicalPersonModel.firstName(), physicalPersonModel.lastName(),
      physicalPersonModel.idnx().value(), physicalPersonModel.birthDate());
  }
}
