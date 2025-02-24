package com.odgi.broker.services;

import com.odgi.broker.services.model.InsuredVehicleModel;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VehicleService {

  Optional<InsuredVehicleModel> getVehicleById(UUID id);

  InsuredVehicleModel createVehicle(InsuredVehicleModel insuredVehicleModel) throws NotExecutedOperationException;

  InsuredVehicleModel updateVehicle(InsuredVehicleModel insuredVehicleModel) throws NotExecutedOperationException;

  void deleteVehicle(UUID id) throws NotExecutedOperationException;

  List<InsuredVehicleModel> getAllVehicles(); // Method to retrieve all vehicles
}
