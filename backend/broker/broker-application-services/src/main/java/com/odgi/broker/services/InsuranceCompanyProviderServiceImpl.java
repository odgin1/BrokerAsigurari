package com.odgi.broker.services;

import com.odgi.broker.dao.InsuranceProviderCompanyRepository;
import com.odgi.broker.services.model.IDNX;
import java.util.UUID;

public class InsuranceCompanyProviderServiceImpl implements InsuranceCompanyProviderService {

  InsuranceProviderCompanyRepository insuranceProviderCompanyRepository;

  public InsuranceCompanyProviderServiceImpl(InsuranceProviderCompanyRepository insuranceProviderCompanyRepository) {
    this.insuranceProviderCompanyRepository = insuranceProviderCompanyRepository;
  }

  @Override
  public IDNX getIDNO(UUID uuid) {
    return insuranceProviderCompanyRepository.getInsuranceCompanyProviderById(uuid).idnx();
  }
}
