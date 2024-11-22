package com.odgi.broker.services.model;

import java.util.Objects;
import java.util.UUID;

public final class JuridicalPersonModel implements IDNXIdentifiable {

  private final UUID id;
  private final IDNX idno;
  private final String companyName;
  private final String address;

  public JuridicalPersonModel(
    UUID id,
    IDNX idno,
    String companyName,
    String address
  ) {
    this.id = id;
    this.idno = idno;
    this.companyName = companyName;
    this.address = address;
  }

  public JuridicalPersonModel(
    String companyName,
    String address
  ) {
    this(null, null, companyName, address);
  }

  public UUID id() {
    return id;
  }

  public IDNX idnx() {
    return idno;
  }

  public String companyName() {
    return companyName;
  }

  public String address() {
    return address;
  }

  @Override
  public boolean equals(Object obj) {
    if (obj == this) {
      return true;
    }
    if (obj == null || obj.getClass() != this.getClass()) {
      return false;
    }
    var that = (JuridicalPersonModel) obj;
    return Objects.equals(this.id, that.id) &&
      Objects.equals(this.idno, that.idno) &&
      Objects.equals(this.companyName, that.companyName) &&
      Objects.equals(this.address, that.address);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, idno, companyName, address);
  }

  @Override
  public String toString() {
    return "JuridicalPersonModel[" +
      "id=" + id + ", " +
      "idno=" + idno + ", " +
      "companyName=" + companyName + ", " +
      "address=" + address + ']';
  }


}
