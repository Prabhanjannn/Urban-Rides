package com.MySpringProject.BlaBlaCar.controller;
import com.MySpringProject.BlaBlaCar.dto.RideRequestDTO;
import com.MySpringProject.BlaBlaCar.dto.RideResponseDTO;
import com.MySpringProject.BlaBlaCar.entity.Ride;
import com.MySpringProject.BlaBlaCar.entity.User;
import com.MySpringProject.BlaBlaCar.repository.DriverProfileRepository;
import com.MySpringProject.BlaBlaCar.repository.RideRepository;
import com.MySpringProject.BlaBlaCar.repository.UserRepository;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/driver")
public class DriverController {

    private final RideRepository rideRepository;
    private final DriverProfileRepository driverProfileRepository;
    private final UserRepository userRepository;

    public DriverController(RideRepository rideRepository,
                            DriverProfileRepository driverProfileRepository,
                            UserRepository userRepository) {
        this.rideRepository = rideRepository;
        this.driverProfileRepository = driverProfileRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/rides")
    public List<RideResponseDTO> getMyRides() {
        String email = ((UserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal())
                .getUsername();

        User driver = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        return rideRepository.findAllByDriver(driver).stream()
                .map(ride -> {
                    RideResponseDTO dto = new RideResponseDTO();
                    dto.setId(ride.getId());
                    dto.setOrigin(ride.getOrigin());
                    dto.setDestination(ride.getDestination());
                    dto.setDepartureTime(ride.getDepartureTime());
                    dto.setPrice(ride.getPrice());
                    dto.setAvailableSeats(ride.getAvailableSeats());
                    dto.setStatus(ride.getStatus().name());
                    dto.setDriverId(driver.getId());
                    dto.setDriverName(driver.getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // ================= POST /driver/rides =================
    @PostMapping("/rides")
    public RideResponseDTO createRide(@RequestBody RideRequestDTO dto) {
        String email = ((UserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal())
                .getUsername();

        User driver = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        if (driver.getDriverProfile() == null) {
            throw new RuntimeException("Driver profile not created");
        }

        Ride ride = new Ride();
        ride.setDriver(driver);
        ride.setOrigin(dto.getOrigin());
        ride.setDestination(dto.getDestination());
        ride.setDepartureTime(dto.getDepartureTime());
        ride.setAvailableSeats(dto.getAvailableSeats());
        ride.setPrice(250.0); // placeholder price

        Ride saved = rideRepository.save(ride);

        RideResponseDTO response = new RideResponseDTO();
        response.setId(saved.getId());
        response.setOrigin(saved.getOrigin());
        response.setDestination(saved.getDestination());
        response.setDepartureTime(saved.getDepartureTime());
        response.setAvailableSeats(saved.getAvailableSeats());
        response.setPrice(saved.getPrice());
        response.setStatus(saved.getStatus().name());
        response.setDriverId(driver.getId());
        response.setDriverName(driver.getName());

        return response;
    }
}
