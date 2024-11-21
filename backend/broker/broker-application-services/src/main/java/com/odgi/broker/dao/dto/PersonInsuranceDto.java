package com.odgi.broker.dao.dto;

import java.util.UUID;

public record PersonInsuranceDto(UUID id, UUID personId, long rcaDocumentId) {

  public static PersonInsuranceDto create(UUID personId, long rcaDocumentId) {
    return new PersonInsuranceDto(UUID.randomUUID(), personId, rcaDocumentId);
  }
}
