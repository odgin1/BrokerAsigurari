package com.odgi.broker.services;

import com.odgi.broker.dao.VehicleRepository;
import com.odgi.broker.dao.dto.VehicleDto;
import com.odgi.broker.services.model.VehicleModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class VehicleServiceImpl implements VehicleService {

  private final VehicleRepository vehicleRepository;

  public VehicleServiceImpl(VehicleRepository vehicleRepository) {
    this.vehicleRepository = vehicleRepository;
  }

  @Override
  public Optional<VehicleModel> getVehicleById(UUID id) {
    Optional<VehicleDto> vehicleDto = vehicleRepository.getVehicleById(id);
    return vehicleDto.map(VehicleServiceImpl::toVehicle);
  }

  @Override
  public VehicleModel createVehicle(VehicleModel vehicleModel) {
    VehicleDto vehicleDto = vehicleRepository.createVehicle(VehicleServiceImpl.toVehicleDto(vehicleModel));
    return VehicleServiceImpl.toVehicle(vehicleDto);
  }

  @Override
  public VehicleModel updateVehicle(VehicleModel vehicleModel) {
    VehicleDto vehicleDto = vehicleRepository.updateVehicle(VehicleServiceImpl.toVehicleDto(vehicleModel));
    return VehicleServiceImpl.toVehicle(vehicleDto);
  }

  @Override
  public void deleteVehicle(UUID id) {
    vehicleRepository.deleteVehicle(id);
  }

  @Override
  public List<VehicleModel> getAllVehicles() {
    return vehicleRepository.getAllVehicles().stream().map(VehicleServiceImpl::toVehicle).toList();
  }


  private static VehicleModel toVehicle(VehicleDto vehicleDto) {
    return new VehicleModel(vehicleDto.id(), vehicleDto.registrationCertificateNr(), vehicleDto.plateNr(), vehicleDto.brand(),
      vehicleDto.model(), vehicleDto.manufactureYear(), vehicleDto.vinCode());
  }

  private static VehicleDto toVehicleDto(VehicleModel vehicleModel) {
    return new VehicleDto(vehicleModel.id(), vehicleModel.registrationCertificateNr(), vehicleModel.plateNr(), vehicleModel.brand(), vehicleModel.model(),
      vehicleModel.manufactureYear(), vehicleModel.vinCode());
  }

}
