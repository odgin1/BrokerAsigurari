package com.odgi.broker.services;

import com.odgi.broker.services.model.Vehicle;
import java.util.List;
import java.util.UUID;

public interface VehicleService {

  Vehicle getVehicleById(UUID id);

  Vehicle createVehicle(Vehicle vehicle);

  Vehicle updateVehicle(UUID id, Vehicle vehicle);

  void deleteVehicle(UUID id);

  List<Vehicle> getAllVehicles(); // Method to retrieve all vehicles
}
