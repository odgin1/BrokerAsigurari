package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.CompanyDto;
import com.odgi.broker.dao.dto.EmployeeDto;
import com.odgi.broker.services.model.IDNX;

public class InMemoryGeneralSettingsRepositoryImpl implements GeneralSettingsRepository {

  @Override
  public EmployeeDto getRegisteredEmployeeSettings() {
    return new EmployeeDto(new IDNX("0971710032310"));
  }

  @Override
  public CompanyDto getRegisteredBrokerSettings() {
    return new CompanyDto(new IDNX("1013600029529"));
  }
}
