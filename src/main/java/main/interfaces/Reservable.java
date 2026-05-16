package main.interfaces;

import java.time.LocalDateTime;

public interface Reservable {
    void reserve(String plateNumber);
    void cancelReservation();
}
