package com.odgi.broker.api.model;

import com.odgi.broker.services.model.Person;
import java.io.Serializable;
import java.util.List;

public record Persons(List<Person> persons) implements Serializable {

}
