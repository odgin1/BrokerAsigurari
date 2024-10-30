package com.odgi.broker.services;

import com.odgi.broker.services.model.IDNX;
import java.util.UUID;

public interface InsuranceCompanyProviderService {

  IDNX getIDNO(UUID uuid);
}
