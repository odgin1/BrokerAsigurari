package com.odgi.broker.services.model;

import java.util.UUID;

public record Account(UUID id, PhysicalPersonModel physicalPersonModel, ContactInfo contactInfo) {

}
