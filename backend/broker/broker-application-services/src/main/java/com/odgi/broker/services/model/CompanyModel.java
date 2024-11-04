package com.odgi.broker.services.model;

public record CompanyModel(
  IDNX idno,
  String name,
  String fullName,
  String address,
  String email,
  String webPage,
  String phone
) {

  public CompanyModel(IDNX idno) {
    this(idno, null, null, null, null, null, null);
  }

}
