package com.odgi.broker.api;

import com.odgi.broker.api.model.VehicleWebModel;
import com.odgi.broker.services.NotExecutedOperationException;
import com.odgi.broker.services.model.InsuredVehicleModel;
import com.odgi.broker.services.VehicleService;
import jakarta.validation.Valid;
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
  public ResponseEntity<VehicleWebModel> getVehicleById(@PathVariable UUID id) {
    Optional<InsuredVehicleModel> vehicleModelOpt = vehicleService.getVehicleById(id);
    if (vehicleModelOpt.isPresent()) {
      // Map domain model to web model
      VehicleWebModel webModel = VehicleWebModel.toWebModel(vehicleModelOpt.get());
      return ResponseEntity.ok(webModel);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @PostMapping
  public ResponseEntity<Object> createVehicle(@Validated @RequestBody VehicleWebModel vehicleWebModel) {
    try {
      // Map web model to domain model
      InsuredVehicleModel domainModel = VehicleWebModel.toModel(vehicleWebModel);
      InsuredVehicleModel createdDomainModel = null;
      createdDomainModel = vehicleService.createVehicle(domainModel);

      // Map back to web model for response
      VehicleWebModel createdWebModel = VehicleWebModel.toWebModel(createdDomainModel);
      return new ResponseEntity<>(createdWebModel, HttpStatus.CREATED);
    } catch (NotExecutedOperationException e) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.get());
    }
  }

  @PutMapping
  public ResponseEntity<Object> updateVehicle(@Validated @Valid @RequestBody VehicleWebModel vehicleWebModel) {
    try {
      // Map web model to domain model
      InsuredVehicleModel domainModel = VehicleWebModel.toModel(vehicleWebModel);
      InsuredVehicleModel updatedDomainModel = null;
      updatedDomainModel = vehicleService.updateVehicle(domainModel);
      if (updatedDomainModel != null) {
        // Convert updated domain model back to web model
        VehicleWebModel updatedWebModel = VehicleWebModel.toWebModel(updatedDomainModel);
        return ResponseEntity.ok(updatedWebModel);
      } else {
        return ResponseEntity.notFound().build();
      }
    } catch (NotExecutedOperationException e) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.get());
    }

  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Object> deleteVehicle(@PathVariable UUID id) {
    try {
      vehicleService.deleteVehicle(id);
    } catch (NotExecutedOperationException e) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.get());
    }
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @GetMapping
  public ResponseEntity<List<VehicleWebModel>> getAllVehicles() {
    List<InsuredVehicleModel> domainModels = vehicleService.getAllVehicles();
    // Map each to web model
    List<VehicleWebModel> webModels = domainModels.stream()
      .map(VehicleWebModel::toWebModel)
      .toList();
    return ResponseEntity.ok(webModels);
  }}
