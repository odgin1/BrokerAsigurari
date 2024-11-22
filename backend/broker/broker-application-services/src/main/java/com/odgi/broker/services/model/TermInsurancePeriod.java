package com.odgi.broker.services.model;

public enum TermInsurancePeriod {
  D_15("d15"),
  M_1("m1"),
  M_2("m2"),
  M_3("m3"),
  M_4("m4"),
  M_5("m5"),
  M_6("m6"),
  M_7("m7"),
  M_8("m8"),
  M_9("m9"),
  M_10("m10"),
  M_11("m11"),
  M_12("m12");

  private final String value;

  TermInsurancePeriod(String v) {
    value = v;
  }

  public String value() {
    return value;
  }

  public static TermInsurancePeriod fromValue(String v) {
    for (TermInsurancePeriod c : TermInsurancePeriod.values()) {
      if (c.value.equals(v)) {
        return c;
      }
    }
    throw new IllegalArgumentException(v);
  }

}
