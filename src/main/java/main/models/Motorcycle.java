package main.models;

public class Motorcycle extends Vehicle {
    public Motorcycle(String plateNumber, String ownerName) {
        super(plateNumber, ownerName, "Motorcycle");
    }

    @Override
    public double calculateFee(long durationInHours) {
        return Math.max(1, durationInHours) * 2.5; // 2.5 TND/hour
    }
}
