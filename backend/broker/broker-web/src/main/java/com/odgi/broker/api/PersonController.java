package com.odgi.broker.api;

import com.odgi.broker.api.model.PhysicalPersonsWebModel;
import com.odgi.broker.api.model.PhysicalPersonWebModel;
import com.odgi.broker.services.PersonService;
import com.odgi.broker.services.model.PhysicalPersonModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/persons")
public class PersonController {

  private final PersonService personService;

  @Autowired
  public PersonController(PersonService personService) {
    this.personService = personService;
  }

  // GET /api/v1/persons/{id}
  @GetMapping("/{id}")
  public ResponseEntity<PhysicalPersonWebModel> getPersonById(@PathVariable UUID id) {
    return personService.getPersonById(id)
      .map(PhysicalPersonWebModel::toWebModel)
      .map(ResponseEntity::ok)
      .orElseGet(() -> ResponseEntity.notFound().build());
  }

  // POST /api/v1/persons
  @PostMapping
  public ResponseEntity<PhysicalPersonWebModel> createPerson(
    @Validated @RequestBody PhysicalPersonWebModel personWebModel) {

    PhysicalPersonModel domain = PhysicalPersonWebModel.toDomainModel(personWebModel);
    PhysicalPersonModel createdDomain = personService.createPerson(domain);

    PhysicalPersonWebModel createdWeb = PhysicalPersonWebModel.toWebModel(createdDomain);
    return new ResponseEntity<>(createdWeb, HttpStatus.CREATED);
  }

  // PUT /api/v1/persons
  @PutMapping
  public ResponseEntity<PhysicalPersonWebModel> updatePerson(
    @Validated @RequestBody PhysicalPersonWebModel personWebModel) {

    PhysicalPersonModel domain = PhysicalPersonWebModel.toDomainModel(personWebModel);
    PhysicalPersonModel updatedDomain = personService.updatePerson(domain);

    if (updatedDomain != null) {
      PhysicalPersonWebModel updatedWeb = PhysicalPersonWebModel.toWebModel(updatedDomain);
      return ResponseEntity.ok(updatedWeb);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  // DELETE /api/v1/persons/{id}
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deletePerson(@PathVariable UUID id) {
    personService.deletePerson(id);
    return ResponseEntity.noContent().build();
  }

  // GET /api/v1/persons
  @GetMapping
  public ResponseEntity<PhysicalPersonsWebModel> getAllPersons() {
    // Suppose 'Persons' is a simple wrapper around List<PhysicalPersonModel>
    List<PhysicalPersonModel> domainList = personService.getAllPersons();

    // Convert each domain object to the web model
    List<PhysicalPersonWebModel> webList = domainList.stream()
      .map(PhysicalPersonWebModel::toWebModel)
      .toList();

    PhysicalPersonsWebModel persons = new PhysicalPersonsWebModel(webList);
    return ResponseEntity.ok(persons);
  }
}
