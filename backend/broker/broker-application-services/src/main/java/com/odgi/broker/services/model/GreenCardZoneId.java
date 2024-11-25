package com.odgi.broker.services.model;

public enum GreenCardZoneId {
  EU("Z3"), UKRAINE("Z1");

  private final String value;

  GreenCardZoneId(String value) {
    this.value = value;
  }

  public static GreenCardZoneId fromValue(String v) {
    for (GreenCardZoneId c : GreenCardZoneId.values()) {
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
