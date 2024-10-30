package com.odgi.broker.services;

import com.odgi.broker.dao.GeneralSettingsRepository;
import com.odgi.broker.services.model.CompanyModel;
import com.odgi.broker.services.model.EmployeeModel;

public class GeneralSettingsServiceImpl implements GeneralSettingsService {

  private final GeneralSettingsRepository generalSettingsRepository;

  public GeneralSettingsServiceImpl(GeneralSettingsRepository generalSettingsRepository) {
    this.generalSettingsRepository = generalSettingsRepository;
  }

  @Override
  public EmployeeModel getRegisteredEmployeeSettings() {
    return new EmployeeModel(generalSettingsRepository.getRegisteredEmployeeSettings().idnp());
  }

  @Override
  public CompanyModel getRegisteredBrokerSettings() {
    return new CompanyModel(generalSettingsRepository.getRegisteredBrokerSettings().idno());
  }
}
