package org.example.cadveiculos;



import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class UserController {
    @FXML
    private TextField modelField;
    @FXML
    private TextField brandField;
    @FXML
    private TextField yearField;
    @FXML
    private TextField colorField;
    @FXML
    private TextField minPriceField;
    @FXML
    private TextField maxPriceField;
    @FXML
    private TextField maxMileageField;
    @FXML
    private ComboBox<String> statusCombo;
    @FXML
    private TableView<Vehicle> vehicleTable;

    private VehicleDAO vehicleDAO = new VehicleDAO();
    private ObservableList<Vehicle> vehicleList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Set up table columns
        TableColumn<Vehicle, Integer> idCol = (TableColumn<Vehicle, Integer>) vehicleTable.getColumns().get(0);
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        TableColumn<Vehicle, String> modelCol = (TableColumn<Vehicle, String>) vehicleTable.getColumns().get(1);
        modelCol.setCellValueFactory(new PropertyValueFactory<>("model"));
        TableColumn<Vehicle, String> brandCol = (TableColumn<Vehicle, String>) vehicleTable.getColumns().get(2);
        brandCol.setCellValueFactory(new PropertyValueFactory<>("brand"));
        TableColumn<Vehicle, Integer> yearCol = (TableColumn<Vehicle, Integer>) vehicleTable.getColumns().get(3);
        yearCol.setCellValueFactory(new PropertyValueFactory<>("year"));
        TableColumn<Vehicle, String> colorCol = (TableColumn<Vehicle, String>) vehicleTable.getColumns().get(4);
        colorCol.setCellValueFactory(new PropertyValueFactory<>("color"));
        TableColumn<Vehicle, Double> priceCol = (TableColumn<Vehicle, Double>) vehicleTable.getColumns().get(5);
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        TableColumn<Vehicle, Integer> mileageCol = (TableColumn<Vehicle, Integer>) vehicleTable.getColumns().get(6);
        mileageCol.setCellValueFactory(new PropertyValueFactory<>("mileage"));
        TableColumn<Vehicle, String> statusCol = (TableColumn<Vehicle, String>) vehicleTable.getColumns().get(7);
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        vehicleTable.setItems(vehicleList);
        statusCombo.getItems().addAll("", "disponível", "indisponível");
        statusCombo.setValue("");
        loadAllVehicles();
    }

    private void loadAllVehicles() {
        vehicleList.clear();
        vehicleList.addAll(vehicleDAO.getAllVehicles());
    }

    @FXML
    private void searchVehicles() {
        String model = modelField.getText().trim();
        String brand = brandField.getText().trim();
        Integer year = yearField.getText().trim().isEmpty() ? null : Integer.valueOf(yearField.getText().trim());
        String color = colorField.getText().trim();
        Double minPrice = minPriceField.getText().trim().isEmpty() ? null : Double.valueOf(minPriceField.getText().trim());
        Double maxPrice = maxPriceField.getText().trim().isEmpty() ? null : Double.valueOf(maxPriceField.getText().trim());
        Integer maxMileage = maxMileageField.getText().trim().isEmpty() ? null : Integer.valueOf(maxMileageField.getText().trim());
        String status = statusCombo.getValue().isEmpty() ? null : statusCombo.getValue();

        vehicleList.clear();
        vehicleList.addAll(vehicleDAO.searchVehicles(model, brand, year, color, minPrice, maxPrice, maxMileage, status));
    }

    @FXML
    private void clearFilters() {
        modelField.clear();
        brandField.clear();
        yearField.clear();
        colorField.clear();
        minPriceField.clear();
        maxPriceField.clear();
        maxMileageField.clear();
        statusCombo.setValue("");
        loadAllVehicles();
    }

    @FXML
    private void logout() {
        try {
            Stage stage = (Stage) vehicleTable.getScene().getWindow();
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("login-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 400, 300);
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
