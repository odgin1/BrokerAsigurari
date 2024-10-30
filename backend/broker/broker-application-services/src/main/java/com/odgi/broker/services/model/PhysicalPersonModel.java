package com.odgi.broker.services.model;

import java.time.LocalDate;
import java.util.UUID;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PhysicalPersonModel(
  UUID id,
  @NotNull String firstName,
  @NotNull String lastName,
  @Size(min = 13, max = 13) String civilNumber,
  LocalDate birthDate
) {

  public static PhysicalPersonModel createPerson(
    String name,
    String surname,
    String civilNumber,
    LocalDate birthDate
  ) {
    return new PhysicalPersonModel(UUID.randomUUID(), name, surname, civilNumber, birthDate);
  }
}
