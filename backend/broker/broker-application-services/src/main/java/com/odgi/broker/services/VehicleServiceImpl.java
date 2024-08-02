package com.odgi.broker.services;

import com.odgi.broker.dao.VehicleRepository;
import com.odgi.broker.dao.dto.VehicleDto;
import com.odgi.broker.services.model.Vehicle;

import java.util.List;
import java.util.UUID;

public class VehicleServiceImpl implements VehicleService {

  private final VehicleRepository vehicleRepository;

  public VehicleServiceImpl(VehicleRepository vehicleRepository) {
    this.vehicleRepository = vehicleRepository;
  }

  @Override
  public Vehicle getVehicleById(UUID id) {
    VehicleDto vehicleDto = vehicleRepository.getVehicleById(id);
    return VehicleServiceImpl.toVehicle(vehicleDto);
  }

  @Override
  public Vehicle createVehicle(Vehicle vehicle) {
    VehicleDto vehicleDto = vehicleRepository.createVehicle(VehicleServiceImpl.toVehicleDto(vehicle));
    return VehicleServiceImpl.toVehicle(vehicleDto);
  }

  @Override
  public Vehicle updateVehicle(UUID id, Vehicle vehicle) {
    VehicleDto vehicleDto = vehicleRepository.updateVehicle(id, VehicleServiceImpl.toVehicleDto(vehicle));
    return VehicleServiceImpl.toVehicle(vehicleDto);
  }

  @Override
  public void deleteVehicle(UUID id) {
    vehicleRepository.deleteVehicle(id);
  }

  @Override
  public List<Vehicle> getAllVehicles() {
    return vehicleRepository.getAllVehicles().stream().map(VehicleServiceImpl::toVehicle).toList();
  }


  private static Vehicle toVehicle(VehicleDto vehicleDto) {
    return new Vehicle(vehicleDto.id(), vehicleDto.registrationCertificateNr(), vehicleDto.registrationNr(), vehicleDto.brand(),
      vehicleDto.model(), vehicleDto.manufactureYear(), vehicleDto.plateNr(), vehicleDto.vinCode());
  }

  private static VehicleDto toVehicleDto(Vehicle vehicle) {
    return new VehicleDto(vehicle.id(), vehicle.registrationCertificateNr(), vehicle.registrationNr(), vehicle.brand(), vehicle.model(),
      vehicle.manufactureYear(), vehicle.plateNr(), vehicle.vinCode());
  }

}
