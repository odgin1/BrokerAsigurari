package com.odgi.broker.services.model;

import com.odgi.broker.IDValidator;

public interface IDNXIdentifiable {

  IDNX idnx();

  default boolean isPhysical(){
    return IDValidator.validateIDNP(idnx().value());
  }

  default boolean isJuridical(){
    return IDValidator.validateIDNO(idnx().value());
  }

  default boolean isVehicle(){
    return IDValidator.validateIDNV(idnx().value());
  }

}
