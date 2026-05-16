package main.models;

public class Truck extends Vehicle {
    public Truck(String plateNumber, String ownerName) {
        super(plateNumber, ownerName, "Truck");
    }

    @Override
    public double calculateFee(long durationInHours) {
        return Math.max(1, durationInHours) * 10.0; // 10 TND/hour
    }
}
