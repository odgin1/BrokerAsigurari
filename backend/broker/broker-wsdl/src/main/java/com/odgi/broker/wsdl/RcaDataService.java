package com.odgi.broker.wsdl;

import com.odgi.broker.wsdl.RetryHandler.Result;
import md.rcaapi.generated.ApiResponseOfGreenCardDocument;
import md.rcaapi.generated.ApiResponseOfRcaDocument;
import md.rcaapi.generated.ArrayOfLong;
import md.rcaapi.generated.ArrayOfString;
import md.rcaapi.generated.ContractType;
import md.rcaapi.generated.DocumentType;
import md.rcaapi.generated.GetFileRequest;
import md.rcaapi.generated.GetFileResponseCustom;
import md.rcaapi.generated.GreenCardDocument;
import md.rcaapi.generated.GreenCardDocumentModel;
import md.rcaapi.generated.RcaDocument;
import md.rcaapi.generated.RcaDocumentByKeyResult;
import md.rcaapi.generated.RcaDocumentKeysListResult;
import md.rcaapi.generated.RcaDocumentModel;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.logging.Logger;

import static com.odgi.broker.wsdl.RcaAuthorizer.NOT_AUTHORIZED_FOR_IP_ERROR_MESSAGE;

public class RcaDataService {

  Logger log = Logger.getLogger(this.getClass().getName());

  public List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate) {
    try {
      RetryHandler<RcaDocumentKeysListResult, String> handler = new RetryHandler<>();
      Result<RcaDocumentKeysListResult, String> result = handler.tryCall(
        () -> {
          RcaDocumentKeysListResult rcaDocumentKeysList = RcaServiceHolder.getPort().getRcaDocumentKeysList(
            RcaAuthorizer.getToken(),
            DateUtils.toXMLGregorianCalendar(startDate),
            DateUtils.toXMLGregorianCalendar(endDate)
          );
          return new Result<>(rcaDocumentKeysList.getErrorMessage(), rcaDocumentKeysList);
        },
        response -> validate(response.errorMessage()),
        RcaAuthorizer::triggerNewTokenCreation
      );
      RcaDocumentKeysListResult rcaDocumentKeysList = result.data();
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
      RetryHandler<RcaDocumentByKeyResult, String> handler = new RetryHandler<>();
      Result<RcaDocumentByKeyResult, String> documentResult = handler.tryCall(
        () -> {
          var response = RcaServiceHolder.getPort().getRcaDocumentByKey(RcaAuthorizer.getToken(), id);
          return new Result<>(response.getErrorMessage(), response);
        },
        response -> validate(response.errorMessage()),
        RcaAuthorizer::triggerNewTokenCreation
      );
      RcaDocumentByKeyResult document = documentResult.data();
      String errorMessage = document.getErrorMessage();
      if (errorMessage != null) {
        log.severe(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, id: %s", errorMessage, id));
        throw new RcaDataException("Could not get getRcaDocumentByKey");
      }
      return document.getItem();
    } catch (Exception e) {
      log.severe(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, id: %s", e.getMessage(), id));
      throw new RcaDataException("Could not get getRcaDocumentByKey", e);
    }
  }

  public RcaDocument saveRcaDocument(RcaDocumentModel rcaDocumentModel) {
    try {
      RetryHandler<ApiResponseOfRcaDocument, ArrayOfString> handler = new RetryHandler<>();
      Result<ApiResponseOfRcaDocument, ArrayOfString> documentResult = handler.tryCall(
        () -> {
          var response = RcaServiceHolder.getPort().saveRcaDocument(RcaAuthorizer.getToken(), rcaDocumentModel);
          return new Result<>(response.getErrors(), response);
        },
        response -> validate(response.errorMessage()),
        RcaAuthorizer::triggerNewTokenCreation
      );
      ApiResponseOfRcaDocument documentResponse = documentResult.data();
      ArrayOfString errorMessage = documentResponse.getErrors();
      if (errorMessage != null) {
        log.severe(String.format("saveRcaDocument failed with ErrorMessage: %s", errorMessage));
        throw new RcaDataException("Failed to query saveRcaDocument");
      }
      return documentResponse.getResponse();
    } catch (Exception e) {
      log.severe(String.format("saveRcaDocument failed with ErrorMessage: %s", e));
      throw new RcaDataException("Failed to query saveRcaDocument", e);
    }
  }

  public GreenCardDocument saveGreenCardDocument(GreenCardDocumentModel greenCardDocumentModel) {
    try {
      RetryHandler<ApiResponseOfGreenCardDocument, ArrayOfString> handler = new RetryHandler<>();
      Result<ApiResponseOfGreenCardDocument, ArrayOfString> documentResult = handler.tryCall(
        () -> {
          var response = RcaServiceHolder.getPort().saveGreenCardDocument(RcaAuthorizer.getToken(), greenCardDocumentModel);
          return new Result<>(response.getErrors(), response);
        },
        response -> validate(response.errorMessage()),
        RcaAuthorizer::triggerNewTokenCreation
      );
      ApiResponseOfGreenCardDocument documentResponse = documentResult.data();
      ArrayOfString errorMessage = documentResponse.getErrors();
      if (errorMessage != null) {
        log.severe(String.format("saveGreenCardDocument failed with ErrorMessage: %s", errorMessage));
        throw new RcaDataException("Failed to query saveGreenCardDocument");
      }
      return documentResponse.getResponse();
    } catch (Exception e) {
      log.severe(String.format("saveGreenCardDocument failed with ErrorMessage: %s", e));
      throw new RcaDataException("Failed to query saveGreenCardDocument", e);
    }
  }


  public byte[] getDocumentContent(long id, ContractType contractType, DocumentType documentType) {
    try {
      RetryHandler<GetFileResponseCustom, String> handler = new RetryHandler<>();
      Result<GetFileResponseCustom, String> result = handler.tryCall(
        () -> {
          GetFileRequest request = new GetFileRequest();
          request.setDocumentId(id);
          request.setContractType(contractType);
          request.setDocumentType(documentType);
          GetFileResponseCustom fileResponseCustom = RcaServiceHolder.getPort().getFile(RcaAuthorizer.getToken(), request);
          return new Result<>(fileResponseCustom.getErrorMessage(), fileResponseCustom);
        },
        response -> !response.data().isIsSuccess() && validate(response.errorMessage()),
        RcaAuthorizer::triggerNewTokenCreation
      );
      GetFileResponseCustom dataResponse = result.data();
      if (!dataResponse.isIsSuccess()) {
        String errorMessage = dataResponse.getErrorMessage();
        log.severe(String.format("getFile failed with ErrorMessage: %s, id: %s", errorMessage, id));
        throw new RcaDataException("Could not get file");
      }
      return dataResponse.getFileContent();
    } catch (Exception e) {
      log.severe(String.format("getFile failed with ErrorMessage: %s, id: %s", e.getMessage(), id));
      throw new RcaDataException("Could not invoke getFile", e);
    }
  }

  public void aaa() {
//    CalculateRCAIPremiumResponseCustom rcaCalculationResponse = RcaServiceHolder.getPort().calculateRCAIPremium();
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
    return errorMessage == null || !errorMessage.equals(NOT_AUTHORIZED_FOR_IP_ERROR_MESSAGE);
  }
}
