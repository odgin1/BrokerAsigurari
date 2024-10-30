package com.odgi.broker.api;

import com.odgi.broker.api.model.Persons;
import com.odgi.broker.services.PersonService;
import com.odgi.broker.services.model.Person;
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
  public ResponseEntity<Person> getPersonById(@PathVariable UUID id) {
    Person person = personService.getPersonById(id);
    if (person != null) {
      return new ResponseEntity<>(person, HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @PostMapping
  public ResponseEntity<Person> createPerson(@Validated @RequestBody Person person) {
    Person createdPerson = personService.createPerson(person);
    return new ResponseEntity<>(createdPerson, HttpStatus.CREATED);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Person> updatePerson(@PathVariable UUID id, @Validated @RequestBody Person person) {
    Person updatedPerson = personService.updatePerson(id, person);
    if (updatedPerson != null) {
      return new ResponseEntity<>(updatedPerson, HttpStatus.OK);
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
    List<Person> persons = personService.getAllPersons();
    return new ResponseEntity<>(new Persons(persons), HttpStatus.OK);
  }

}
