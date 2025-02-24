package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.VehicleDto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import javax.sql.DataSource;

public class VehicleRepositoryImpl implements VehicleRepository {

  private final DataSource dataSource;

  public VehicleRepositoryImpl(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  @Override
  public Optional<VehicleDto> getVehicleById(UUID id) {
    String sql = "SELECT id, registration_certificate_nr, plate_nr, brand, model, manufacture_year, vin_code FROM vehicle WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, id.toString());

      ResultSet rs = pstmt.executeQuery();
      if (rs.next()) {
        VehicleDto vehicleDto = new VehicleDto(UUID.fromString(rs.getString("id")), rs.getString("registration_certificate_nr"),
          rs.getString("plate_nr"), rs.getString("brand"), rs.getString("model"), Year.parse(rs.getString("manufacture_year")),
          rs.getString("vin_code"));
        return Optional.of(vehicleDto);
      }
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return Optional.empty();
  }

  @Override
  public int createVehicle(UUID id, VehicleDto vehicle) {
    String sql = "INSERT INTO vehicle (id, registration_certificate_nr, plate_nr, brand, model, manufacture_year, vin_code) VALUES (?, ?, ?, ?, ?, ?, ?)";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, id.toString());
      pstmt.setString(2, vehicle.registrationCertificateNr());
      pstmt.setString(3, vehicle.plateNr());
      pstmt.setString(4, vehicle.brand());
      pstmt.setString(5, vehicle.model());
      pstmt.setString(6, vehicle.manufactureYear() != null ? String.valueOf(vehicle.manufactureYear().getValue()) : null);
      pstmt.setString(7, vehicle.vinCode());

      return pstmt.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return 0;
  }

  @Override
  public int updateVehicle(VehicleDto vehicle) {
    String sql = "UPDATE vehicle SET registration_certificate_nr = ?, plate_nr = ?, brand = ?, model = ?, manufacture_year = ?, vin_code = ? WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, vehicle.registrationCertificateNr());
      pstmt.setString(2, vehicle.plateNr());
      pstmt.setString(3, vehicle.brand());
      pstmt.setString(4, vehicle.model());
      pstmt.setString(5, vehicle.manufactureYear() != null ? String.valueOf(vehicle.manufactureYear().getValue()) : null);
      pstmt.setString(6, vehicle.vinCode());
      pstmt.setString(7, vehicle.id().toString());

      return pstmt.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return 0;
  }

  @Override
  public int deleteVehicle(UUID id) {
    String sql = "DELETE FROM vehicle WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, id.toString());

      return pstmt.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return 0;
  }

  @Override
  public List<VehicleDto> getAllVehicles() {
    List<VehicleDto> vehicles = new ArrayList<>();
    String sql = "SELECT id, registration_certificate_nr, plate_nr, brand, model, manufacture_year, vin_code FROM vehicle";
    try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

      while (rs.next()) {
        VehicleDto vehicle = new VehicleDto(
          UUID.fromString(rs.getString("id")),
          rs.getString("registration_certificate_nr"),
          rs.getString("plate_nr"),
          rs.getString("brand"),
          rs.getString("model"),
          rs.getString("manufacture_year") == null ? null :Year.parse(rs.getString("manufacture_year")),
          rs.getString("vin_code")
        );
        vehicles.add(vehicle);
      }
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return vehicles;
  }

  private Connection getConnection() throws SQLException {
    return dataSource.getConnection();
  }
}
