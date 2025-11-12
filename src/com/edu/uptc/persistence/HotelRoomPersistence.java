package com.edu.uptc.persistence;


import com.edu.uptc.Model.HotelRoom;
import java.util.List;

public class HotelRoomPersistence {
    private JsonPersistence<HotelRoom> jsonPersistence;
    
    public HotelRoomPersistence() {
        this.jsonPersistence = new JsonPersistence<>("data/hotel_rooms.json", HotelRoom.class);
    }
    
    public void save(HotelRoom room) {
        jsonPersistence.save(room);
    }
    
    public List<HotelRoom> findAll() {
        return jsonPersistence.findAll();
    }
    
    public HotelRoom findByRoomNumber(String roomNumber) {
        return jsonPersistence.findById(roomNumber);
    }
    
    public void update(HotelRoom room) {
        jsonPersistence.update(room);
    }
    
    public void delete(String roomNumber) {
        jsonPersistence.delete(roomNumber);
    }
}