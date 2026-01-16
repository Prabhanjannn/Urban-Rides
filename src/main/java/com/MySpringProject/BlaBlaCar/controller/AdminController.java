package com.MySpringProject.BlaBlaCar.controller;

import com.MySpringProject.BlaBlaCar.dto.*;
import com.MySpringProject.BlaBlaCar.entity.*;
import com.MySpringProject.BlaBlaCar.repository.*;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final RideRepository rideRepository;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final DriverProfileRepository driverProfileRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(RideRepository rideRepository,
                           BookingRepository bookingRepository,
                           UserRepository userRepository,
                           DriverProfileRepository driverProfileRepository,
                           PasswordEncoder passwordEncoder) {
        this.rideRepository = rideRepository;
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.driverProfileRepository = driverProfileRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ================= USERS =================

    @GetMapping("/users")
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> {
                    UserResponseDTO dto = new UserResponseDTO();
                    dto.setId(user.getId());
                    dto.setName(user.getName());
                    dto.setEmail(user.getEmail());
                    dto.setRole(user.getRole());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @PostMapping("/users")
    public UserResponseDTO createUser(@RequestBody UserRequestDTO request) {

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        User saved = userRepository.save(user);

        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(saved.getId());
        dto.setName(saved.getName());
        dto.setEmail(saved.getEmail());
        dto.setRole(saved.getRole());
        return dto;
    }

    // ================= RIDES =================

    @GetMapping("/rides")
    public List<RideResponseDTO> getAllRides() {
        return rideRepository.findAll()
                .stream()
                .map(this::mapToRideResponse)
                .collect(Collectors.toList());
    }

    @PutMapping("/rides/{id}")
    public RideResponseDTO updateRide(
            @PathVariable Long id,
            @RequestBody AdminRideRequestDTO request) {

        Ride ride = rideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        ride.setOrigin(request.getOrigin());
        ride.setDestination(request.getDestination());
        ride.setDepartureTime(request.getDepartureTime());
        ride.setAvailableSeats(request.getAvailableSeats());

        return mapToRideResponse(rideRepository.save(ride));
    }

    @DeleteMapping("/rides/{id}")
    public void deleteRide(@PathVariable Long id) {
        rideRepository.deleteById(id);
    }

    // ================= BOOKINGS =================

    @GetMapping("/bookings")
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(booking -> {
                    BookingResponseDTO dto = new BookingResponseDTO();
                    dto.setId(booking.getId());
                    dto.setRideId(booking.getRide().getId());
                    dto.setOrigin(booking.getRide().getOrigin());
                    dto.setDestination(booking.getRide().getDestination());
                    dto.setPassengerId(booking.getPassenger().getId());
                    dto.setPassengerName(booking.getPassenger().getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // ================= DRIVER PROFILES =================

    @GetMapping("/driver-profiles")
    public List<DriverProfileResponseDTO> getAllDriverProfiles() {
        return driverProfileRepository.findAll()
                .stream()
                .map(profile -> {
                    DriverProfileResponseDTO dto = new DriverProfileResponseDTO();
                    dto.setId(profile.getId());
                    dto.setUserId(profile.getUser().getId());
                    dto.setUserName(profile.getUser().getName());
                    dto.setLicenseNumber(profile.getLicenseNumber());
                    dto.setCarDetails(profile.getCarDetails());
                    dto.setPhoneNumber(profile.getPhoneNumber()); // ✅ ADD THIS
                    return dto;
                })
                .collect(Collectors.toList());
    }


    @DeleteMapping("/driver-profiles/{id}")
    public void deleteDriverProfile(@PathVariable Long id) {
        driverProfileRepository.deleteById(id);
    }

    // ================= HELPER =================

    private RideResponseDTO mapToRideResponse(Ride ride) {
        RideResponseDTO dto = new RideResponseDTO();
        dto.setId(ride.getId());
        dto.setOrigin(ride.getOrigin());
        dto.setDestination(ride.getDestination());
        dto.setDepartureTime(ride.getDepartureTime());
        dto.setPrice(ride.getPrice());
        dto.setAvailableSeats(ride.getAvailableSeats());
        dto.setStatus(ride.getStatus().name());
        dto.setDriverId(ride.getDriver().getId());
        dto.setDriverName(ride.getDriver().getName());
        return dto;
    }
}
