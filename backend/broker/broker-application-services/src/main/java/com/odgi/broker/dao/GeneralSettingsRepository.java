package com.odgi.broker.dao;


import com.odgi.broker.dao.dto.CompanyDto;
import com.odgi.broker.dao.dto.EmployeeDto;

public interface GeneralSettingsRepository {

  EmployeeDto getRegisteredEmployeeSettings();

  CompanyDto getRegisteredBrokerSettings();

}
