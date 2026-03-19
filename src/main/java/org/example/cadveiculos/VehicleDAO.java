package org.example.cadveiculos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {
    public void addVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicle (modelo, marca, ano, cor, preco, quilometragem, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, vehicle.getModel());
            stmt.setString(2, vehicle.getBrand());
            stmt.setInt(3, vehicle.getYear());
            stmt.setString(4, vehicle.getColor());
            stmt.setDouble(5, vehicle.getPrice());
            stmt.setInt(6, vehicle.getMileage());
            stmt.setString(7, vehicle.getStatus());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Vehicle> getAllVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT * FROM vehicle";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                vehicles.add(new Vehicle(rs.getInt("id"), rs.getString("modelo"), rs.getString("marca"),
                        rs.getInt("ano"), rs.getString("cor"), rs.getDouble("preco"),
                        rs.getInt("quilometragem"), rs.getString("status")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vehicles;
    }

    public void updateVehicle(Vehicle vehicle) {
        String sql = "UPDATE vehicle SET modelo = ?, marca = ?, ano = ?, cor = ?, preco = ?, quilometragem = ?, status = ? WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, vehicle.getModel());
            stmt.setString(2, vehicle.getBrand());
            stmt.setInt(3, vehicle.getYear());
            stmt.setString(4, vehicle.getColor());
            stmt.setDouble(5, vehicle.getPrice());
            stmt.setInt(6, vehicle.getMileage());
            stmt.setString(7, vehicle.getStatus());
            stmt.setInt(8, vehicle.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteVehicle(int id) {
        String sql = "DELETE FROM vehicle WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Vehicle> searchVehicles(String model, String brand, Integer year, String color,
                                        Double minPrice, Double maxPrice, Integer maxMileage, String status) {

        List<Vehicle> vehicles = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM vehicle WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (model != null && !model.isEmpty()) {
            sql.append(" AND modelo ILIKE ?");
            params.add("%" + model + "%");
        }
        if (brand != null && !brand.isEmpty()) {
            sql.append(" AND marca ILIKE ?");
            params.add("%" + brand + "%");
        }
        if (year != null) {
            sql.append(" AND ano = ?");
            params.add(year);
        }
        if (color != null && !color.isEmpty()) {
            sql.append(" AND cor ILIKE ?");
            params.add("%" + color + "%");
        }
        if (minPrice != null) {
            sql.append(" AND preco >= ?");
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql.append(" AND preco <= ?");
            params.add(maxPrice);
        }
        if (maxMileage != null) {
            sql.append(" AND quilometragem <= ?");
            params.add(maxMileage);
        }
        if (status != null && !status.isEmpty()) {
            sql.append(" AND status = ?");
            params.add(status);
        }

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                vehicles.add(new Vehicle(
                        rs.getInt("id"),
                        rs.getString("modelo"),
                        rs.getString("marca"),
                        rs.getInt("ano"),
                        rs.getString("cor"),
                        rs.getDouble("preco"),
                        rs.getInt("quilometragem"),
                        rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicles;
    }
}