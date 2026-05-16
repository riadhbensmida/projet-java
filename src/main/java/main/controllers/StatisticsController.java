package main.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import main.models.Vehicle;
import main.services.ParkingManager;
import main.utils.FileHandler;

public class StatisticsController {

    @FXML private Label revenueLabel;
    @FXML private Label totalParkedLabel;
    @FXML private TableView<Vehicle> vehiclesTable;
    @FXML private TableColumn<Vehicle, String> colPlate;
    @FXML private TableColumn<Vehicle, String> colOwner;
    @FXML private TableColumn<Vehicle, String> colType;
    @FXML private TableColumn<Vehicle, String> colEntry;

    private final ParkingManager manager = ParkingManager.getInstance();

    @FXML
    public void initialize() {
        colPlate.setCellValueFactory(new PropertyValueFactory<>("plateNumber"));
        colOwner.setCellValueFactory(new PropertyValueFactory<>("ownerName"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colEntry.setCellValueFactory(new PropertyValueFactory<>("entryTime"));

        refresh();
    }

    public void refresh() {
        double revenue = manager.getPaymentService().getTotalRevenue();
        int totalParked = manager.getParkedVehicles().size();

        revenueLabel.setText(String.format("%.2f TND", revenue));
        totalParkedLabel.setText(String.valueOf(totalParked));

        vehiclesTable.setItems(FXCollections.observableArrayList(manager.getParkedVehicles()));
    }

    @FXML
    private void handleExport() {
        try {
            // Simple export logic using the existing FileHandler or a custom one
            FileHandler.saveAllData(manager);
            showAlert("Success", "Data exported and saved to local storage (CSV)!", Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            showAlert("Error", "Failed to export data: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
