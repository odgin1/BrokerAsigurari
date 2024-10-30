package com.odgi.broker.services;

import com.odgi.broker.services.model.VehicleModel;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VehicleService {

  Optional<VehicleModel> getVehicleById(UUID id);

  VehicleModel createVehicle(VehicleModel vehicleModel);

  VehicleModel updateVehicle(VehicleModel vehicleModel);

  void deleteVehicle(UUID id);

  List<VehicleModel> getAllVehicles(); // Method to retrieve all vehicles
}
