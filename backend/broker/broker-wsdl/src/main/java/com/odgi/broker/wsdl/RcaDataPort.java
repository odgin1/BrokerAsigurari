package com.odgi.broker.wsdl;

import md.rcaapi.generated.ArrayOfLong;
import md.rcaapi.generated.ContractType;
import md.rcaapi.generated.DocumentType;
import md.rcaapi.generated.GetFileRequest;
import md.rcaapi.generated.GetFileResponseCustom;
import md.rcaapi.generated.RcaDocument;
import md.rcaapi.generated.RcaDocumentByKeyResult;
import md.rcaapi.generated.RcaDocumentKeysListResult;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.logging.Logger;

public class RcaDataPort {
  Logger log = Logger.getLogger(this.getClass().getName());

  public List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate) {
    RcaDocumentKeysListResult rcaDocumentKeysList = RcaServiceHolder.getPort().getRcaDocumentKeysList(
      RcaAuthorizer.getToken(),
      DateUtils.toXMLGregorianCalendar(startDate),
      DateUtils.toXMLGregorianCalendar(endDate)
    );

    String errorMessage = rcaDocumentKeysList.getErrorMessage();
    if (errorMessage != null) {
      log.severe(String.format("RcaDocumentKeysList.getErrorMessage(): %s, startDate: %s, endDate: %s", errorMessage, startDate, endDate));
      throw new RcaDataFetchException("Could not get RcaDocumentKeysList");
    }
    ArrayOfLong list = rcaDocumentKeysList.getList();
    return list.getLong();
  }

  public RcaDocument getRcaDocumentById(long id) {
    RcaDocumentByKeyResult document = RcaServiceHolder.getPort().getRcaDocumentByKey(RcaAuthorizer.getToken(), id);
    String errorMessage = document.getErrorMessage();
    if (errorMessage != null) {
      log.severe(String.format("RcaDocumentByKeyResult.getErrorMessage(): %s, id: %s", errorMessage, id));
      throw new RcaDataFetchException("Could not get getRcaDocumentByKey");
    }
    return document.getItem();
  }

  public byte[] getDocumentContent(long id, ContractType contractType, DocumentType documentType) {
    GetFileRequest request = new GetFileRequest();
    request.setDocumentId(id);
    request.setContractType(contractType);
    request.setDocumentType(documentType);
    GetFileResponseCustom fileResponseCustom = RcaServiceHolder.getPort().getFile(RcaAuthorizer.getToken(), request);
    if (!fileResponseCustom.isIsSuccess()){
      log.severe(String.format("Could not getFile() with id : %s", id));
      throw new RcaDataFetchException("Could not get file");
    }
    String errorMessage = fileResponseCustom.getErrorMessage();
    if (errorMessage != null) {
      log.severe(String.format("RcaDocumentByKeyResult.getErrorMessage(): %s, id", errorMessage));
      throw new RcaDataFetchException("Could not get file");
    }
    return fileResponseCustom.getFileContent();
  }


}
