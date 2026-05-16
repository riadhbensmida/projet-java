package main.models;

import main.interfaces.Reservable;

public class ParkingSpot implements Reservable {
    private int spotNumber;
    private boolean isOccupied;
    private Vehicle parkedVehicle;
    private boolean isReserved;
    private String reservedForPlate;

    public ParkingSpot(int spotNumber) {
        this.spotNumber = spotNumber;
        this.isOccupied = false;
        this.isReserved = false;
    }

    public void park(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
        this.isReserved = false;
        this.reservedForPlate = null;
    }

    public void vacate() {
        this.parkedVehicle = null;
        this.isOccupied = false;
    }

    @Override
    public void reserve(String plateNumber) {
        this.isReserved = true;
        this.reservedForPlate = plateNumber;
    }

    @Override
    public void cancelReservation() {
        this.isReserved = false;
        this.reservedForPlate = null;
    }

    // Getters
    public int getSpotNumber() { return spotNumber; }
    public boolean isOccupied() { return isOccupied; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }
    public boolean isReserved() { return isReserved; }
    public String getReservedForPlate() { return reservedForPlate; }

    public String getStatus() {
        if (isOccupied) return "Occupied (" + parkedVehicle.getPlateNumber() + ")";
        if (isReserved) return "Reserved (" + reservedForPlate + ")";
        return "Free";
    }
}
