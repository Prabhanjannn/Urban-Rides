package com.MySpringProject.BlaBlaCar.repository;

import com.MySpringProject.BlaBlaCar.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Check duplicate booking
    boolean existsByRideIdAndPassengerId(Long rideId, Long passengerId);

    // Fetch full bookings for passenger
    List<Booking> findByPassengerId(Long passengerId);
    List<Booking> findTop5ByOrderByIdDesc();
    List<Booking> findByRideId(Long rideId);

    

    // ✅ Fetch only ride IDs booked by passenger
    @Query("""
        SELECT b.ride.id
        FROM Booking b
        WHERE b.passenger.id = :passengerId
    """)
    List<Long> findRideIdsByPassengerId(@Param("passengerId") Long passengerId);
}
