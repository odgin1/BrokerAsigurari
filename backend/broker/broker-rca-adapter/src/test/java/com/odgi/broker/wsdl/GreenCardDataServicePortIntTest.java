package com.odgi.broker.wsdl;

import jakarta.xml.bind.JAXBException;
import md.rcaapi.generated.AddressModel;
import md.rcaapi.generated.CompanyModel;
import md.rcaapi.generated.EmployeeInput;
import md.rcaapi.generated.GreenCardDocument;
import md.rcaapi.generated.GreenCardDocumentModel;
import md.rcaapi.generated.GreenCardZoneEnum;
import md.rcaapi.generated.PaymentModeEnum;
import md.rcaapi.generated.PhysicalPersonModel;
import md.rcaapi.generated.PossessionBaseEnum;
import md.rcaapi.generated.TermInsuranceEnum;
import md.rcaapi.generated.VehicleModel;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.Month;

@Disabled
public class GreenCardDataServicePortIntTest {

  public static RcaTokenHandler rcaTokenHandler = new RcaTokenHandler(0, null, null);
  GreenCardDataServicePort greenCardDataService;

  public GreenCardDataServicePortIntTest() {
    greenCardDataService = new GreenCardDataServicePort(null, null);
  }

  @BeforeAll
  public static void setUpBeforeAll() {
    rcaTokenHandler.startRenewal();
    rcaTokenHandler.startTokenManagement();
  }

  @AfterAll
  public static void tearDownAfterAll() {
    rcaTokenHandler.stopRenewal();
    rcaTokenHandler.stop();
  }

  @Test
  public void saveGreenCardDocumentTest() throws JAXBException {
    try {
      EmployeeInput employeeInput = new EmployeeInput();
      employeeInput.setIDNP("0971710032310");

      CompanyModel insuranceCompany = new CompanyModel();
      insuranceCompany.setIDNO("1006600032750");

      CompanyModel broker = new CompanyModel();
      broker.setIDNO("1013600029529");

      PhysicalPersonModel physicalPerson = new PhysicalPersonModel();
      physicalPerson.setIdentificationCode("2002003108639");
      physicalPerson.setFirstName("IULIAN");
      physicalPerson.setLastName("VARSILOVSCHI");
      physicalPerson.setBirthDate(DateUtils.toXMLGregorianCalendar(LocalDate.of(1986, Month.AUGUST, 12)));
      AddressModel address = new AddressModel();
      address.setRegionName("Mun. Chisinau");
      address.setLocality("Chisinau");
      physicalPerson.setAddress(address);
      physicalPerson.setIsFromTransnistria(false);
      physicalPerson.setPersonIsExternal(false);

      VehicleModel vehicle = new VehicleModel();
      vehicle.setMarkName("Opel");
      vehicle.setModel("Astra");
      vehicle.setProductionYear(2010);
      vehicle.setRegistrationNumber("JYL937");
      vehicle.setRegistrationCertificateNumber("167105645");
      vehicle.setCilinderVolume(1248);
      vehicle.setTotalWeight(1393);
      vehicle.setEnginePower(89);
      vehicle.setSeats(5);
      vehicle.setVinCode("W0L0AHL35B5012722");
      vehicle.setIDNV("3016071008967");
      vehicle.setEngineNr("Z13DTH3730689");
      vehicle.setOwnerPersonalCode("2002003108639");

      GreenCardDocumentModel greenCardDocumentModel = new GreenCardDocumentModel();
      greenCardDocumentModel.setEmployee(employeeInput);
      greenCardDocumentModel.setCompany(insuranceCompany);
      greenCardDocumentModel.setBroker(broker);
      greenCardDocumentModel.setInsuredPhysicalPerson(physicalPerson);
      greenCardDocumentModel.setInsuredVehicle(vehicle);
      greenCardDocumentModel.setStartDate(DateUtils.nowToXMLGregorianCalendar());
      greenCardDocumentModel.setPaymentDate(DateUtils.nowToXMLGregorianCalendar());
      greenCardDocumentModel.setTermInsurance(TermInsuranceEnum.D_15);
      greenCardDocumentModel.setPaymentMode(PaymentModeEnum.CASH);
      greenCardDocumentModel.setFiscalDocumentNumber("0014");
      greenCardDocumentModel.setPossessionBase(PossessionBaseEnum.PROPERTY);
      greenCardDocumentModel.setGreenCardZone(GreenCardZoneEnum.Z_3);

//      GreenCardDocument greenCardDocument = greenCardDataService.createGreenCardInsurance(null);
//      Assertions.assertNotNull(greenCardDocument);
//      Assertions.assertTrue(greenCardDocument.getId() > 0);

//      JAXBContext context = JAXBContext.newInstance(SaveGreenCardDocumentResponse.class, ApiResponseOfGreenCardDocument.class, GreenCardDocument.class);
//      Marshaller marshaller = context.createMarshaller();
//      marshaller.marshal(greenCardDocument, System.out);
    } finally {
      tearDownAfterAll();
    }
  }
}
