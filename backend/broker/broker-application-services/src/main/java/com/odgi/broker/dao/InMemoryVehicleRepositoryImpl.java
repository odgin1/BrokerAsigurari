package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.VehicleDto;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class InMemoryVehicleRepositoryImpl implements VehicleRepository {

  private final List<VehicleDto> vehicles;

  public InMemoryVehicleRepositoryImpl() {
    this.vehicles = new ArrayList<>();
  }

  @Override
  public Optional<VehicleDto> getVehicleById(UUID id) {
    return vehicles.stream().filter(v -> v.id().equals(id)).findFirst();
  }

  @Override
  public VehicleDto createVehicle(VehicleDto vehicle) {
    vehicles.add(vehicle);
    return vehicle;
  }

  @Override
  public VehicleDto updateVehicle(VehicleDto vehicle) {
    return null;
  }

  @Override
  public void deleteVehicle(UUID id) {
    vehicles.removeIf(vehicle -> vehicle.id().equals(id));
  }

  @Override
  public List<VehicleDto> getAllVehicles() {
    return vehicles;
  }
}
