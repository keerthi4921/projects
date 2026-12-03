package com.example.hotelmanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hotelmanagement.entity.Booking;
import com.example.hotelmanagement.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<Booking> createBooking(
            @Valid @RequestBody Booking booking) {

        return new ResponseEntity<>(
                bookingService.createBooking(booking),
                HttpStatus.CREATED);
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    @PutMapping("/{id}")
    public Booking updateBooking(
            @PathVariable Long id,
            @Valid @RequestBody Booking booking) {

        return bookingService.updateBooking(id, booking);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBooking(@PathVariable Long id) {

        bookingService.deleteBooking(id);

        return ResponseEntity.ok("Booking deleted successfully");
    }

    @GetMapping("/customer/{name}")
    public List<Booking> getBookingsByCustomer(
            @PathVariable String name) {

        return bookingService.getBookingsByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<Booking> getBookingsByStatus(
            @PathVariable String status) {

        return bookingService.getBookingsByStatus(status);
    }

    @GetMapping("/room/{roomNumber}")
    public List<Booking> getBookingsByRoom(
            @PathVariable String roomNumber) {

        return bookingService.getBookingsByRoom(roomNumber);
    }
}