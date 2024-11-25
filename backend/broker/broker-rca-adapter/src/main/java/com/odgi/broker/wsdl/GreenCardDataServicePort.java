package com.odgi.broker.wsdl;

import com.odgi.broker.services.GreenCardDataService;
import com.odgi.broker.services.model.CanceledModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.GreenCardZoneId;
import com.odgi.broker.services.model.TermInsurancePeriod;
import md.rcaapi.generated.*;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.logging.Logger;

import static com.odgi.broker.wsdl.CommonDataServicePortHelper.*;

public class GreenCardDataServicePort implements GreenCardDataService {

  //TODO: Add proper logging
  Logger log = Logger.getLogger(this.getClass().getName());
  private final RcaTokenHolder rcaTokenHolder;
  private final RcaExportServiceSoap rcaServicePort;

  public GreenCardDataServicePort(RcaTokenHolder rcaTokenHolder, RcaExportServiceSoap rcaServicePort) {
    this.rcaTokenHolder = rcaTokenHolder;
    this.rcaServicePort = rcaServicePort;
  }

  @Override
  public List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate) {
    GreenCardDocumentKeysListResult rcaDocumentKeysList;
    try {
      rcaDocumentKeysList = rcaServicePort.getGreenCardDocumentKeysList(
        rcaTokenHolder.getToken(),
        DateUtils.toXMLGregorianCalendar(startDate),
        DateUtils.toXMLGregorianCalendar(endDate)
      );
    } catch (Exception e) {
      log.severe(
        String.format("getRcaDocumentKeysList failed with ErrorMessage: %s, startDate: %s, expireDate: %s", e.getMessage(), startDate,
          endDate));
      throw new RcaDataException("Could not get RcaDocumentKeysList", e);
    }
    String errorMessage = rcaDocumentKeysList.getErrorMessage();
    if (errorMessage != null) {
      log.severe(
        String.format("getRcaDocumentKeysList failed with ErrorMessage: %s, startDate: %s, expireDate: %s", errorMessage, startDate,
          endDate));
      throw RcaDataException.of("Could not get RcaDocumentKeysList", errorMessage);
    }
    ArrayOfLong list = rcaDocumentKeysList.getList();
    return list.getLong();
  }

  @Override
  public GreenCardInsuranceModel getGreenCardDocumentById(long id) {
    GreenCardDocumentByKeyResult response;
    try {
      response = rcaServicePort.getGreenCardDocumentByKey(rcaTokenHolder.getToken(), id);
    } catch (Exception e) {
      log.severe(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, rcaDocumentId: %s", e.getMessage(), id));
      throw new RcaDataException("Could not get getRcaDocumentByKey", e);
    }
    String errorMessage = response.getErrorMessage();
    if (errorMessage != null) {
      log.severe(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, rcaDocumentId: %s", errorMessage, id));
      throw RcaDataException.of("Could not get getRcaDocumentByKey", errorMessage);
    }
    return from(response.getItem());
  }

  @Override
  public DocumentFile getDocumentContent(long id) {
    GetFileResponseModel fileResponseModel;
    try {
      GetFileRequest request = new GetFileRequest();
      request.setDocumentId(id);
      request.setContractType(ContractType.CV);
      request.setDocumentType(DocumentType.INSURANCE_POLICY);
      fileResponseModel = rcaServicePort.getFile(rcaTokenHolder.getToken(), request);
    } catch (Exception e) {
      log.severe(String.format("getFile failed with ErrorMessage: %s, rcaDocumentId: %s", e.getMessage(), id));
      throw new RcaDataException("Could not invoke getFile", e);
    }
    if (!fileResponseModel.isIsSuccess()) {
      String errorMessage = fileResponseModel.getErrorMessage();
      log.severe(String.format("getFile failed with ErrorMessage: %s, rcaDocumentId: %s", errorMessage, id));
      throw new RcaDataException("Could not get file");
    }
    return new DocumentFile(fileResponseModel.getFileContent(), fileResponseModel.getURL());
  }

  @Override
  public GreenCardInsuranceModel createGreenCardInsurance(GreenCardInsuranceModel greenCardInsuranceModel) {
    GreenCardDocumentModel greenCardDocumentModel = new GreenCardDocumentModel();
    greenCardDocumentModel.setEmployee(createEmployeeInput(greenCardInsuranceModel));
    greenCardDocumentModel.setBroker(createBrokerModel(greenCardInsuranceModel));
    greenCardDocumentModel.setCompany(createCompanyModel(greenCardInsuranceModel));
    greenCardDocumentModel.setInsuredPhysicalPerson(createPhysicalPersonModel(greenCardInsuranceModel));
    greenCardDocumentModel.setInsuredJuridicalPerson(createJuridicalPersonModel(greenCardInsuranceModel));
    greenCardDocumentModel.setInsuredTrailer(null); //TODO add optional InsuredTrailer
    greenCardDocumentModel.setInsuredVehicle(createVehicleModel(greenCardInsuranceModel));
    XMLGregorianCalendar startDate = DateUtils.toXMLGregorianCalendar(greenCardInsuranceModel.getStartDate());
    greenCardDocumentModel.setStartDate(startDate);
    XMLGregorianCalendar paymentDate = DateUtils.toXMLGregorianCalendar(greenCardInsuranceModel.getPaymentDate());
    greenCardDocumentModel.setPaymentDate(paymentDate);
    TermInsurancePeriod termInsurancePeriod = greenCardInsuranceModel.getTermInsurancePeriod();
    TermInsuranceEnum termInsurance = TermInsuranceEnum.fromValue(termInsurancePeriod.value());
    greenCardDocumentModel.setTermInsurance(termInsurance);
    greenCardDocumentModel.setPaymentMode(PaymentModeEnum.TRANSFER); //TODO cash?
    greenCardDocumentModel.setPossessionBase(PossessionBaseEnum.PROPERTY);
    GreenCardZoneEnum greenCardZone = null;
    if (greenCardInsuranceModel.getGreenCardZoneId().equals(GreenCardZoneId.EU)) {
      greenCardZone = GreenCardZoneEnum.Z_3;
    } else if (greenCardInsuranceModel.getGreenCardZoneId().equals(GreenCardZoneId.UKRAINE)) {
      greenCardZone = GreenCardZoneEnum.Z_1;
    }
    greenCardDocumentModel.setGreenCardZone(greenCardZone);
    greenCardDocumentModel.setFiscalDocumentNumber("0015");//TODO Where to take this from??? Cec de casa sau nr contului catre plata
    GreenCardDocument greenCardDocument = saveGreenCardDocument(greenCardDocumentModel);
    return from(greenCardDocument);
  }

  private GreenCardDocument saveGreenCardDocument(GreenCardDocumentModel greenCardDocumentModel) {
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

  private static GreenCardInsuranceModel from(GreenCardDocument greenCardDocument) {
    com.odgi.broker.services.model.PhysicalPersonModel physicalPersonModel = null;
    com.odgi.broker.services.model.JuridicalPersonModel juridicalPersonModel = null;
    Person person = greenCardDocument.getPerson();
    if (person != null) {
      if (person.isIsJuridical()) {
        juridicalPersonModel = toJuridical(person);
      } else {
        physicalPersonModel = toPhysical(person);
      }
    }

    CanceledModel canceledModel = null;
    if (greenCardDocument.isIsCanceled()) {
      canceledModel = new CanceledModel(
        DateUtils.toLocalDateTime(greenCardDocument.getCanceledDate()),
        greenCardDocument.getCanceledSum(),
        greenCardDocument.getCanceledCoefficient()
      );
    }

    return new GreenCardInsuranceModel(
      greenCardDocument.getId(),
      greenCardDocument.getContractNumber(),
      toCompany(greenCardDocument.getBrokerAgent()),
      toCompany(greenCardDocument.getCompany()),
      physicalPersonModel,
      juridicalPersonModel,
      toVehicle(greenCardDocument.getVehicle()),
      DateUtils.toLocalDateTime(greenCardDocument.getStartDate()),
      DateUtils.toLocalDateTime(greenCardDocument.getExpiryDate()),
      canceledModel
    );
  }

//  private static boolean validate(ArrayOfString arrayOfString) {
//    List<String> errors = arrayOfString.getString();
//    for (String error : errors) {
//      if (validate(error)) {
//        return true;
//      }
//    }
//    return false;
//  }
//
//  private static boolean validate(String errorMessage) {
//    return errorMessage == null || !errorMessage.equals(RcaTokenHandler.NOT_AUTHORIZED_FOR_IP_ERROR_MESSAGE);
//  }
}
