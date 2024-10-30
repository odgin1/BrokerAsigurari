package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.InsuranceProviderCompanyDto;
import java.util.List;
import java.util.UUID;

public interface InsuranceProviderCompanyRepository {

  InsuranceProviderCompanyDto getInsuranceCompanyProviderById(UUID uuid);

  List<InsuranceProviderCompanyDto> getAllInsuranceProviderCompany();
}
