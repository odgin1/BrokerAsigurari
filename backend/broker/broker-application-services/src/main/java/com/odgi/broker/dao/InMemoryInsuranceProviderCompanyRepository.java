package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.InsuranceProviderCompanyDto;
import com.odgi.broker.services.model.IDNX;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class InMemoryInsuranceProviderCompanyRepository implements InsuranceProviderCompanyRepository {

  Map<UUID, InsuranceProviderCompanyDto> insuranceProviderCompany = new HashMap<>();

  public InMemoryInsuranceProviderCompanyRepository() {
    insuranceProviderCompany.put(
      UUID.fromString("8b8b3cb6-245f-498e-86cb-692fceb3a841"),
      new InsuranceProviderCompanyDto(
        UUID.fromString("8b8b3cb6-245f-498e-86cb-692fceb3a841"),
        new IDNX("xxxxxxxxxxxxx"),
        "Moldasig"
      )
    );
    insuranceProviderCompany.put(
      UUID.fromString("01f8a611-d469-4db9-8476-05e5c6bf3d25"),
      new InsuranceProviderCompanyDto(
        UUID.fromString("01f8a611-d469-4db9-8476-05e5c6bf3d25"),
        new IDNX("1006600032750"),
        "Astera"
      )
    );
  }

  @Override
  public InsuranceProviderCompanyDto getInsuranceCompanyProviderById(UUID uuid) {
    return insuranceProviderCompany.get(uuid);
  }

  @Override
  public List<InsuranceProviderCompanyDto> getAllInsuranceProviderCompany() {
    return new ArrayList<>(insuranceProviderCompany.values());
  }

}
