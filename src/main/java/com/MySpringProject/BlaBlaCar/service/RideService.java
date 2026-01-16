package com.MySpringProject.BlaBlaCar.service;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.MySpringProject.BlaBlaCar.dto.RideRequestDTO;
import com.MySpringProject.BlaBlaCar.dto.RideResponseDTO;
import com.MySpringProject.BlaBlaCar.entity.Ride;
import com.MySpringProject.BlaBlaCar.entity.User;
import com.MySpringProject.BlaBlaCar.exception.ResourceNotFoundException;
import com.MySpringProject.BlaBlaCar.repository.RideRepository;
import com.MySpringProject.BlaBlaCar.repository.UserRepository;

@Service
public class RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;

    public RideService(RideRepository rideRepository, UserRepository userRepository) {
        this.rideRepository = rideRepository;
        this.userRepository = userRepository;
    }

    // ================= CREATE RIDE =================
    public RideResponseDTO createRide(RideRequestDTO dto) {
        String email = ((UserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal()).getUsername();

        User driver = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));

        if (driver.getDriverProfile() == null) {
            throw new IllegalStateException("Driver profile not created");
        }

        Ride ride = new Ride();
        ride.setDriver(driver);
        ride.setOrigin(dto.getOrigin());
        ride.setDestination(dto.getDestination());
        ride.setDepartureTime(dto.getDepartureTime());
        ride.setAvailableSeats(dto.getAvailableSeats());
        ride.setPrice(250.0); // dummy price

        Ride savedRide = rideRepository.save(ride);
        return mapToDTO(savedRide);
    }

    // ================= GET ALL RIDES =================
    public List<RideResponseDTO> getAllRides() {
        return rideRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ================= DELETE RIDE =================
    public void deleteRide(Long id) {
        if (!rideRepository.existsById(id)) {
            throw new ResourceNotFoundException("Ride not found with id " + id);
        }
        rideRepository.deleteById(id);
    }

    // ================= DELETE ALL RIDES =================
    public void deleteAllRides() {
        rideRepository.deleteAll();
    }

    // ================= ENTITY → DTO =================
    private RideResponseDTO mapToDTO(Ride ride) {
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
    
    public List<RideResponseDTO> getRidesByDriver(Long driverId) {
        return rideRepository.findByDriverId(driverId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }
    
 // ================= DELETE RIDE BY DRIVER =================
    public void deleteRideByDriver(Long rideId, Long driverId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new ResourceNotFoundException("Ride not found with id " + rideId));

        if (!ride.getDriver().getId().equals(driverId)) {
            throw new IllegalStateException("You are not allowed to delete this ride");
        }

        rideRepository.delete(ride);
    }



}
