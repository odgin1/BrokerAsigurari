package com.odgi.broker.services;

import com.odgi.broker.services.model.PhysicalPersonModel;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PersonService {

  Optional<PhysicalPersonModel> getPersonById(UUID id);

  PhysicalPersonModel createPerson(PhysicalPersonModel physicalPersonModel) throws NotExecutedOperationException;

  PhysicalPersonModel updatePerson(PhysicalPersonModel physicalPersonModel) throws NotExecutedOperationException;

  void deletePerson(UUID id) throws NotExecutedOperationException;

  List<PhysicalPersonModel> getAllPersons();
}
