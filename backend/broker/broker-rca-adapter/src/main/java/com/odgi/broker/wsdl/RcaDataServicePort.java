package com.odgi.broker.wsdl;

import com.odgi.broker.services.RcaDataService;
import com.odgi.broker.services.model.CalculateRCAIPremiumModel;
import com.odgi.broker.services.model.CalculateRCAIPremiumResultModel;
import com.odgi.broker.services.model.CanceledModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.RcaInsuranceModel;
import md.rcaapi.generated.ApiResponseOfRcaDocument;
import md.rcaapi.generated.ArrayOfLong;
import md.rcaapi.generated.ArrayOfString;
import md.rcaapi.generated.CalculateRCAIPremiumRequest;
import md.rcaapi.generated.CalculateRCAIPremiumResponseModel;
import md.rcaapi.generated.ContractType;
import md.rcaapi.generated.DocumentType;
import md.rcaapi.generated.EmployeeInput;
import md.rcaapi.generated.GetFileRequest;
import md.rcaapi.generated.GetFileResponseModel;
import md.rcaapi.generated.OperatingModeEnum;
import md.rcaapi.generated.PaymentModeEnum;
import md.rcaapi.generated.Person;
import md.rcaapi.generated.PossessionBaseEnum;
import md.rcaapi.generated.RcaDocument;
import md.rcaapi.generated.RcaDocumentByKeyResult;
import md.rcaapi.generated.RcaDocumentKeysListResult;
import md.rcaapi.generated.RcaDocumentModel;
import md.rcaapi.generated.RcaExportServiceSoap;
import md.rcaapi.generated.TermInsuranceEnum;
import md.rcaapi.generated.TerritoriesEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.ZonedDateTime;
import java.util.List;

import static com.odgi.broker.wsdl.CommonDataServicePortHelper.createBrokerModel;
import static com.odgi.broker.wsdl.CommonDataServicePortHelper.createCompanyModel;
import static com.odgi.broker.wsdl.CommonDataServicePortHelper.createEmployeeInput;
import static com.odgi.broker.wsdl.CommonDataServicePortHelper.createJuridicalPersonModel;
import static com.odgi.broker.wsdl.CommonDataServicePortHelper.createPhysicalPersonModel;
import static com.odgi.broker.wsdl.CommonDataServicePortHelper.createVehicleModel;
import static com.odgi.broker.wsdl.CommonDataServicePortHelper.toCompany;
import static com.odgi.broker.wsdl.CommonDataServicePortHelper.toJuridical;
import static com.odgi.broker.wsdl.CommonDataServicePortHelper.toPhysical;
import static com.odgi.broker.wsdl.CommonDataServicePortHelper.toVehicle;

public class RcaDataServicePort implements RcaDataService {

  //TODO: Add proper logging
  private static final Logger LOGGER = LoggerFactory.getLogger(RcaDataServicePort.class);
  private final RcaTokenHolder rcaTokenHolder;
  private final RcaExportServiceSoap rcaServicePort;

  public RcaDataServicePort(RcaTokenHolder rcaTokenHolder, RcaExportServiceSoap rcaServicePort) {
    this.rcaTokenHolder = rcaTokenHolder;
    this.rcaServicePort = rcaServicePort;
  }

  @Override
  public List<Long> getRcaDocumentDateRangeIds(ZonedDateTime startDate, ZonedDateTime endDate) {
    RcaDocumentKeysListResult response;
    try {
      response = rcaServicePort.getRcaDocumentKeysList(
        rcaTokenHolder.getToken(),
        DateUtils.toXMLGregorianCalendar(startDate),
        DateUtils.toXMLGregorianCalendar(endDate)
      );
    } catch (Exception e) {
      LOGGER.error(
        String.format("getRcaDocumentKeysList failed with ErrorMessage: %s, startDate: %s, expireDate: %s", e.getMessage(), startDate,
          endDate));
      throw new RcaDataException("Could not get RcaDocumentKeysList", e);
    }
    String errorMessage = response.getErrorMessage();
    if (errorMessage != null) {
      LOGGER.error(
        String.format("getRcaDocumentKeysList failed with ErrorMessage: %s, startDate: %s, expireDate: %s", errorMessage, startDate,
          endDate));
      throw RcaDataException.of("Could not get RcaDocumentKeysList", errorMessage);
    }
    ArrayOfLong list = response.getList();
    return list.getLong();
  }

  @Override
  public CalculateRCAIPremiumResultModel calculateRCAIPremium(CalculateRCAIPremiumModel calculateRCAIPremiumModel) {
    CalculateRCAIPremiumResponseModel response;
    try {
      CalculateRCAIPremiumRequest request = new CalculateRCAIPremiumRequest();
      EmployeeInput employeeInput = new EmployeeInput();
      employeeInput.setIDNP(calculateRCAIPremiumModel.employeeModel().idnp().value());
      request.setEmployee(employeeInput);
      request.setIDNX(calculateRCAIPremiumModel.personIdnx().value());
      request.setTerritory(TerritoriesEnum.fromValue(calculateRCAIPremiumModel.territory()));
      request.setOperatingModes(calculateRCAIPremiumModel.operatingMode());
      request.setPersonIsJuridical(calculateRCAIPremiumModel.personIsJuridical());
      request.setVehicleRegistrationCertificateNumber(calculateRCAIPremiumModel.vehicleRegistrationCertificateNumber());
      response = rcaServicePort.calculateRCAIPremium(rcaTokenHolder.getToken(), request);
    } catch (Exception e) {
      LOGGER.error(String.format("calculateRCAIPremium failed with ErrorMessage: %s", e.getMessage()));
      throw new RcaDataException("Could not get calculateRCAIPremium", e);
    }
    if (!response.isIsSuccess()) {
      String errorMessage = response.getErrorMessage();
      LOGGER.error(String.format("calculateRCAIPremium failed with ErrorMessage: %s", errorMessage));
      throw RcaDataException.of("Could not get calculateRCAIPremium", errorMessage);
    }
    return new CalculateRCAIPremiumResultModel(
      response.getPrimeSum(),
      response.getBonusMalusClass(),
      response.getTerritory().value(),
      response.getPersonFirstName(),
      response.getPersonLastName(),
      response.getVehicleMark(),
      response.getVehicleModel(),
      response.getVehicleRegistrationNumber()
    );
  }

  @Override
  public RcaInsuranceModel getRcaDocumentById(long id) {
    RcaDocumentByKeyResult response;
    try {
      response = rcaServicePort.getRcaDocumentByKey(rcaTokenHolder.getToken(), id);
    } catch (Exception e) {
      LOGGER.error(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, rcaDocumentId: %s", e.getMessage(), id));
      throw new RcaDataException("Could not get getRcaDocumentByKey", e);
    }
    String errorMessage = response.getErrorMessage();
    if (errorMessage != null) {
      LOGGER.error(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, rcaDocumentId: %s", errorMessage, id));
      throw RcaDataException.of("Could not get getRcaDocumentByKey", errorMessage);
    }
    return from(response.getItem());
  }

  @Override
  public DocumentFile getDocumentFile(long id) {
    GetFileResponseModel fileResponseModel;
    try {
      GetFileRequest request = new GetFileRequest();
      request.setDocumentId(id);
      request.setContractType(ContractType.RCAI);
      request.setDocumentType(DocumentType.INSURANCE_POLICY);
      fileResponseModel = rcaServicePort.getFile(rcaTokenHolder.getToken(), request);
    } catch (Exception e) {
      LOGGER.error(String.format("getFile failed with ErrorMessage: %s, rcaDocumentId: %s", e.getMessage(), id));
      throw new RcaDataException("Could not invoke getFile", e);
    }
    if (!fileResponseModel.isIsSuccess()) {
      String errorMessage = fileResponseModel.getErrorMessage();
      LOGGER.error(String.format("getFile failed with ErrorMessage: %s, rcaDocumentId: %s", errorMessage, id));
      throw RcaDataException.of("Could not get file", errorMessage);
    }
    return new DocumentFile(fileResponseModel.getFileContent(), fileResponseModel.getURL());
  }

  @Override
  public RcaInsuranceModel createRCAInsurance(RcaInsuranceModel rcaInsuranceModel) {
    RcaDocumentModel rcaDocumentModel = new RcaDocumentModel();
    rcaDocumentModel.setEmployee(createEmployeeInput(rcaInsuranceModel));
    rcaDocumentModel.setBroker(createBrokerModel(rcaInsuranceModel));
    rcaDocumentModel.setCompany(createCompanyModel(rcaInsuranceModel));
    rcaDocumentModel.setInsuredPhysicalPerson(createPhysicalPersonModel(rcaInsuranceModel));
    rcaDocumentModel.setInsuredJuridicalPerson(createJuridicalPersonModel(rcaInsuranceModel));
    rcaDocumentModel.setInsuredTrailer(null);//TODO add optional InsuredTrailer
    rcaDocumentModel.setInsuredVehicle(createVehicleModel(rcaInsuranceModel));
    XMLGregorianCalendar startDate = DateUtils.toXMLGregorianCalendar(rcaInsuranceModel.getStartDate());
    rcaDocumentModel.setStartDate(startDate);
    XMLGregorianCalendar paymentDate = DateUtils.toXMLGregorianCalendar(rcaInsuranceModel.getPaymentDate());
    rcaDocumentModel.setPaymentDate(paymentDate);
    rcaDocumentModel.setTermInsurance(TermInsuranceEnum.M_12);
    rcaDocumentModel.setPaymentMode(PaymentModeEnum.TRANSFER); //TODO cash?
    rcaDocumentModel.setOperatingMode(OperatingModeEnum.USUAL);
    rcaDocumentModel.setPossessionBase(PossessionBaseEnum.PROPERTY);
    rcaDocumentModel.setFiscalDocumentNumber("0014"); //TODO Where to take this from??? Cec de casa sau nr contului catre plata

    RcaDocument rcaDocumentResponse = saveRcaDocument(rcaDocumentModel);
    return from(rcaDocumentResponse);
  }

  private RcaDocument saveRcaDocument(RcaDocumentModel rcaDocumentModel) {
    ApiResponseOfRcaDocument response;
    try {
      response = rcaServicePort.saveRcaDocument(rcaTokenHolder.getToken(), rcaDocumentModel);
    } catch (Exception e) {
      LOGGER.error(String.format("saveRcaDocument failed with ErrorMessage: %s", e));
      throw new RcaDataException("Failed to query saveRcaDocument", e);
    }
    if (!response.isSuccess()) {
      ArrayOfString errorMessage = response.getErrors();
      if (errorMessage != null) {
        LOGGER.error(String.format("saveRcaDocument failed with ErrorMessage: %s", errorMessage.getString()));
        throw RcaDataException.of("Failed to query saveRcaDocument", errorMessage.getString());
      } else {
        throw new RcaDataException("Failed to query saveGreenCardDocument");
      }
    }
    return response.getResponse();
  }

  private static RcaInsuranceModel from(RcaDocument rcaDocument) {
    com.odgi.broker.services.model.PhysicalPersonModel physicalPersonModel = null;
    com.odgi.broker.services.model.JuridicalPersonModel juridicalPersonModel = null;
    Person person = rcaDocument.getPerson();
    if (person != null) {
      if (person.isIsJuridical()) {
        juridicalPersonModel = toJuridical(person);
      } else {
        physicalPersonModel = toPhysical(person);
      }
    }

    CanceledModel canceledModel = null;
    if (rcaDocument.isIsCanceled()) {
      canceledModel = new CanceledModel(
        DateUtils.toLocalDateTime(rcaDocument.getCanceledDate()),
        rcaDocument.getCanceledSum(),
        rcaDocument.getCanceledCoefficient()
      );
    }

    return new RcaInsuranceModel(
      rcaDocument.getId(),
      rcaDocument.getContractNumber(),
      toCompany(rcaDocument.getBrokerAgent()),
      toCompany(rcaDocument.getCompany()),
      physicalPersonModel,
      juridicalPersonModel,
      toVehicle(rcaDocument.getVehicle()),
      DateUtils.toLocalDateTime(rcaDocument.getStartDate()),
      DateUtils.toLocalDateTime(rcaDocument.getExpiryDate()),
      rcaDocument.isUnlimitedPersons(),
      canceledModel
    );
  }

}
