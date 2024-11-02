package com.odgi.broker.wsdl;

import com.odgi.broker.services.RcaDataService;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.RcaInsuranceModel;
import md.rcaapi.generated.ApiResponseOfRcaDocument;
import md.rcaapi.generated.ArrayOfLong;
import md.rcaapi.generated.ArrayOfString;
import md.rcaapi.generated.CompanyModel;
import md.rcaapi.generated.ContractType;
import md.rcaapi.generated.DocumentType;
import md.rcaapi.generated.EmployeeInput;
import md.rcaapi.generated.GetFileRequest;
import md.rcaapi.generated.GetFileResponseModel;
import md.rcaapi.generated.JuridicalPersonModel;
import md.rcaapi.generated.OperatingModeEnum;
import md.rcaapi.generated.PaymentModeEnum;
import md.rcaapi.generated.PhysicalPersonModel;
import md.rcaapi.generated.PossessionBaseEnum;
import md.rcaapi.generated.RcaDocument;
import md.rcaapi.generated.RcaDocumentByKeyResult;
import md.rcaapi.generated.RcaDocumentKeysListResult;
import md.rcaapi.generated.RcaDocumentModel;
import md.rcaapi.generated.RcaExportServiceSoap;
import md.rcaapi.generated.TermInsuranceEnum;
import md.rcaapi.generated.VehicleModel;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.logging.Logger;

public class RcaDataServicePort implements RcaDataService {

  //TODO: Add proper logging
  Logger log = Logger.getLogger(this.getClass().getName());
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
      log.severe(
        String.format("getRcaDocumentKeysList failed with ErrorMessage: %s, startDate: %s, endDate: %s", e.getMessage(), startDate,
          endDate));
      throw new RcaDataException("Could not get RcaDocumentKeysList", e);
    }
    String errorMessage = response.getErrorMessage();
    if (errorMessage != null) {
      log.severe(
        String.format("getRcaDocumentKeysList failed with ErrorMessage: %s, startDate: %s, endDate: %s", errorMessage, startDate,
          endDate));
      throw RcaDataException.of("Could not get RcaDocumentKeysList", errorMessage);
    }
    ArrayOfLong list = response.getList();
    return list.getLong();
  }

  @Override
  public RcaInsuranceModel getRcaDocumentById(long id) {
    RcaDocumentByKeyResult response;
    try {
      response = rcaServicePort.getRcaDocumentByKey(rcaTokenHolder.getToken(), id);
    } catch (Exception e) {
      log.severe(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, id: %s", e.getMessage(), id));
      throw new RcaDataException("Could not get getRcaDocumentByKey", e);
    }
    String errorMessage = response.getErrorMessage();
    if (errorMessage != null) {
      log.severe(String.format("getRcaDocumentByKey failed with ErrorMessage: %s, id: %s", errorMessage, id));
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
      log.severe(String.format("getFile failed with ErrorMessage: %s, id: %s", e.getMessage(), id));
      throw new RcaDataException("Could not invoke getFile", e);
    }
    if (!fileResponseModel.isIsSuccess()) {
      String errorMessage = fileResponseModel.getErrorMessage();
      log.severe(String.format("getFile failed with ErrorMessage: %s, id: %s", errorMessage, id));
      throw RcaDataException.of("Could not get file", errorMessage);
    }
    return new DocumentFile(fileResponseModel.getFileContent(), fileResponseModel.getURL());
  }

  @Override
  public RcaInsuranceModel createRCAInsurance(RcaInsuranceModel rcaInsuranceModel) {
    EmployeeInput employeeInput = new EmployeeInput();
    employeeInput.setIDNP(rcaInsuranceModel.employeeModel().idnp().value());

    CompanyModel brokerModel = new CompanyModel();
    brokerModel.setIDNO(rcaInsuranceModel.brokerModel().idno().value());

    CompanyModel companyModel = new CompanyModel();
    companyModel.setIDNO(rcaInsuranceModel.companyModel().idno().value());

    PhysicalPersonModel physicalPersonModel = null;
    JuridicalPersonModel juridicalPersonModel = null;
    if (rcaInsuranceModel.physicalPersonModel() != null) {
      physicalPersonModel = new PhysicalPersonModel();
      physicalPersonModel.setIdentificationCode(rcaInsuranceModel.physicalPersonModel().civilNumber());
      physicalPersonModel.setFirstName(rcaInsuranceModel.physicalPersonModel().firstName());
      physicalPersonModel.setLastName(rcaInsuranceModel.physicalPersonModel().lastName());
      physicalPersonModel.setBirthDate(DateUtils.toXMLGregorianCalendar(rcaInsuranceModel.physicalPersonModel().birthDate()));
    } else if (rcaInsuranceModel.juridicalPersonModel() != null) {
      juridicalPersonModel = new JuridicalPersonModel(); //TODO add juridical data
    }

    VehicleModel vehicleModel = new VehicleModel();
    vehicleModel.setRegistrationNumber(rcaInsuranceModel.vehicleModel().registrationNr());
    vehicleModel.setRegistrationCertificateNumber(rcaInsuranceModel.vehicleModel().registrationCertificateNr());

    XMLGregorianCalendar startDate = DateUtils.toXMLGregorianCalendar(rcaInsuranceModel.startDate());
    XMLGregorianCalendar paymentDate = DateUtils.toXMLGregorianCalendar(rcaInsuranceModel.paymentDate());

    RcaDocumentModel rcaDocumentModel = new RcaDocumentModel();
    rcaDocumentModel.setEmployee(employeeInput);
    rcaDocumentModel.setBroker(brokerModel);
    rcaDocumentModel.setCompany(companyModel);
    rcaDocumentModel.setInsuredPhysicalPerson(physicalPersonModel);
    rcaDocumentModel.setInsuredJuridicalPerson(juridicalPersonModel);

    //TODO add optional InsuredTrailer
    rcaDocumentModel.setInsuredVehicle(vehicleModel);
    rcaDocumentModel.setStartDate(startDate);
    rcaDocumentModel.setPaymentDate(paymentDate);
    rcaDocumentModel.setTermInsurance(TermInsuranceEnum.M_12);
    rcaDocumentModel.setPaymentMode(PaymentModeEnum.TRANSFER); //TODO cash?
    rcaDocumentModel.setPossessionBase(PossessionBaseEnum.PROPERTY);
    rcaDocumentModel.setOperatingMode(OperatingModeEnum.USUAL);

    RcaDocument rcaDocument = saveRcaDocument(rcaDocumentModel);
    return new RcaInsuranceModel(rcaDocument.getId(), rcaDocument.getContractNumber());
  }

  private RcaDocument saveRcaDocument(RcaDocumentModel rcaDocumentModel) {
    ApiResponseOfRcaDocument response;
    try {
      response = rcaServicePort.saveRcaDocument(rcaTokenHolder.getToken(), rcaDocumentModel);
    } catch (Exception e) {
      log.severe(String.format("saveRcaDocument failed with ErrorMessage: %s", e));
      throw new RcaDataException("Failed to query saveRcaDocument", e);
    }
    if (!response.isSuccess()) {
      ArrayOfString errorMessage = response.getErrors();
      if (errorMessage != null) {
        log.severe(String.format("saveRcaDocument failed with ErrorMessage: %s", errorMessage.getString()));
        throw RcaDataException.of("Failed to query saveRcaDocument", errorMessage.getString());
      } else {
        throw new RcaDataException("Failed to query saveGreenCardDocument");
      }
    }
    return response.getResponse();
  }

  private static RcaInsuranceModel from(RcaDocument rcaDocument) {
    return new RcaInsuranceModel(
      rcaDocument.getId(),
      rcaDocument.getContractNumber());
    //TODO add the rest info
  }
}
