package com.odgi.broker.api;

import com.odgi.broker.api.model.CalculateRCAIPremiumWebModel;
import com.odgi.broker.api.model.CalculateRCAIPremiumWebModelResponse;
import com.odgi.broker.api.model.DocumentFileWebModel;
import com.odgi.broker.api.model.RCAInsuranceWebModel;
import com.odgi.broker.api.model.RCAInsuranceWebModelResponse;
import com.odgi.broker.services.RcaInsuranceService;
import com.odgi.broker.services.model.CalculateRCAIPremiumResultModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.RcaInsuranceModel;
import com.odgi.broker.wsdl.RcaDataException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rca-insurance")
public class RcaController {

  private static final Logger LOGGER = LoggerFactory.getLogger(RcaController.class);

  private final RcaInsuranceService rcaInsuranceService;

  public RcaController(RcaInsuranceService rcaInsuranceService) {
    this.rcaInsuranceService = rcaInsuranceService;
  }

  //TODO Add user permissions
  @PostMapping
  public ResponseEntity<Object> createRCAInsurance(@RequestBody RCAInsuranceWebModel rcaInsuranceWebModel) {
    try {
      RcaInsuranceModel rcaInsuranceModel =  rcaInsuranceService.createRCAInsurance(rcaInsuranceWebModel.toRcaInsuranceDto());
      return new ResponseEntity<>(RCAInsuranceWebModelResponse.from(rcaInsuranceModel), HttpStatus.CREATED);
    } catch (RcaDataException e) {
      LOGGER.error(e.getMessage(), e);
      return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
    }
    //TODO exception handling
  }

  //TODO Add user permissions
  @GetMapping("/{documentId}/file")
  public DocumentFileWebModel getDocumentFile(@PathVariable long documentId) {
    DocumentFile documentFile = rcaInsuranceService.getDocumentFile(documentId);
    return DocumentFileWebModel.from(documentFile);
    //TODO exception handling
  }

  //TODO Add user permissions
  @GetMapping()
  public CalculateRCAIPremiumWebModelResponse calculateRCAIPremium(CalculateRCAIPremiumWebModel calculateRCAIPremiumWebModel) {
    CalculateRCAIPremiumResultModel calculateRCAIPremiumResultModel = rcaInsuranceService.calculateRCAIPremium(
      calculateRCAIPremiumWebModel.vehicleRegistrationCertificateNumber(), calculateRCAIPremiumWebModel.idnx());
    return CalculateRCAIPremiumWebModelResponse.from(calculateRCAIPremiumResultModel);
  }
}
