package com.odgi.broker.api;

import com.odgi.broker.services.model.VehicleModel;
import com.odgi.broker.services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

  private final VehicleService vehicleService;

  @Autowired
  public VehicleController(VehicleService vehicleService) {
    this.vehicleService = vehicleService;
  }

  @GetMapping("/{id}")
  public ResponseEntity<VehicleModel> getVehicleById(@PathVariable UUID id) {
    Optional<VehicleModel> vehicleModel = vehicleService.getVehicleById(id);
    return ResponseEntity.of(vehicleModel);
  }

  @PostMapping
  public ResponseEntity<VehicleModel> createVehicle(@Validated @RequestBody VehicleModel vehicleModel) {
    VehicleModel createdVehicleModel = vehicleService.createVehicle(vehicleModel);
    return new ResponseEntity<>(createdVehicleModel, HttpStatus.CREATED);
  }

  @PutMapping
  public ResponseEntity<VehicleModel> updateVehicle(@Validated @RequestBody VehicleModel vehicleModel) {
    VehicleModel updatedVehicleModel = vehicleService.updateVehicle(vehicleModel);
    if (updatedVehicleModel != null) {
      return new ResponseEntity<>(updatedVehicleModel, HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteVehicle(@PathVariable UUID id) {
    vehicleService.deleteVehicle(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @GetMapping
  public ResponseEntity<List<VehicleModel>> getAllVehicles() {
    List<VehicleModel> vehicleModels = vehicleService.getAllVehicles();
    return new ResponseEntity<>(vehicleModels, HttpStatus.OK);
  }
}
