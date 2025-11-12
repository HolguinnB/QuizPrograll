/*
package com.edu.uptc.persistence;

import com.edu.uptc.Model.RoomReservation;
import java.util.List;

public class RoomReservationPersistence {
    private JsonPersistence<RoomReservation> jsonPersistence;
    
    public RoomReservationPersistence() {
        this.jsonPersistence = new JsonPersistence<>("data/room_reservations.json", RoomReservation.class);
    }
    
    public void save(RoomReservation reservation) {
        jsonPersistence.save(reservation);
    }
    
    public List<RoomReservation> findAll() {
        return jsonPersistence.findAll();
    }
    
    public RoomReservation findByReservationCode(String reservationCode) {
        return jsonPersistence.findById(reservationCode);
    }
    
    public void update(RoomReservation reservation) {
        jsonPersistence.update(reservation);
    }
    
    public void logicalDelete(String reservationCode) {
        RoomReservation reservation = findByReservationCode(reservationCode);
        if (reservation != null) {
            reservation.setActive(false);
            update(reservation);
        }
    }
}
*/

package com.edu.uptc.persistence;

import com.edu.uptc.Model.RoomReservation;
import java.util.List;
import java.util.stream.Collectors;

public class RoomReservationPersistence {
    private JsonPersistence<RoomReservation> jsonPersistence;
    
    public RoomReservationPersistence() {
        this.jsonPersistence = new JsonPersistence<>("data/room_reservations.json", RoomReservation.class);
    }
    
    public void save(RoomReservation reservation) {
        jsonPersistence.save(reservation);
    }
    
    public List<RoomReservation> findAll() {
        return jsonPersistence.findAll();
    }
    
    public List<RoomReservation> findActiveReservations() {
        return jsonPersistence.findAll().stream()
                .filter(RoomReservation::isActive)
                .collect(Collectors.toList());
    }
    
    public RoomReservation findByReservationCode(String reservationCode) {
        return jsonPersistence.findById(reservationCode);
    }
    
    public void update(RoomReservation reservation) {
        jsonPersistence.update(reservation);
    }
    
    public void delete(String reservationCode) {
        jsonPersistence.delete(reservationCode);
    }
    
    public void logicalDelete(String reservationCode) {
        RoomReservation reservation = findByReservationCode(reservationCode);
        if (reservation != null) {
            reservation.setActive(false);
            update(reservation);
        }
    }
    
    public List<RoomReservation> findByRoomNumber(String roomNumber) {
        return jsonPersistence.findAll().stream()
                .filter(reservation -> reservation.getRoomNumber().equals(roomNumber))
                .collect(Collectors.toList());
    }
}