package com.odgi.broker.services.model;

import java.util.UUID;

public record Account(UUID id, Person person, ContactInfo contactInfo) {

}
