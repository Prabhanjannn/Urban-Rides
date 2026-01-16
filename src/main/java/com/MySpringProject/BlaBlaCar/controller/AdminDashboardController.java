package com.MySpringProject.BlaBlaCar.controller;

import com.MySpringProject.BlaBlaCar.dto.RecentActivityDTO;
import com.MySpringProject.BlaBlaCar.service.AdminDashboardService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminDashboardController {

    private final AdminDashboardService service;

    public AdminDashboardController(AdminDashboardService service) {
        this.service = service;
    }

    @GetMapping("/recent-activity")
    @PreAuthorize("hasRole('ADMIN')")
    public List<RecentActivityDTO> recentActivity() {
        return service.getRecentActivity();
    }
}
