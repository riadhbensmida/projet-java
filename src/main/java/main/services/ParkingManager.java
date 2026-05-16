package main.services;

import main.exceptions.*;
import main.models.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingManager {
    private static ParkingManager instance;
    private Map<Integer, ParkingSpot> spots;
    private List<Vehicle> parkedVehicles;
    private Set<Reservation> reservations;
    private PaymentService paymentService;
    private int capacity;

    private ParkingManager(int capacity) {
        this.capacity = capacity;
        this.spots = new TreeMap<>(); // Sorted by spot number
        this.parkedVehicles = new ArrayList<>();
        this.reservations = new HashSet<>();
        this.paymentService = new PaymentService();

        for (int i = 1; i <= capacity; i++) {
            spots.put(i, new ParkingSpot(i));
        }
    }

    public static ParkingManager getInstance() {
        if (instance == null) instance = new ParkingManager(20);
        return instance;
    }

    public void parkVehicle(Vehicle vehicle) throws ParkingFullException {
        // Find reserved spot first
        ParkingSpot target = spots.values().stream()
                .filter(s -> s.isReserved() && s.getReservedForPlate().equalsIgnoreCase(vehicle.getPlateNumber()))
                .findFirst()
                .orElse(null);

        if (target == null) {
            target = spots.values().stream()
                    .filter(s -> !s.isOccupied() && !s.isReserved())
                    .findFirst()
                    .orElseThrow(() -> new ParkingFullException("Parking is Full!"));
        }

        target.park(vehicle);
        parkedVehicles.add(vehicle);
    }

    public double removeVehicle(String plateNumber) throws VehicleNotFoundException {
        ParkingSpot spot = spots.values().stream()
                .filter(s -> s.isOccupied() && s.getParkedVehicle().getPlateNumber().equalsIgnoreCase(plateNumber))
                .findFirst()
                .orElseThrow(() -> new VehicleNotFoundException("Vehicle not found!"));

        Vehicle vehicle = spot.getParkedVehicle();
        long hours = Duration.between(vehicle.getEntryTime(), LocalDateTime.now()).toHours();
        if (hours == 0) hours = 1;

        double baseFee = vehicle.calculateFee(hours);
        double finalAmount = paymentService.calculateFinalAmount(baseFee);
        
        paymentService.processPayment(finalAmount);
        spot.vacate();
        parkedVehicles.remove(vehicle);
        
        return finalAmount;
    }

    public void addReservation(String resId, String plate) throws InvalidReservationException {
        ParkingSpot spot = spots.values().stream()
                .filter(s -> !s.isOccupied() && !s.isReserved())
                .findFirst()
                .orElseThrow(() -> new InvalidReservationException("No free spots for reservation!"));

        spot.reserve(plate);
        reservations.add(new Reservation(resId, plate));
    }

    public void cancelReservation(String resId) {
        Reservation res = reservations.stream()
                .filter(r -> r.getReservationId().equals(resId))
                .findFirst()
                .orElse(null);

        if (res != null) {
            spots.values().stream()
                    .filter(s -> s.isReserved() && s.getReservedForPlate().equalsIgnoreCase(res.getPlateNumber()))
                    .findFirst()
                    .ifPresent(ParkingSpot::cancelReservation);
            reservations.remove(res);
        }
    }

    // Getters for UI
    public Map<Integer, ParkingSpot> getSpots() { return spots; }
    public List<Vehicle> getParkedVehicles() { return parkedVehicles; }
    public Set<Reservation> getReservations() { return reservations; }
    public PaymentService getPaymentService() { return paymentService; }
    public int getCapacity() { return capacity; }
}
