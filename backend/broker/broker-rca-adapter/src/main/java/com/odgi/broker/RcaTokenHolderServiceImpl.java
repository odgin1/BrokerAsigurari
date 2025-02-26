package com.odgi.broker;

import com.odgi.broker.services.RcaTokenHolderService;
import com.odgi.broker.wsdl.RcaTokenHandler;

public class RcaTokenHolderServiceImpl implements RcaTokenHolderService {


  private final RcaTokenHandler rcaTokenHandler;

  public RcaTokenHolderServiceImpl(RcaTokenHandler rcaTokenHandler) {
    this.rcaTokenHandler = rcaTokenHandler;
  }

  @Override
  public void startRenewal() {
    rcaTokenHandler.startRenewal();
  }

  @Override
  public void stopRenewal() {
    rcaTokenHandler.stopRenewal();
  }
}
