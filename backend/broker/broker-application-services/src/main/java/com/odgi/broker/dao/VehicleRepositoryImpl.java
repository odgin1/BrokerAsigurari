package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.VehicleDto;
import com.odgi.broker.datasource.DataSourceFactory;

import javax.sql.DataSource;
import java.sql.*;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class VehicleRepositoryImpl implements VehicleRepository {

  private final DataSource dataSource;

  public VehicleRepositoryImpl() {
    this.dataSource = DataSourceFactory.getDataSource();
  }

  private Connection getConnection() throws SQLException {
    return dataSource.getConnection();
  }

  @Override
  public Optional<VehicleDto> getVehicleById(UUID id) {
    String sql = "SELECT id, registration_certificate_nr, registration_nr, brand, model, manufacture_year, plate_nr, vin_code FROM vehicle WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, id.toString());

      ResultSet rs = pstmt.executeQuery();
      if (rs.next()) {
        VehicleDto vehicleDto = new VehicleDto(UUID.fromString(rs.getString("id")), rs.getString("registration_certificate_nr"),
          rs.getString("registration_nr"), rs.getString("brand"), rs.getString("model"), Year.of(rs.getInt("manufacture_year")),
          rs.getString("plate_nr"), rs.getString("vin_code"));
        return Optional.of(vehicleDto);
      }
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return Optional.empty();
  }

  @Override
  public VehicleDto createVehicle(VehicleDto vehicle) {
    String sql = "INSERT INTO vehicle (id, registration_certificate_nr, registration_nr, brand, model, manufacture_year, plate_nr, vin_code) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, vehicle.id().toString());
      pstmt.setString(2, vehicle.registrationCertificateNr());
      pstmt.setString(3, vehicle.registrationNr());
      pstmt.setString(4, vehicle.brand());
      pstmt.setString(5, vehicle.model());
      pstmt.setInt(6, vehicle.manufactureYear() != null ? vehicle.manufactureYear().getValue() : null);
      pstmt.setString(7, vehicle.plateNr());
      pstmt.setString(8, vehicle.vinCode());

      pstmt.executeUpdate();
      return vehicle;
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return null;
  }

  @Override
  public VehicleDto updateVehicle(VehicleDto vehicle) {
    String sql = "UPDATE vehicle SET registration_certificate_nr = ?, registration_nr = ?, brand = ?, model = ?, manufacture_year = ?, plate_nr = ?, vin_code = ? WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, vehicle.registrationCertificateNr());
      pstmt.setString(2, vehicle.registrationNr());
      pstmt.setString(3, vehicle.brand());
      pstmt.setString(4, vehicle.model());
      pstmt.setInt(5, vehicle.manufactureYear() != null ? vehicle.manufactureYear().getValue() : null);
      pstmt.setString(6, vehicle.plateNr());
      pstmt.setString(7, vehicle.vinCode());
      pstmt.setString(8, vehicle.id().toString());

      pstmt.executeUpdate();
      return vehicle;
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return null;
  }

  @Override
  public void deleteVehicle(UUID id) {
    String sql = "DELETE FROM vehicle WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, id.toString());

      pstmt.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  @Override
  public List<VehicleDto> getAllVehicles() {
    List<VehicleDto> vehicles = new ArrayList<>();
    String sql = "SELECT id, registration_certificate_nr, registration_nr, brand, model, manufacture_year, plate_nr, vin_code FROM vehicle";
    try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

      while (rs.next()) {
        VehicleDto vehicle = new VehicleDto(UUID.fromString(rs.getString("id")), rs.getString("registration_certificate_nr"),
          rs.getString("registration_nr"), rs.getString("brand"), rs.getString("model"), Year.of(rs.getInt("manufacture_year")),
          rs.getString("plate_nr"), rs.getString("vin_code"));
        vehicles.add(vehicle);
      }
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return vehicles;
  }
}
