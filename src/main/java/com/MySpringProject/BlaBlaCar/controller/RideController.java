package com.MySpringProject.BlaBlaCar.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.MySpringProject.BlaBlaCar.dto.RideRequestDTO;
import com.MySpringProject.BlaBlaCar.dto.RideResponseDTO;
import com.MySpringProject.BlaBlaCar.security.CustomUserDetails;
import com.MySpringProject.BlaBlaCar.service.RideService;
import com.MySpringProject.BlaBlaCar.service.BookingService;
import com.MySpringProject.BlaBlaCar.dto.BookingResponseDTO;


@RestController
@RequestMapping("/rides")
@CrossOrigin(origins = "http://localhost:3000")
public class RideController {

    private final RideService rideService;
    private final BookingService bookingService;

    public RideController(RideService rideService,
                          BookingService bookingService) {
        this.rideService = rideService;
        this.bookingService = bookingService;
    }

    // ✅ Driver creates a ride
    @PostMapping
    @PreAuthorize("hasRole('DRIVER')")
    public RideResponseDTO createRide(@RequestBody RideRequestDTO dto,
                                      @AuthenticationPrincipal CustomUserDetails user) {
        dto.setDriverId(user.getId());
        return rideService.createRide(dto);
    }

    // ✅ All users can see available rides
    @GetMapping
    @PreAuthorize("hasAnyRole('DRIVER','PASSENGER','ADMIN')")
    public List<RideResponseDTO> getAllRides() {
        return rideService.getAllRides();
    }

    // ✅ Driver deletes their ride
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('DRIVER')")
    public void deleteRide(@PathVariable Long id,
                           @AuthenticationPrincipal CustomUserDetails user) {
        rideService.deleteRideByDriver(id, user.getId());
    }

    // ✅ Driver sees only their rides
    @GetMapping("/my-rides")
    @PreAuthorize("hasRole('DRIVER')")
    public List<RideResponseDTO> getMyRides(
            @AuthenticationPrincipal CustomUserDetails user) {
        return rideService.getRidesByDriver(user.getId());
    }

    // ✅ Driver sees passengers for a ride (NEW 🔥)
    @GetMapping("/{rideId}/passengers")
    @PreAuthorize("hasRole('DRIVER')")
    public List<BookingResponseDTO> getPassengersForRide(
            @PathVariable("rideId") Long rideId, // <-- add the name here
            @AuthenticationPrincipal CustomUserDetails user) {
        return bookingService.getBookingsForRideByDriver(
                rideId,
                user.getId()
        );
    }


    // ✅ Admin deletes all rides
    @DeleteMapping("/delete-all")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteAllRides() {
        rideService.deleteAllRides();
    }
}
