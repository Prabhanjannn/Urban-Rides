package com.MySpringProject.BlaBlaCar.repository;

import com.MySpringProject.BlaBlaCar.entity.Ride;
import com.MySpringProject.BlaBlaCar.entity.User; // <-- use BlaBlaCar User
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {

    // Get all rides for a specific driver
    List<Ride> findAllByDriver(User driver);
    List<Ride> findByDriverId(Long driverId);
    List<Ride> findTop5ByOrderByIdDesc();


}
