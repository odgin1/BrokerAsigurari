package com.odgi.broker.api;

import com.odgi.broker.services.model.Vehicle;
import com.odgi.broker.services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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
  public ResponseEntity<Vehicle> getVehicleById(@PathVariable UUID id) {
    Vehicle vehicle = vehicleService.getVehicleById(id);
    if (vehicle != null) {
      return new ResponseEntity<>(vehicle, HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @PostMapping
  public ResponseEntity<Vehicle> createVehicle(@Validated @RequestBody Vehicle vehicle) {
    Vehicle createdVehicle = vehicleService.createVehicle(vehicle);
    return new ResponseEntity<>(createdVehicle, HttpStatus.CREATED);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Vehicle> updateVehicle(@PathVariable UUID id, @Validated @RequestBody Vehicle vehicle) {
    Vehicle updatedVehicle = vehicleService.updateVehicle(id, vehicle);
    if (updatedVehicle != null) {
      return new ResponseEntity<>(updatedVehicle, HttpStatus.OK);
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
  public ResponseEntity<List<Vehicle>> getAllVehicles() {
    List<Vehicle> vehicles = vehicleService.getAllVehicles();
    return new ResponseEntity<>(vehicles, HttpStatus.OK);
  }
}
