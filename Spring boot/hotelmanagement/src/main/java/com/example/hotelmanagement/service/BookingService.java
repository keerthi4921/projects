package com.example.hotelmanagement.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.hotelmanagement.entity.Booking;
import com.example.hotelmanagement.repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(Booking booking) {

        validateBooking(booking);

        checkRoomAvailability(booking, null);

        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {

        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Booking not found"));
    }

    public Booking updateBooking(Long id, Booking updatedBooking) {

        Booking existingBooking = getBookingById(id);

        validateBooking(updatedBooking);

        checkRoomAvailability(updatedBooking, id);

        existingBooking.setCustomerName(updatedBooking.getCustomerName());
        existingBooking.setRoomNumber(updatedBooking.getRoomNumber());
        existingBooking.setRoomNumber(updatedBooking.getRoomNumber());
        existingBooking.setRoomNumber(updatedBooking.getRoomNumber());
        existingBooking.setCheckOutDate(updatedBooking.getCheckOutDate());
        existingBooking.setCheckOutDate(updatedBooking.getCheckOutDate());
        existingBooking.setNumberOfGuests(updatedBooking.getNumberOfGuests());
        existingBooking.setBookingStatus(updatedBooking.getBookingStatus());

        return bookingRepository.save(existingBooking);
    }

    public void deleteBooking(Long id) {

        Booking booking = getBookingById(id);

        bookingRepository.delete(booking);
    }

    public List<Booking> getBookingsByCustomer(String name) {
        return bookingRepository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<Booking> getBookingsByStatus(String status) {
        return bookingRepository.findByBookingStatusIgnoreCase(status);
    }

    public List<Booking> getBookingsByRoom(String roomNumber) {
        return bookingRepository.findByRoomNumber(roomNumber);
    }

    private void validateBooking(Booking booking) {

        LocalDate checkIn = booking.getCheckOutDate();
        LocalDate checkOut = booking.getCheckOutDate();

        if (checkIn == null || checkOut == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Check-in and check-out dates are required");
        }

        if (!checkOut.isAfter(checkIn)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Check-out date must be after check-in date");
        }

        if (booking.getBookingStatus() == null ||
                booking.getBookingStatus().isBlank()) {
            booking.setBookingStatus("CONFIRMED");
        }

        booking.setBookingStatus(
                booking.getBookingStatus().toUpperCase());

        if (!List.of("CONFIRMED", "CANCELLED", "PENDING")
                .contains(booking.getBookingStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid booking status");
        }
    }

    private void checkRoomAvailability(Booking booking, Long bookingId) {

        if (!"CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {

            boolean exists = bookingRepository.existsOverlappingBooking(
                    booking.getRoomNumber(),
                    booking.getCheckOutDate(),
                    booking.getCheckOutDate(),
                    bookingId
            );

            if (exists) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Room is already booked for the selected dates");
            }
        }
    }
}