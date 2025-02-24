package com.odgi.broker.services;

import com.odgi.broker.dao.PersonRepository;
import com.odgi.broker.dao.dto.PersonDto;
import com.odgi.broker.services.model.IDNX;
import com.odgi.broker.services.model.PhysicalPersonModel;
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
  public PhysicalPersonModel createPerson(PhysicalPersonModel physicalPersonModel) throws NotExecutedOperationException {
    PersonDto personDto = toPersonDto(physicalPersonModel);
    if (personRepository.createPerson(UUID.randomUUID().toString(), personDto) == 0) {
      throw new NotExecutedOperationException("person", physicalPersonModel.id(), "create");
    }
    Optional<PersonDto> createdPersonDto = personRepository.getPersonById(physicalPersonModel.id());
    return toPerson(createdPersonDto.get());
  }

  @Override
  public PhysicalPersonModel updatePerson(PhysicalPersonModel physicalPersonModel) throws NotExecutedOperationException {
    PersonDto personDto = toPersonDto(physicalPersonModel);
    if (personRepository.updatePerson(personDto) == 0) {
      throw new NotExecutedOperationException("person", physicalPersonModel.id(), "update");
    }
    Optional<PersonDto> updatedPersonDto = personRepository.getPersonById(physicalPersonModel.id());

    return updatedPersonDto.map(this::toPerson).orElse(null);
  }

  @Override
  public void deletePerson(UUID id) throws NotExecutedOperationException {
    if (personRepository.deletePerson(id) == 0) {
      throw new NotExecutedOperationException("person", id, "delete");
    }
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
