package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.VehicleDto;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VehicleRepository {

  Optional<VehicleDto> getVehicleById(UUID id);

  VehicleDto createVehicle(VehicleDto vehicle);

  VehicleDto updateVehicle(VehicleDto vehicle);

  void deleteVehicle(UUID id);

  List<VehicleDto> getAllVehicles(); // Method to retrieve all vehicles
}
