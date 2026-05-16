package main.controllers;

import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import main.models.ParkingSpot;
import main.services.ParkingManager;
import main.utils.FileHandler;

import java.io.IOException;
import java.util.Map;

public class DashboardController {

    @FXML private Label totalSpotsLabel;
    @FXML private Label occupiedSpotsLabel;
    @FXML private Label freeSpotsLabel;
    @FXML private Label freeCountLabel;
    @FXML private Label occupiedCountLabel;
    @FXML private Label reservedCountLabel;

    @FXML private StackPane contentArea;
    @FXML private VBox dashboardView;
    @FXML private GridPane parkingGrid;

    @FXML private Button btnDashboard;
    @FXML private Button btnParking;
    @FXML private Button btnReservations;
    @FXML private Button btnStatistics;

    private final ParkingManager manager = ParkingManager.getInstance();

    @FXML
    public void initialize() {
        refresh();
        setActiveButton(btnDashboard);
    }

    public void refresh() {
        int total = manager.getCapacity();
        int occupied = manager.getParkedVehicles().size();
        
        int reservedCount = (int) manager.getSpots().values().stream().filter(ParkingSpot::isReserved).count();
        int free = total - occupied - reservedCount;

        if (totalSpotsLabel != null) totalSpotsLabel.setText(String.valueOf(total));
        if (occupiedSpotsLabel != null) occupiedSpotsLabel.setText(String.valueOf(occupied));
        if (freeSpotsLabel != null) freeSpotsLabel.setText(String.valueOf(free + reservedCount));

        if (freeCountLabel != null) freeCountLabel.setText("Free: " + free);
        if (occupiedCountLabel != null) occupiedCountLabel.setText("Occupied: " + occupied);
        if (reservedCountLabel != null) reservedCountLabel.setText("Reserved: " + reservedCount);

        updateGrid();
    }

    private void updateGrid() {
        if (parkingGrid == null) return;

        Map<Integer, ParkingSpot> spots = manager.getSpots();
        for (Node node : parkingGrid.getChildren()) {
            if (node instanceof VBox spotBox) {
                javafx.scene.text.Text iconNode = (javafx.scene.text.Text) spotBox.getChildren().get(0);
                Label idLabel = (Label) spotBox.getChildren().get(1);
                
                String idText = idLabel.getText().replace("P-", "");
                int spotId = Integer.parseInt(idText);
                ParkingSpot spot = spots.get(spotId);

                if (spot.isOccupied()) {
                    spotBox.setStyle("-fx-background-color: #f43f5e; -fx-background-radius: 16;");
                    String vehicleType = spot.getParkedVehicle().getType();
                    switch (vehicleType) {
                        case "Motorcycle" -> iconNode.setText("🛵");
                        case "Truck" -> iconNode.setText("🚛");
                        default -> iconNode.setText("🚗");
                    }
                } else if (spot.isReserved()) {
                    spotBox.setStyle("-fx-background-color: #f59e0b; -fx-background-radius: 16;");
                    iconNode.setText("🅿");
                } else {
                    spotBox.setStyle("-fx-background-color: #84cc16; -fx-background-radius: 16;");
                    iconNode.setText("🅿");
                }
            }
        }
    }

    @FXML
    private void showDashboard() {
        refresh();
        applyTransition(dashboardView);
        setActiveButton(btnDashboard);
    }

    @FXML
    private void showParking() {
        loadView("/main/views/parkVehicle.fxml", btnParking);
    }

    @FXML
    private void showReservations() {
        loadView("/main/views/reservation.fxml", btnReservations);
    }

    @FXML
    private void showStatistics() {
        loadView("/main/views/statistics.fxml", btnStatistics);
    }

    private void loadView(String fxmlPath, Button activeBtn) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            applyTransition(root);
            setActiveButton(activeBtn);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void applyTransition(Node node) {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(node);
        
        FadeTransition fade = new FadeTransition(Duration.millis(400), node);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);
        fade.play();
    }

    private void setActiveButton(Button activeBtn) {
        Button[] buttons = {btnDashboard, btnParking, btnReservations, btnStatistics};
        for (Button btn : buttons) {
            if (btn == null) continue;
            if (btn == activeBtn) {
                btn.setStyle("-fx-background-color: rgba(255,255,255,0.12); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 12; -fx-padding: 12 18; -fx-cursor: hand; -fx-alignment: CENTER_LEFT;");
            } else {
                btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-background-radius: 12; -fx-padding: 12 18; -fx-cursor: hand; -fx-alignment: CENTER_LEFT;");
            }
        }
    }

    @FXML
    private void exitSystem() {
        FileHandler.saveAllData(manager);
        Platform.exit();
        System.exit(0);
    }
}
