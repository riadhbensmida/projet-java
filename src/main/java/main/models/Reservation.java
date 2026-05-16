package main.models;

import java.time.LocalDateTime;

public class Reservation {
    private String reservationId;
    private String plateNumber;
    private LocalDateTime reservationTime;

    public Reservation(String reservationId, String plateNumber) {
        this.reservationId = reservationId;
        this.plateNumber = plateNumber;
        this.reservationTime = LocalDateTime.now();
    }

    public String getReservationId() { return reservationId; }
    public String getPlateNumber() { return plateNumber; }
    public LocalDateTime getReservationTime() { return reservationTime; }
}
