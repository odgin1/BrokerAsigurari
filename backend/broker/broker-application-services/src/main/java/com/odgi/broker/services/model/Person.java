package com.odgi.broker.services.model;

import java.time.LocalDate;
import java.util.UUID;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record Person(
  UUID id,
  @NotNull String name,
  @NotNull String surname,
  @Size(min = 13, max = 13) String civilNumber,
  @NotNull LocalDate birthDate
) {

  public static Person createPerson(
    String name,
    String surname,
    String civilNumber,
    LocalDate birthDate
  ) {
    return new Person(UUID.randomUUID(), name, surname, civilNumber, birthDate);
  }
}
