package com.odgi.broker.services;

import com.odgi.broker.services.model.CompanyModel;
import com.odgi.broker.services.model.EmployeeModel;

public interface GeneralSettingsService {

  EmployeeModel getRegisteredEmployeeSettings();

  CompanyModel getRegisteredBrokerSettings();
}
