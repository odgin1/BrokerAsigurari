package com.odgi.broker.dao;

import com.odgi.broker.dao.dto.PersonDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import javax.sql.DataSource;

public class PersonRepositoryImpl implements PersonRepository {

  private final DataSource dataSource;

  public PersonRepositoryImpl(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  @Override
  public Optional<PersonDto> getPersonById(UUID id) {
    String sql = "SELECT id, first_name, last_name, civil_number, birth_date FROM person WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, id.toString());

      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          return Optional.of(new PersonDto(
            UUID.fromString(rs.getString("id")),
            rs.getString("first_name"),
            rs.getString("last_name"),
            rs.getString("civil_number"),
            rs.getDate("birth_date").toLocalDate()
          ));
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return Optional.empty();
  }

  @Override
  public PersonDto createPerson(String id, PersonDto person) {
    String sql = "INSERT INTO person (id, first_name, last_name, civil_number, birth_date) VALUES (?, ?, ?, ?, ?)";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, id);
      pstmt.setString(2, person.firstName() == null ? null : person.firstName());
      pstmt.setString(3, person.lastName() == null ? null : person.lastName());
      pstmt.setString(4, person.civilNumber());
      pstmt.setDate(5, person.birthDate() == null ? null : Date.valueOf(person.birthDate()));

      pstmt.executeUpdate();
      return person.cloneIt(UUID.fromString(id));
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return null;
  }

  @Override
  public PersonDto updatePerson(PersonDto person) {
    String sql = "UPDATE person SET first_name = ?, last_name = ?, civil_number = ?, birth_date = ? WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, person.firstName());
      pstmt.setString(2, person.lastName());
      pstmt.setString(3, person.civilNumber());
      pstmt.setDate(4, Date.valueOf(person.birthDate()));
      pstmt.setString(5, person.id().toString());

      pstmt.executeUpdate();
      return person.cloneIt();
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
    return null;
  }

  @Override
  public void deletePerson(UUID id) {
    String sql = "DELETE FROM person WHERE id = ?";
    try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, id.toString());

      pstmt.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
      //TODO Log the exception, rethrow it, or handle it as needed
    }
  }

  @Override
  public List<PersonDto> getAllPersons() {
    List<PersonDto> persons = new ArrayList<>();
    String sql = "SELECT id, first_name, last_name, civil_number, birth_date FROM person";
    try (Connection conn = getConnection();
      Statement stmt = conn.createStatement();
      ResultSet rs = stmt.executeQuery(sql)) {

      while (rs.next()) {
        PersonDto person = new PersonDto(
          UUID.fromString(rs.getString("id")),
          rs.getString("first_name"),
          rs.getString("last_name"),
          rs.getString("civil_number"),
          rs.getDate("birth_date") == null ? null : rs.getDate("birth_date").toLocalDate()
        );
        persons.add(person);
      }
    } catch (SQLException e) {
      //TODO
      e.printStackTrace();
    }
    return persons;
  }

  private Connection getConnection() throws SQLException {
    return dataSource.getConnection();
  }
}
