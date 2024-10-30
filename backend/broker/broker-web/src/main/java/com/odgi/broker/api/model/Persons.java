package com.odgi.broker.api.model;

import com.odgi.broker.services.model.PhysicalPersonModel;
import java.io.Serializable;
import java.util.List;

public record Persons(List<PhysicalPersonModel> physicalPersonModels) implements Serializable {

}
