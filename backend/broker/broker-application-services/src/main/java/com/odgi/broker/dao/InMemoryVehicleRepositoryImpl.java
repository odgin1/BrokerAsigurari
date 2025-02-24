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
  public int createVehicle(UUID uuid, VehicleDto vehicle) {
    vehicles.add(vehicle);
    return 1;
  }

  @Override
  public int updateVehicle(VehicleDto vehicle) {
    return 0;
  }

  @Override
  public int deleteVehicle(UUID id) {
    boolean removed = vehicles.removeIf(vehicle -> vehicle.id().equals(id));
    if (removed) {
      return 1;
    }
    return 0;
  }

  @Override
  public List<VehicleDto> getAllVehicles() {
    return vehicles;
  }
}
