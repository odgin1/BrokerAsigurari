package com.odgi.broker.dao.dto;

import java.time.LocalDate;
import java.util.UUID;

public record PersonDto(UUID id, String name, String surname, String civilNumber, LocalDate birthDate) {

}
