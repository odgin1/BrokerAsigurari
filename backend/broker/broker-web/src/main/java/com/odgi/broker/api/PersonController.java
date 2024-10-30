package com.odgi.broker.api;

import com.odgi.broker.api.model.Persons;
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

  @GetMapping("/{id}")
  public ResponseEntity<PhysicalPersonModel> getPersonById(@PathVariable UUID id) {
    return ResponseEntity.of(personService.getPersonById(id));
  }

  @PostMapping
  public ResponseEntity<PhysicalPersonModel> createPerson(@Validated @RequestBody PhysicalPersonModel physicalPersonModel) {
    PhysicalPersonModel createdPhysicalPersonModel = personService.createPerson(physicalPersonModel);
    return new ResponseEntity<>(createdPhysicalPersonModel, HttpStatus.CREATED);
  }

  @PutMapping
  public ResponseEntity<PhysicalPersonModel> updatePerson(@Validated @RequestBody PhysicalPersonModel physicalPersonModel) {
    PhysicalPersonModel updatedPhysicalPersonModel = personService.updatePerson(physicalPersonModel);
    if (updatedPhysicalPersonModel != null) {
      return new ResponseEntity<>(updatedPhysicalPersonModel, HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deletePerson(@PathVariable UUID id) {
    personService.deletePerson(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @GetMapping
  public ResponseEntity<Persons> getAllPersons() {
    List<PhysicalPersonModel> physicalPersonModels = personService.getAllPersons();
    return new ResponseEntity<>(new Persons(physicalPersonModels), HttpStatus.OK);
  }

}
