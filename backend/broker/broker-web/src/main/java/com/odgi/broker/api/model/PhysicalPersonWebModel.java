package com.odgi.broker.api.model;

import com.odgi.broker.services.model.IDNX;
import com.odgi.broker.services.model.PhysicalPersonModel;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.UUID;

public record PhysicalPersonWebModel(
  String id,
  String firstName,
  String lastName,
  @NotNull @Size(min = 13, max = 13) String civilNumber,
  LocalDate birthDate
) {

  // Convert domain model -> web model
  public static PhysicalPersonWebModel toWebModel(PhysicalPersonModel domain) {
    if (domain == null) {
      return null;
    }
    return new PhysicalPersonWebModel(
      domain.id() != null ? domain.id().toString() : null,
      domain.firstName(),
      domain.lastName(),
      domain.idnx() != null ? domain.idnx().value() : null,
      domain.birthDate()
    );
  }

  // Convert web model -> domain model
  public static PhysicalPersonModel toDomainModel(PhysicalPersonWebModel web) {
    if (web == null) {
      return null;
    }
    return new PhysicalPersonModel(
      // parse UUID if not null
      web.id() != null ? UUID.fromString(web.id()) : null,
      web.firstName(),
      web.lastName(),
      // wrap civilNumber in an IDNX if needed
      web.civilNumber() != null ? new IDNX(web.civilNumber()) : null,
      web.birthDate()
    );
  }
}
