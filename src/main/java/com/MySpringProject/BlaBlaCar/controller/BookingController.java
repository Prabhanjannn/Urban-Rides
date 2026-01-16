package com.MySpringProject.BlaBlaCar.controller;

import com.MySpringProject.BlaBlaCar.dto.BookingRequestDTO;
import com.MySpringProject.BlaBlaCar.dto.BookingResponseDTO;
import com.MySpringProject.BlaBlaCar.security.CustomUserDetails;
import com.MySpringProject.BlaBlaCar.service.BookingService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = "http://localhost:5173") // ✅ FIXED
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // ================= ADMIN =================

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<BookingResponseDTO> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public BookingResponseDTO getBooking(
            @PathVariable("id") Long id) {
        return bookingService.getBookingById(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteBooking(
            @PathVariable("id") Long id) {
        bookingService.deleteBooking(id);
    }

    @DeleteMapping("/delete-all")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteAllBookings() {
        bookingService.deleteAllBookings();
    }

    // ================= PASSENGER =================

    @GetMapping("/my-rides")
    @PreAuthorize("hasRole('PASSENGER')")
    public List<BookingResponseDTO> getMyBookings(
            @AuthenticationPrincipal CustomUserDetails passenger) {

        return bookingService.getBookingsByPassenger(passenger.getId());
    }

    @PostMapping
    @PreAuthorize("hasRole('PASSENGER')")
    public BookingResponseDTO createBooking(
            @RequestBody BookingRequestDTO dto,
            @AuthenticationPrincipal CustomUserDetails passenger) {

        dto.setPassengerId(passenger.getId());
        return bookingService.createBooking(dto);
    }

    // ================= DRIVER =================

    // ✅ THIS WAS MISSING (CRITICAL)
    @GetMapping("/ride/{rideId}")
    @PreAuthorize("hasRole('DRIVER')")
    public List<BookingResponseDTO> getBookingsForRide(
            @PathVariable("rideId") Long rideId,
            @AuthenticationPrincipal CustomUserDetails driver) {

        return bookingService.getBookingsForRideByDriver(
                rideId,
                driver.getId()
        );
    }

    @PutMapping("/{bookingId}/confirm")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<?> confirmBooking(
            @PathVariable("bookingId") Long bookingId,
            @AuthenticationPrincipal CustomUserDetails driver) {

        bookingService.confirmBooking(bookingId, driver.getId());
        return ResponseEntity.ok("Booking confirmed");
    }

    @PutMapping("/{bookingId}/reject")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<?> rejectBooking(
            @PathVariable("bookingId") Long bookingId,
            @AuthenticationPrincipal CustomUserDetails driver) {

        bookingService.rejectBooking(bookingId, driver.getId());
        return ResponseEntity.ok("Booking rejected");
    }
}

