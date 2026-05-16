package main.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import main.models.Reservation;
import main.services.ParkingManager;

public class ReservationController {

    @FXML private TextField resIdInput;
    @FXML private TextField plateInput;
    @FXML private TableView<Reservation> reservationTable;
    @FXML private TableColumn<Reservation, String> colId;
    @FXML private TableColumn<Reservation, String> colPlate;
    @FXML private TableColumn<Reservation, String> colTime;

    private final ParkingManager manager = ParkingManager.getInstance();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("reservationId"));
        colPlate.setCellValueFactory(new PropertyValueFactory<>("plateNumber"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("reservationTime"));
        
        refreshTable();
    }

    @FXML
    private void handleAddReservation() {
        String id = resIdInput.getText();
        String plate = plateInput.getText();

        if (id.isEmpty() || plate.isEmpty()) {
            showAlert("Error", "Please fill all fields", Alert.AlertType.ERROR);
            return;
        }

        try {
            manager.addReservation(id, plate);
            showAlert("Success", "Reservation added!", Alert.AlertType.INFORMATION);
            resIdInput.clear();
            plateInput.clear();
            refreshTable();
        } catch (Exception e) {
            showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleCancelReservation() {
        Reservation selected = reservationTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Please select a reservation to cancel", Alert.AlertType.ERROR);
            return;
        }

        manager.cancelReservation(selected.getReservationId());
        showAlert("Success", "Reservation cancelled", Alert.AlertType.INFORMATION);
        refreshTable();
    }

    private void refreshTable() {
        reservationTable.setItems(FXCollections.observableArrayList(manager.getReservations()));
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
