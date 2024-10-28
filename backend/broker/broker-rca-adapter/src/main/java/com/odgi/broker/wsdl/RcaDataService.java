package com.odgi.broker.wsdl;

import md.rcaapi.generated.ApiResponseOfGreenCardDocument;
import md.rcaapi.generated.ApiResponseOfRcaDocument;
import md.rcaapi.generated.ArrayOfLong;
import md.rcaapi.generated.ArrayOfString;
import md.rcaapi.generated.ContractType;
import md.rcaapi.generated.DocumentType;
import md.rcaapi.generated.GetFileRequest;
import md.rcaapi.generated.GetFileResponseModel;
import md.rcaapi.generated.GreenCardDocument;
import md.rcaapi.generated.GreenCardDocumentModel;
import md.rcaapi.generated.RcaDocument;
import md.rcaapi.generated.RcaDocumentKeysListResult;
import md.rcaapi.generated.RcaDocumentModel;
import md.rcaapi.generated.RcaExportServiceSoap;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.logging.Logger;

public class RcaDataService {

  Logger log = Logger.getLogger(this.getClass().getName());
  private final RcaTokenHolder rcaTokenHolder;
  private final RcaExportServiceSoap rcaServicePort;

  public RcaDataService() {
    this(RcaTokenHandler.getInstance(), RcaServiceHolder.getPort());
  }

  public RcaDataService(RcaTokenHolder rcaTokenHolder, RcaExportServiceSoap rcaServicePort) {
    this.rcaTokenHolder = rcaTokenHolder;
    this.rcaServicePort = rcaServicePort;
  }

  public List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate) {
    try {
      RcaDocumentKeysListResult rcaDocumentKeysList = rcaServicePort.getRcaDocumentKeysList(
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

  public RcaDocument getRcaDocumentById(long id) {
    try {
      var response = rcaServicePort.getRcaDocumentByKey(rcaTokenHolder.getToken(), id);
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

  public RcaDocument saveRcaDocument(RcaDocumentModel rcaDocumentModel) {
    try {
      var response = rcaServicePort.saveRcaDocument(rcaTokenHolder.getToken(), rcaDocumentModel);
      ArrayOfString errorMessage = response.getErrors();
      if (errorMessage != null) {
        log.severe(String.format("saveRcaDocument failed with ErrorMessage: %s", errorMessage));
        throw new RcaDataException("Failed to query saveRcaDocument");
      }
      return response.getResponse();
    } catch (Exception e) {
      log.severe(String.format("saveRcaDocument failed with ErrorMessage: %s", e));
      throw new RcaDataException("Failed to query saveRcaDocument", e);
    }
  }

  public GreenCardDocument saveGreenCardDocument(GreenCardDocumentModel greenCardDocumentModel) {
    try {
      var response = rcaServicePort.saveGreenCardDocument(rcaTokenHolder.getToken(), greenCardDocumentModel);
      ArrayOfString errorMessage = response.getErrors();
      if (errorMessage != null) {
        log.severe(String.format("saveGreenCardDocument failed with ErrorMessage: %s", errorMessage));
        throw new RcaDataException("Failed to query saveGreenCardDocument");
      }
      return response.getResponse();
    } catch (Exception e) {
      log.severe(String.format("saveGreenCardDocument failed with ErrorMessage: %s", e));
      throw new RcaDataException("Failed to query saveGreenCardDocument", e);
    }
  }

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

  public void aaa() {
//    CalculateRCAIPremiumResponseModel rcaCalculationResponse = RcaServiceHolder.getPort().calculateRCAIPremium();
//    rcaCalculationResponse.getErrorMessage();
//    rcaCalculationResponse.isIsSuccess();
//    rcaCalculationResponse.getBonusMalusClass();
//    rcaCalculationResponse.getPrimeSum();
//    rcaCalculationResponse.getPersonFirstName();
//    rcaCalculationResponse.getPersonLastName();
//    rcaCalculationResponse.getTerritory();
//    rcaCalculationResponse.getVehicleMark();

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
