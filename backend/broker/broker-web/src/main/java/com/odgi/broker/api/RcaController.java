package com.odgi.broker.api;

import com.odgi.broker.api.model.RCAInsuranceWebModel;
import com.odgi.broker.services.RcaInsuranceService;
import com.odgi.broker.services.model.RcaInsuranceDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rca-insurance")
public class RcaController {

  private final RcaInsuranceService rcaInsuranceService;

  public RcaController(RcaInsuranceService rcaInsuranceService) {
    this.rcaInsuranceService = rcaInsuranceService;
  }

  @PostMapping
  public RCAInsuranceWebModel createRCAInsurance(@RequestBody RCAInsuranceWebModel rcaInsuranceWebModel) {
    RcaInsuranceDto rcaInsuranceDto =  rcaInsuranceService.createRCAInsurance(rcaInsuranceWebModel.toRcaInsuranceDto());
    return RCAInsuranceWebModel.from(rcaInsuranceDto);
  }
}
