package com.odgi.broker.api.model;

public enum GCZoneIdWebModel {
  EU("Z3"), UKRAINE("Z1");

  private final String value;

  GCZoneIdWebModel(String value) {
    this.value = value;
  }

  public static GCZoneIdWebModel fromValue(String v) {
    for (GCZoneIdWebModel c : GCZoneIdWebModel.values()) {
      if (c.value.equals(v)) {
        return c;
      }
    }
    throw new IllegalArgumentException(v);
  }

  public String value() {
    return value;
  }
}
