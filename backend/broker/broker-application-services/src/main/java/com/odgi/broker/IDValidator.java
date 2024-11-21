package com.odgi.broker;

import java.util.regex.Pattern;

public class IDValidator {

  private static final Pattern IDNP_REGEX = Pattern.compile("^(2\\d{12}|09\\d{11})$");
  private static final Pattern IDNO_REGEX = Pattern.compile("^1\\d{12}$");
  private static final Pattern IDNV_REGEX = Pattern.compile("^3\\d{12}$");

  private static boolean validate(String value, Pattern regex) {
    if (!regex.matcher(value).matches()) {
      return false;
    }

    int crc = 0;
    for (int i = 0; i < 12; i++) {
      int charValue = Character.getNumericValue(value.charAt(i));
      crc += charValue * (i % 3 == 0 ? 7 : i % 3 == 1 ? 3 : 1);
    }

    return Character.getNumericValue(value.charAt(12)) == crc % 10;
  }

  public static boolean validateIDNP(String value) {
    return validate(value, IDNP_REGEX);
  }

  public static boolean validateIDNO(String value) {
    return validate(value, IDNO_REGEX);
  }

  public static boolean validateIDNV(String value) {
    return validate(value, IDNV_REGEX);
  }

}
