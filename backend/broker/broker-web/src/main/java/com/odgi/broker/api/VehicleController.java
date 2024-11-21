package com.odgi.broker.api;

import com.odgi.broker.services.model.InsuredVehicleModel;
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
  public ResponseEntity<InsuredVehicleModel> getVehicleById(@PathVariable UUID id) {
    Optional<InsuredVehicleModel> vehicleModel = vehicleService.getVehicleById(id);
    return ResponseEntity.of(vehicleModel);
  }

  @PostMapping
  public ResponseEntity<InsuredVehicleModel> createVehicle(@Validated @RequestBody InsuredVehicleModel insuredVehicleModel) {
    InsuredVehicleModel createdInsuredVehicleModel = vehicleService.createVehicle(insuredVehicleModel);
    return new ResponseEntity<>(createdInsuredVehicleModel, HttpStatus.CREATED);
  }

  @PutMapping
  public ResponseEntity<InsuredVehicleModel> updateVehicle(@Validated @RequestBody InsuredVehicleModel insuredVehicleModel) {
    InsuredVehicleModel updatedInsuredVehicleModel = vehicleService.updateVehicle(insuredVehicleModel);
    if (updatedInsuredVehicleModel != null) {
      return new ResponseEntity<>(updatedInsuredVehicleModel, HttpStatus.OK);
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
  public ResponseEntity<List<InsuredVehicleModel>> getAllVehicles() {
    List<InsuredVehicleModel> insuredVehicleModels = vehicleService.getAllVehicles();
    return new ResponseEntity<>(insuredVehicleModels, HttpStatus.OK);
  }
}
