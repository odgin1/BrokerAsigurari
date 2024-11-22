package com.odgi.broker.services.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;
import jakarta.validation.constraints.NotNull;

public final class PhysicalPersonModel implements IDNXIdentifiable {

  private final UUID id;
  private final @NotNull String firstName;
  private final @NotNull String lastName;
  private final IDNX civilNumber;
  private final LocalDate birthDate;

  public PhysicalPersonModel(
    UUID id,
    @NotNull String firstName,
    @NotNull String lastName,
    IDNX civilNumber,
    LocalDate birthDate
  ) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.civilNumber = civilNumber;
    this.birthDate = birthDate;
  }

  public PhysicalPersonModel(
    @NotNull String firstName,
    @NotNull String lastName
  ) {
    this(null, firstName, lastName, null, null);
  }

  public static PhysicalPersonModel createPerson(
    String name,
    String surname,
    IDNX civilNumber,
    LocalDate birthDate
  ) {
    return new PhysicalPersonModel(UUID.randomUUID(), name, surname, civilNumber, birthDate);
  }

  public UUID id() {
    return id;
  }

  public @NotNull String firstName() {
    return firstName;
  }

  public @NotNull String lastName() {
    return lastName;
  }

  public IDNX idnx() {
    return civilNumber;
  }

  public LocalDate birthDate() {
    return birthDate;
  }

  @Override
  public boolean equals(Object obj) {
    if (obj == this) {
      return true;
    }
    if (obj == null || obj.getClass() != this.getClass()) {
      return false;
    }
    var that = (PhysicalPersonModel) obj;
    return Objects.equals(this.id, that.id) &&
      Objects.equals(this.firstName, that.firstName) &&
      Objects.equals(this.lastName, that.lastName) &&
      Objects.equals(this.civilNumber, that.civilNumber) &&
      Objects.equals(this.birthDate, that.birthDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, firstName, lastName, civilNumber, birthDate);
  }

  @Override
  public String toString() {
    return "PhysicalPersonModel[" +
      "id=" + id + ", " +
      "firstName=" + firstName + ", " +
      "lastName=" + lastName + ", " +
      "civilNumber=" + civilNumber + ", " +
      "birthDate=" + birthDate + ']';
  }

}
