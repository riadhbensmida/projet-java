package main.models;

public class Car extends Vehicle {
    public Car(String plateNumber, String ownerName) {
        super(plateNumber, ownerName, "Car");
    }

    @Override
    public double calculateFee(long durationInHours) {
        return Math.max(1, durationInHours) * 5.0; // 5 TND/hour
    }
}
