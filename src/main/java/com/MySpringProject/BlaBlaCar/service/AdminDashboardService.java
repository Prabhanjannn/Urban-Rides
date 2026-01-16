package com.MySpringProject.BlaBlaCar.service;

import com.MySpringProject.BlaBlaCar.dto.RecentActivityDTO;
import com.MySpringProject.BlaBlaCar.repository.BookingRepository;
import com.MySpringProject.BlaBlaCar.repository.RideRepository;
import com.MySpringProject.BlaBlaCar.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDashboardService {

    private final BookingRepository bookingRepo;
    private final RideRepository rideRepo;
    private final UserRepository userRepo;

    public AdminDashboardService(
            BookingRepository bookingRepo,
            RideRepository rideRepo,
            UserRepository userRepo
    ) {
        this.bookingRepo = bookingRepo;
        this.rideRepo = rideRepo;
        this.userRepo = userRepo;
    }

    public List<RecentActivityDTO> getRecentActivity() {
        List<RecentActivityDTO> activity = new ArrayList<>();

        bookingRepo.findTop5ByOrderByIdDesc()
                .forEach(b ->
                        activity.add(
                                new RecentActivityDTO(
                                        b.getPassenger().getName() +
                                                " booked Ride #" + b.getRide().getId(),
                                        "Recently"
                                )
                        )
                );

        rideRepo.findTop5ByOrderByIdDesc()
                .forEach(r ->
                        activity.add(
                                new RecentActivityDTO(
                                        "Driver " + r.getDriver().getName() +
                                                " created a ride",
                                        "Recently"
                                )
                        )
                );

        userRepo.findTop5ByOrderByIdDesc()
                .forEach(u ->
                        activity.add(
                                new RecentActivityDTO(
                                        "New user " + u.getName() + " registered",
                                        "Recently"
                                )
                        )
                );

        return activity;
    }
}
