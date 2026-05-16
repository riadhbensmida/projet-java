package main.utils;

import main.models.*;
import main.services.ParkingManager;
import java.io.*;
import java.time.LocalDateTime;
import java.util.List;

public class FileHandler {
    private static final String FILE_PATH = "data/parking_data.csv";

    public static void saveAllData(ParkingManager manager) {
        File file = new File(FILE_PATH);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.println("REVENUE," + manager.getPaymentService().getTotalRevenue());
            for (Vehicle v : manager.getParkedVehicles()) {
                writer.println("VEHICLE," + v.getType() + "," + v.getPlateNumber() + "," + v.getOwnerName() + "," + v.getEntryTime());
            }
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    public static void loadAllData(ParkingManager manager) {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals("REVENUE")) {
                    manager.getPaymentService().setTotalRevenue(Double.parseDouble(parts[1]));
                } else if (parts[0].equals("VEHICLE")) {
                    String type = parts[1];
                    String plate = parts[2];
                    String owner = parts[3];
                    // Simply park them back (ignoring original time for simplicity in this demo)
                    Vehicle v;
                    if (type.equals("Car")) v = new Car(plate, owner);
                    else if (type.equals("Truck")) v = new Truck(plate, owner);
                    else v = new Motorcycle(plate, owner);
                    
                    try {
                        manager.parkVehicle(v);
                    } catch (Exception ignored) {}
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading data: " + e.getMessage());
        }
    }
}
