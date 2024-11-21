package com.odgi.broker.api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/green-card-insurance")
public class GreenCardController {

  @PostMapping
  public Object createRCAInsurance() {
    return null;
  }

// TODO: GetFile()

// TODO: CalculateRCAE()

}
