package com.odgi.broker.dao.dto;

import java.time.LocalDate;
import java.util.UUID;

public record PersonDto(UUID id, String firstName, String lastName, String civilNumber, LocalDate birthDate) {

  public PersonDto cloneIt() {
    return new PersonDto(id, firstName, lastName, civilNumber, birthDate);
  }

  public PersonDto cloneIt(UUID id) {
    return new PersonDto(id, firstName, lastName, civilNumber, birthDate);
  }
}
