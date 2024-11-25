package com.odgi.broker.services;

import com.odgi.broker.services.model.CalculateRCAEPremiumResultModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.GreenCardInsuranceDto;
import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.GreenCardZoneId;
import com.odgi.broker.services.model.TermInsurancePeriod;

public interface GreenCardInsuranceService {

  GreenCardInsuranceModel createGreenCardInsurance(GreenCardInsuranceDto gcInsuranceDto);

  DocumentFile getDocumentFile(long documentId);

  CalculateRCAEPremiumResultModel calculateRCAEPremium(String vehicleRegistrationCertificateNumber, String idnx,
    TermInsurancePeriod termInsurance, GreenCardZoneId greenCardZoneId);

}
