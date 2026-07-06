package com.project.service;

import com.project.model.Booking;
import com.project.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // Saves a new booking.
    public Booking saveBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    // Returns all bookings.
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Returns a booking by its ID.
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    // Updates an existing booking.
    public Booking updateBooking(Long id, Booking updatedBooking) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setCheckInDate(updatedBooking.getCheckInDate());
        booking.setCheckOutDate(updatedBooking.getCheckOutDate());
        booking.setTotalAmount(updatedBooking.getTotalAmount());
        booking.setBookingStatus(updatedBooking.getBookingStatus());
        booking.setUser(updatedBooking.getUser());
        booking.setRoom(updatedBooking.getRoom());

        return bookingRepository.save(booking);
    }

    // Deletes a booking by its ID.
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}