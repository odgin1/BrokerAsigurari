package com.odgi.broker.api.model;

import java.io.Serializable;
import java.util.List;

public record PhysicalPersonsWebModel(List<PhysicalPersonWebModel> physicalPersons) implements Serializable {

}
