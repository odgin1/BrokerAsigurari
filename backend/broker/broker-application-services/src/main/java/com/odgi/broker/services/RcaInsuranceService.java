package com.odgi.broker.services;

import com.odgi.broker.services.model.CalculateRCAIPremiumResultModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.RcaInsuranceDto;
import com.odgi.broker.services.model.RcaInsuranceModel;

public interface RcaInsuranceService {

  RcaInsuranceModel createRCAInsurance(RcaInsuranceDto rcaInsurancedto);

  DocumentFile getDocumentFile(long documentId);

  CalculateRCAIPremiumResultModel calculateRCAIPremium(String vehicleRegistrationCertificateNumber, String idnx);
}
