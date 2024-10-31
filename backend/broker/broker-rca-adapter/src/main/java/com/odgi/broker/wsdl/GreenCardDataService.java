package com.odgi.broker.wsdl;

import md.rcaapi.generated.*;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.logging.Logger;

public class GreenCardDataService {

  //TODO: Add proper logging

  Logger log = Logger.getLogger(this.getClass().getName());
  private final RcaTokenHolder rcaTokenHolder;
  private final RcaExportServiceSoap rcaServicePort;

//  //TODO: Add spring DI
//  public GreenCardDataService() {
//    this(RcaTokenHandler.getInstance(), RcaServiceHolder.getPort());
//  }

  public GreenCardDataService(RcaTokenHolder rcaTokenHolder, RcaExportServiceSoap rcaServicePort) {
    this.rcaTokenHolder = rcaTokenHolder;
    this.rcaServicePort = rcaServicePort;
  }

  //TODO: refactor as saveGreenCardDocument()
  public List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate) {
    try {
      GreenCardDocumentKeysListResult rcaDocumentKeysList = rcaServicePort.getGreenCardDocumentKeysList(
        rcaTokenHolder.getToken(),
        DateUtils.toXMLGregorianCalendar(startDate),
        DateUtils.toXMLGregorianCalendar(endDate)
      );
      String errorMessage = rcaDocumentKeysList.getErrorMessage();
      if (errorMessage != null) {
        log.severe(
          String.format("getRcaDocumentKeysList failed with ErrorMessage: %s, startDate: %s, endDate: %s", errorMessage, startDate,
            endDate));
        throw new RcaDataException("Could not get RcaDocumentKeysList");
      }
      ArrayOfLong list = rcaDocumentKeysList.getList();
      return list.getLong();
    } catch (Exception e) {
      log.severe(
        String.format("getRcaDocumentKeysList failed with ErrorMessage: %s, startDate: %s, endDate: %s", e.getMessage(), startDate,
          endDate));
      throw new RcaDataException("Could not get RcaDocumentKeysList", e);
    }
  }

  //TODO: refactor as saveGreenCardDocument()
  public GreenCardDocument getGreenCardDocumentById(long id) {
    try {
      GreenCardDocumentByKeyResult response = rcaServicePort.getGreenCardDocumentByKey(rcaTokenHolder.getToken(), id);
      String errorMessage = response.getErrorMessage();
      if (errorMessage != null) {
        log.severe(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, id: %s", errorMessage, id));
        throw new RcaDataException("Could not get getRcaDocumentByKey");
      }
      return response.getItem();
    } catch (Exception e) {
      log.severe(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, id: %s", e.getMessage(), id));
      throw new RcaDataException("Could not get getRcaDocumentByKey", e);
    }
  }

  public GreenCardDocument saveGreenCardDocument(GreenCardDocumentModel greenCardDocumentModel) {
    ApiResponseOfGreenCardDocument response;
    try {
      response = rcaServicePort.saveGreenCardDocument(rcaTokenHolder.getToken(), greenCardDocumentModel);
    } catch (Exception e) {
      log.severe(String.format("saveGreenCardDocument failed with ErrorMessage: %s", e));
      throw new RcaDataException("Failed to query saveGreenCardDocument", e);
    }
    if (!response.isSuccess()) {
      ArrayOfString errorMessage = response.getErrors();
      if (errorMessage != null) {
        log.severe(String.format("saveGreenCardDocument failed with ErrorMessage: %s", errorMessage.getString()));
        throw RcaDataException.of("Failed to query saveGreenCardDocument", errorMessage.getString());
      } else {
        throw new RcaDataException("Failed to query saveGreenCardDocument");
      }
    }
    return response.getResponse();
  }

  //TODO: refactor as saveGreenCardDocument()
  public byte[] getDocumentContent(long id, ContractType contractType, DocumentType documentType) {
    try {
      GetFileRequest request = new GetFileRequest();
      request.setDocumentId(id);
      request.setContractType(contractType);
      request.setDocumentType(documentType);
      GetFileResponseModel fileResponseModel = rcaServicePort.getFile(rcaTokenHolder.getToken(), request);

      if (!fileResponseModel.isIsSuccess()) {
        String errorMessage = fileResponseModel.getErrorMessage();
        log.severe(String.format("getFile failed with ErrorMessage: %s, id: %s", errorMessage, id));
        throw new RcaDataException("Could not get file");
      }
      return fileResponseModel.getFileContent();
    } catch (Exception e) {
      log.severe(String.format("getFile failed with ErrorMessage: %s, id: %s", e.getMessage(), id));
      throw new RcaDataException("Could not invoke getFile", e);
    }
  }

  private static boolean validate(ArrayOfString arrayOfString) {
    List<String> errors = arrayOfString.getString();
    for (String error : errors) {
      if (validate(error)) {
        return true;
      }
    }
    return false;
  }

  private static boolean validate(String errorMessage) {
    return errorMessage == null || !errorMessage.equals(RcaTokenHandler.NOT_AUTHORIZED_FOR_IP_ERROR_MESSAGE);
  }
}
