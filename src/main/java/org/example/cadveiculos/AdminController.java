package org.example.cadveiculos;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class AdminController {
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
        loadVehicles();
    }

    private void loadVehicles() {
        vehicleList.clear();
        vehicleList.addAll(vehicleDAO.getAllVehicles());
    }

    @FXML
    private void addVehicle() {
        Vehicle vehicle = showVehicleDialog(null);
        if (vehicle != null) {
            vehicleDAO.addVehicle(vehicle);
            loadVehicles();
        }
    }

    @FXML
    private void editVehicle() {
        Vehicle selected = vehicleTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Vehicle updated = showVehicleDialog(selected);
            if (updated != null) {
                vehicleDAO.updateVehicle(updated);
                loadVehicles();
            }
        } else {
            showAlert("Selecione um veículo para editar.");
        }
    }

    @FXML
    private void deleteVehicle() {
        Vehicle selected = vehicleTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Deletar este veículo?", ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.YES) {
                vehicleDAO.deleteVehicle(selected.getId());
                loadVehicles();
            }
        } else {
            showAlert("Selecione um veículo para deletar.");
        }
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

    private Vehicle showVehicleDialog(Vehicle vehicle) {
        Dialog<Vehicle> dialog = new Dialog<>();
        dialog.setTitle(vehicle == null ? "Adicionar" : "Editar");
        dialog.setHeaderText(vehicle == null ? "Insira as informações" : "Edite as informações");

        ButtonType saveButtonType = new ButtonType("Salvar", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

        TextField modelField = new TextField(vehicle != null ? vehicle.getModel() : "");
        TextField brandField = new TextField(vehicle != null ? vehicle.getBrand() : "");
        TextField yearField = new TextField(vehicle != null ? String.valueOf(vehicle.getYear()) : "");
        TextField colorField = new TextField(vehicle != null ? vehicle.getColor() : "");
        TextField priceField = new TextField(vehicle != null ? String.valueOf(vehicle.getPrice()) : "");
        TextField mileageField = new TextField(vehicle != null ? String.valueOf(vehicle.getMileage()) : "");
        ComboBox<String> statusCombo = new ComboBox<>();
        statusCombo.getItems().addAll("disponível", "vendido");
        statusCombo.setValue(vehicle != null ? vehicle.getStatus() : "disponível");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Modelo:"), 0, 0);
        grid.add(modelField, 1, 0);
        grid.add(new Label("Marca:"), 0, 1);
        grid.add(brandField, 1, 1);
        grid.add(new Label("Ano:"), 0, 2);
        grid.add(yearField, 1, 2);
        grid.add(new Label("Cor:"), 0, 3);
        grid.add(colorField, 1, 3);
        grid.add(new Label("Preço:"), 0, 4);
        grid.add(priceField, 1, 4);
        grid.add(new Label("KM Rodados:"), 0, 5);
        grid.add(mileageField, 1, 5);
        grid.add(new Label("Status:"), 0, 6);
        grid.add(statusCombo, 1, 6);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                try {
                    int id = vehicle != null ? vehicle.getId() : 0;
                    String model = modelField.getText();
                    String brand = brandField.getText();
                    int year = Integer.parseInt(yearField.getText());
                    String color = colorField.getText();
                    double price = Double.parseDouble(priceField.getText());
                    int mileage = Integer.parseInt(mileageField.getText());
                    String status = statusCombo.getValue();
                    return new Vehicle(id, model, brand, year, color, price, mileage, status);
                } catch (NumberFormatException e) {
                    showAlert("Entrada inválida. Favor inserir números de ano, preço, e KM Rodados.");
                    return null;
                }
            }
            return null;
        });

        Optional<Vehicle> result = dialog.showAndWait();
        return result.orElse(null);
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.showAndWait();
    }
}
