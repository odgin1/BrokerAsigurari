package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.VehicleDto;
import java.util.List;
import java.util.UUID;

public interface VehicleRepository {

  VehicleDto getVehicleById(UUID id);

  VehicleDto createVehicle(VehicleDto vehicle);

  VehicleDto updateVehicle(UUID id, VehicleDto vehicle);

  void deleteVehicle(UUID id);

  List<VehicleDto> getAllVehicles(); // Method to retrieve all vehicles
}
