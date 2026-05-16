package main.models;

import java.time.LocalDateTime;

public abstract class Vehicle {
    protected String plateNumber;
    protected String ownerName;
    protected LocalDateTime entryTime;
    protected String type;

    public Vehicle(String plateNumber, String ownerName, String type) {
        this.plateNumber = plateNumber;
        this.ownerName = ownerName;
        this.entryTime = LocalDateTime.now();
        this.type = type;
    }

    public abstract double calculateFee(long durationInHours);

    // Getters
    public String getPlateNumber() { return plateNumber; }
    public String getOwnerName() { return ownerName; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return type + " [" + plateNumber + "]";
    }
}
