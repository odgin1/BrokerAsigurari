package com.odgi.broker.services;

import com.odgi.broker.services.model.RcaInsuranceModel;
import java.time.ZonedDateTime;
import java.util.List;

public interface RcaDataService {

  RcaInsuranceModel getRcaDocumentById(long id);

  byte[] getDocumentContent(long id);

  RcaInsuranceModel createRCAInsurance(RcaInsuranceModel rcaInsuranceModel);

  List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate);
}
