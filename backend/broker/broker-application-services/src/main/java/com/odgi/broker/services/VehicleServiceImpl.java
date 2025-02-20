package com.odgi.broker.services;

import com.odgi.broker.dao.VehicleRepository;
import com.odgi.broker.dao.dto.VehicleDto;
import com.odgi.broker.services.model.InsuredVehicleModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class VehicleServiceImpl implements VehicleService {

  private final VehicleRepository vehicleRepository;

  public VehicleServiceImpl(VehicleRepository vehicleRepository) {
    this.vehicleRepository = vehicleRepository;
  }

  @Override
  public Optional<InsuredVehicleModel> getVehicleById(UUID id) {
    Optional<VehicleDto> vehicleDto = vehicleRepository.getVehicleById(id);
    return vehicleDto.map(VehicleServiceImpl::toVehicle);
  }

  @Override
  public InsuredVehicleModel createVehicle(InsuredVehicleModel insuredVehicleModel) {
    UUID id = UUID.randomUUID();
    vehicleRepository.createVehicle(id, VehicleServiceImpl.toVehicleDto(insuredVehicleModel));
    Optional<VehicleDto> vehicleDto = vehicleRepository.getVehicleById(id);
    return vehicleDto.map(VehicleServiceImpl::toVehicle).orElse(null);
  }

  @Override
  public InsuredVehicleModel updateVehicle(InsuredVehicleModel insuredVehicleModel) {
    VehicleDto vehicleDto = vehicleRepository.updateVehicle(VehicleServiceImpl.toVehicleDto(insuredVehicleModel));
    return VehicleServiceImpl.toVehicle(vehicleDto);
  }

  @Override
  public void deleteVehicle(UUID id) {
    vehicleRepository.deleteVehicle(id);
  }

  @Override
  public List<InsuredVehicleModel> getAllVehicles() {
    return vehicleRepository.getAllVehicles().stream().map(VehicleServiceImpl::toVehicle).toList();
  }


  private static InsuredVehicleModel toVehicle(VehicleDto vehicleDto) {
    return new InsuredVehicleModel(vehicleDto.id(), vehicleDto.registrationCertificateNr(), vehicleDto.plateNr(), vehicleDto.brand(),
      vehicleDto.model(), vehicleDto.manufactureYear(), vehicleDto.vinCode());
  }

  private static VehicleDto toVehicleDto(InsuredVehicleModel insuredVehicleModel) {
    return new VehicleDto(insuredVehicleModel.id(), insuredVehicleModel.registrationCertificateNr(), insuredVehicleModel.plateNr(), insuredVehicleModel.brand(), insuredVehicleModel.model(),
      insuredVehicleModel.manufactureYear(), insuredVehicleModel.vinCode());
  }

}
