package com.MySpringProject.BlaBlaCar.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.MySpringProject.BlaBlaCar.dto.DriverProfileRequestDTO;
import com.MySpringProject.BlaBlaCar.dto.DriverProfileResponseDTO;
import com.MySpringProject.BlaBlaCar.security.CustomUserDetails;
import com.MySpringProject.BlaBlaCar.service.DriverProfileService;

@RestController
@RequestMapping("/driver-profiles")
public class DriverProfileController {

    private final DriverProfileService service;

    public DriverProfileController(DriverProfileService service) {
        this.service = service;
    }

    // ================= DRIVER creates own profile =================
    @PostMapping
    @PreAuthorize("hasRole('DRIVER')")
    public DriverProfileResponseDTO create(
            @RequestBody DriverProfileRequestDTO dto,
            @AuthenticationPrincipal CustomUserDetails user) {

        return service.createDriverProfile(dto, user.getId());
    }

    // ================= ADMIN creates profile for a DRIVER =================
    @PostMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public DriverProfileResponseDTO createForAdmin(
            @RequestBody DriverProfileRequestDTO dto) {

        if (dto.getUserId() == null) {
            throw new RuntimeException("UserId is required");
        }

        return service.createDriverProfile(dto, dto.getUserId());
    }

    // ================= DRIVER views own profile =================
    @GetMapping("/me")
    @PreAuthorize("hasRole('DRIVER')")
    public DriverProfileResponseDTO myProfile(
            @AuthenticationPrincipal CustomUserDetails user) {

        return service.getByUserId(user.getId());
    }

    // ================= ADMIN + PASSENGER =================
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PASSENGER')")
    public List<DriverProfileResponseDTO> getAll() {
        return service.getAllDriverProfiles();
    }

    // ================= ADMIN delete =================
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        service.deleteDriverProfile(id);
    }
}
