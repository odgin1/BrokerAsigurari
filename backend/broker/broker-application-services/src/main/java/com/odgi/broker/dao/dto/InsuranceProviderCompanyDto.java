package com.odgi.broker.dao.dto;

import com.odgi.broker.services.model.IDNX;
import java.util.UUID;

public record InsuranceProviderCompanyDto(UUID uuid, IDNX idnx, String companyName) {


}
