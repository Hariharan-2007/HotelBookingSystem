package com.project.service;

import com.project.model.Hotel;
import com.project.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    // Saves a new hotel.
    public Hotel saveHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    // Returns all hotels.
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    // Returns a hotel by its ID.
    public Optional<Hotel> getHotelById(Long id) {
        return hotelRepository.findById(id);
    }

    // Updates an existing hotel.
    public Hotel updateHotel(Long id, Hotel updatedHotel) {

        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        hotel.setName(updatedHotel.getName());
        hotel.setLocation(updatedHotel.getLocation());
        hotel.setTotalRooms(updatedHotel.getTotalRooms());
        hotel.setRating(updatedHotel.getRating());

        return hotelRepository.save(hotel);
    }

    // Deletes a hotel by its ID.
    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }
}