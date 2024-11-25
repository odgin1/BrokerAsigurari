package com.odgi.broker.api;

import com.odgi.broker.api.model.CalculateRCAEPremiumWebModel;
import com.odgi.broker.api.model.CalculateRCAEPremiumWebModelResponse;
import com.odgi.broker.api.model.DocumentFileWebModel;
import com.odgi.broker.api.model.GCInsuranceWebModel;
import com.odgi.broker.api.model.RCAInsuranceWebModelResponse;
import com.odgi.broker.services.GreenCardInsuranceService;
import com.odgi.broker.services.model.CalculateRCAEPremiumResultModel;
import com.odgi.broker.services.model.DocumentFile;
import com.odgi.broker.services.model.GreenCardInsuranceModel;
import com.odgi.broker.services.model.GreenCardZoneId;
import com.odgi.broker.services.model.TermInsurancePeriod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/green-card-insurance")
public class GreenCardController {

  GreenCardInsuranceService gcInsuranceService;

  public GreenCardController(GreenCardInsuranceService gcInsuranceService) {
    this.gcInsuranceService = gcInsuranceService;
  }

  //TODO Add user permissions
  @PostMapping
  public RCAInsuranceWebModelResponse createRCAInsurance(@RequestBody GCInsuranceWebModel gcInsuranceWebModel) {
    GreenCardInsuranceModel greenCardInsuranceModel =  gcInsuranceService.createGreenCardInsurance(gcInsuranceWebModel.toGreenCardInsuranceDto());
    return RCAInsuranceWebModelResponse.from(greenCardInsuranceModel);
    //TODO exception handling
  }

  //TODO Add user permissions
  @GetMapping("/{documentId}/file")
  public DocumentFileWebModel getDocumentFile(@PathVariable long documentId) {
    DocumentFile documentFile = gcInsuranceService.getDocumentFile(documentId);
    return DocumentFileWebModel.from(documentFile);
    //TODO exception handling
  }

  //TODO Add user permissions
  @GetMapping()
  public CalculateRCAEPremiumWebModelResponse calculateRCAIPremium(CalculateRCAEPremiumWebModel calculateRCAEPremiumWebModel) {
    CalculateRCAEPremiumResultModel calculateRCAEPremiumResultModel = gcInsuranceService.calculateRCAEPremium(
      calculateRCAEPremiumWebModel.vehicleRegistrationCertificateNumber(),
      calculateRCAEPremiumWebModel.idnx(),
      TermInsurancePeriod.fromValue(calculateRCAEPremiumWebModel.insurancePeriod()),
      GreenCardZoneId.fromValue(calculateRCAEPremiumWebModel.gcZoneId())
    );
    return CalculateRCAEPremiumWebModelResponse.from(calculateRCAEPremiumResultModel);
  }

}
