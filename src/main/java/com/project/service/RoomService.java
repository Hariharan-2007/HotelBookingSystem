package com.project.service;

import com.project.model.Room;
import com.project.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // Saves a new room.
    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }

    // Returns all rooms.
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // Returns a room by its ID.
    public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

    // Updates an existing room.
    public Room updateRoom(Long id, Room updatedRoom) {

        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        room.setRoomNumber(updatedRoom.getRoomNumber());
        room.setRoomType(updatedRoom.getRoomType());
        room.setPricePerNight(updatedRoom.getPricePerNight());
        room.setAvailable(updatedRoom.isAvailable());
        room.setHotel(updatedRoom.getHotel());

        return roomRepository.save(room);
    }

    // Deletes a room by its ID.
    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }
}