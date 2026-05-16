package main.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import main.models.Car;
import main.models.Motorcycle;
import main.models.Truck;
import main.models.Vehicle;
import main.services.ParkingManager;

import java.time.LocalDateTime;

public class ParkingController {

    @FXML private TextField plateInput;
    @FXML private TextField ownerInput;
    @FXML private ComboBox<String> typeCombo;
    @FXML private TextField searchPlateInput;

    private final ParkingManager manager = ParkingManager.getInstance();

    @FXML
    public void initialize() {
        if (typeCombo != null) {
            typeCombo.getItems().addAll("Car", "Motorcycle", "Truck");
            typeCombo.getSelectionModel().selectFirst();
        }
    }

    @FXML
    private void handlePark() {
        String plate = plateInput.getText();
        String owner = ownerInput.getText();
        String type = typeCombo.getValue();

        if (plate.isEmpty() || owner.isEmpty()) {
            showAlert("Error", "Please fill all fields", Alert.AlertType.ERROR);
            return;
        }

        try {
            Vehicle v;
            switch (type) {
                case "Motorcycle" -> v = new Motorcycle(plate, owner);
                case "Truck" -> v = new Truck(plate, owner);
                default -> v = new Car(plate, owner);
            }
            manager.parkVehicle(v);
            showAlert("Success", "Vehicle parked successfully!", Alert.AlertType.INFORMATION);
            clearInputs();
        } catch (Exception e) {
            showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleRemove() {
        String plate = searchPlateInput.getText();
        if (plate.isEmpty()) {
            showAlert("Error", "Please enter a plate number", Alert.AlertType.ERROR);
            return;
        }

        try {
            double fee = manager.removeVehicle(plate);
            showAlert("Success", "Vehicle removed. Total fee: " + String.format("%.2f", fee) + " TND", Alert.AlertType.INFORMATION);
            searchPlateInput.clear();
        } catch (Exception e) {
            showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void clearInputs() {
        plateInput.clear();
        ownerInput.clear();
    }
}
