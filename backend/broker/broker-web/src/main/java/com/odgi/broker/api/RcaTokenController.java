package com.odgi.broker.api;

import com.odgi.broker.services.RcaTokenHolderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/tokens/renewal")
@PreAuthorize("hasRole('ADMIN')")
//todo add user authorization
public class RcaTokenController {

  RcaTokenHolderService rcaTokenHolderService;

  public RcaTokenController(RcaTokenHolderService rcaTokenHolderService) {
    this.rcaTokenHolderService = rcaTokenHolderService;
  }

  @PostMapping("/start")
  public ResponseEntity<Object> startRenewal() {
    rcaTokenHolderService.startRenewal();
    return ResponseEntity.ok().build();
  }

  @PostMapping("/stop")
  public ResponseEntity<Object> stopRenewal() {
    rcaTokenHolderService.stopRenewal();
    return ResponseEntity.ok().build();
  }

}
