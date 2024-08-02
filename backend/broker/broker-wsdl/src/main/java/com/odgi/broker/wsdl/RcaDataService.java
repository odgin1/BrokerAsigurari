package com.odgi.broker.wsdl;

import com.odgi.broker.wsdl.RetryHandler.Result;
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

import static com.odgi.broker.wsdl.RcaAuthorizer.NOT_AUTHORIZED_FOR_IP_ERROR_MESSAGE;

public class RcaDataService {

  Logger log = Logger.getLogger(this.getClass().getName());

  public List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate) {
    try {
      RetryHandler<RcaDocumentKeysListResult> handler = new RetryHandler<>();
      Result<RcaDocumentKeysListResult> result = handler.tryCall(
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
        throw new RcaDataFetchException("Could not get RcaDocumentKeysList");
      }
      ArrayOfLong list = rcaDocumentKeysList.getList();
      return list.getLong();
    } catch (Exception e) {
      log.severe(
        String.format("getRcaDocumentKeysList failed with ErrorMessage: %s, startDate: %s, endDate: %s", e.getMessage(), startDate,
          endDate));
      throw new RcaDataFetchException("Could not get RcaDocumentKeysList", e);
    }
  }

  public RcaDocument getRcaDocumentById(long id) {
    try {
      RetryHandler<RcaDocumentByKeyResult> handler = new RetryHandler<>();
      Result<RcaDocumentByKeyResult> documentResult = handler.tryCall(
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
        throw new RcaDataFetchException("Could not get getRcaDocumentByKey");
      }
      return document.getItem();
    } catch (Exception e) {
      log.severe(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, id: %s", e.getMessage(), id));
      throw new RcaDataFetchException("Could not get getRcaDocumentByKey", e);
    }
  }

  public byte[] getDocumentContent(long id, ContractType contractType, DocumentType documentType) {
    try {
      RetryHandler<GetFileResponseCustom> handler = new RetryHandler<>();
      Result<GetFileResponseCustom> result = handler.tryCall(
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
        throw new RcaDataFetchException("Could not get file");
      }
      return dataResponse.getFileContent();
    } catch (Exception e) {
      log.severe(String.format("getFile failed with ErrorMessage: %s, id: %s", e.getMessage(), id));
      throw new RcaDataFetchException("Could not invoke getFile", e);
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

  private static boolean validate(String errorMessage) {
    return errorMessage == null || !errorMessage.equals(NOT_AUTHORIZED_FOR_IP_ERROR_MESSAGE);
  }
}
