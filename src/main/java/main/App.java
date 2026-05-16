package main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.services.ParkingManager;
import main.utils.FileHandler;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load persisted data on startup
        FileHandler.loadAllData(ParkingManager.getInstance());

        // Load the new JavaFX Dashboard
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main/views/dashboard.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("ParkEase – Smart Parking Management System");
        primaryStage.setScene(new Scene(root, 1000, 700));
        primaryStage.show();

        // Save data on close
        primaryStage.setOnCloseRequest(e -> {
            FileHandler.saveAllData(ParkingManager.getInstance());
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}
