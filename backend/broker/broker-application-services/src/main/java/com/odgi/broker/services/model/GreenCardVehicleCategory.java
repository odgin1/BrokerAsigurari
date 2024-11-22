package com.odgi.broker.services.model;

public enum GreenCardVehicleCategory {

  A("A"),
  C_1("C1"),
  C_2("C2"),
  E_1("E1"),
  E_2("E2"),
  B("B"),
  F("F");
  private final String value;

  GreenCardVehicleCategory(String v) {
    value = v;
  }

  public String value() {
    return value;
  }

  public static GreenCardVehicleCategory fromValue(String v) {
    for (GreenCardVehicleCategory c: GreenCardVehicleCategory.values()) {
      if (c.value.equals(v)) {
        return c;
      }
    }
    throw new IllegalArgumentException(v);
  }

}
