package com.odgi.broker.services;

import com.odgi.broker.services.model.CalculateRCAEPremiumModel;
import com.odgi.broker.services.model.CalculateRCAEPremiumResultModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.GreenCardInsuranceModel;
import java.time.ZonedDateTime;
import java.util.List;

public interface GreenCardDataService {

  GreenCardInsuranceModel getGreenCardDocumentById(long id);

  DocumentFile getDocumentFile(long id);

  GreenCardInsuranceModel createGreenCardInsurance(GreenCardInsuranceModel greenCardInsuranceModel);

  List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate);

  CalculateRCAEPremiumResultModel calculateRCAEPremium(CalculateRCAEPremiumModel calculateRCAIPremiumModel);

}
