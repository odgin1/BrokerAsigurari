package com.odgi.broker.services;

import com.odgi.broker.services.model.CalculateRCAIPremiumModel;
import com.odgi.broker.services.model.CalculateRCAIPremiumResultModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.RcaInsuranceModel;
import java.time.ZonedDateTime;
import java.util.List;

public interface RcaDataService {

  RcaInsuranceModel getRcaDocumentById(long id);

  DocumentFile getDocumentFile(long id);

  RcaInsuranceModel createRCAInsurance(RcaInsuranceModel rcaInsuranceModel);

  List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate);

  CalculateRCAIPremiumResultModel calculateRCAIPremium(CalculateRCAIPremiumModel calculateRCAIPremiumModel);
}
