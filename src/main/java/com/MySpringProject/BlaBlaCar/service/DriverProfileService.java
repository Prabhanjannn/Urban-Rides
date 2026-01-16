package com.MySpringProject.BlaBlaCar.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.MySpringProject.BlaBlaCar.dto.DriverProfileRequestDTO;
import com.MySpringProject.BlaBlaCar.dto.DriverProfileResponseDTO;
import com.MySpringProject.BlaBlaCar.entity.DriverProfile;
import com.MySpringProject.BlaBlaCar.entity.User;
import com.MySpringProject.BlaBlaCar.repository.DriverProfileRepository;
import com.MySpringProject.BlaBlaCar.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


@Service
public class DriverProfileService {

    private final DriverProfileRepository driverProfileRepository;
    private final UserRepository userRepository;

    public DriverProfileService(
            DriverProfileRepository driverProfileRepository,
            UserRepository userRepository) {
        this.driverProfileRepository = driverProfileRepository;
        this.userRepository = userRepository;
    }

    // ✅ CREATE PROFILE
    public DriverProfileResponseDTO createDriverProfile(
            DriverProfileRequestDTO dto,
            Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != User.Role.DRIVER) {
            throw new RuntimeException("Only drivers can create profile");
        }

        if (driverProfileRepository.findByUserId(userId).isPresent()) {
            throw new RuntimeException("Driver profile already exists");
        }

        DriverProfile profile = new DriverProfile();
        profile.setUser(user);
        profile.setLicenseNumber(dto.getLicenseNumber());
        profile.setCarDetails(dto.getCarDetails());
        profile.setPhoneNumber(dto.getPhoneNumber());

        return mapToResponse(driverProfileRepository.save(profile));
    }

    // ✅ GET MY PROFILE
    public DriverProfileResponseDTO getByUserId(Long userId) {
        return driverProfileRepository.findByUserId(userId)
                .map(this::mapToResponse)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Driver profile not found"
                    )
                );
    }


    // ✅ GET ALL (ADMIN / PASSENGER)
    public List<DriverProfileResponseDTO> getAllDriverProfiles() {
        return driverProfileRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ✅ DELETE (ADMIN)
    public void deleteDriverProfile(Long id) {
        driverProfileRepository.deleteById(id);
    }

    // 🔁 MAPPER
    private DriverProfileResponseDTO mapToResponse(DriverProfile profile) {
        DriverProfileResponseDTO dto = new DriverProfileResponseDTO();
        dto.setId(profile.getId());
        dto.setUserId(profile.getUser().getId());
        dto.setUserName(profile.getUser().getName());
        dto.setLicenseNumber(profile.getLicenseNumber());
        dto.setCarDetails(profile.getCarDetails());
        dto.setPhoneNumber(profile.getPhoneNumber()); 
        
        return dto;
    }
}
