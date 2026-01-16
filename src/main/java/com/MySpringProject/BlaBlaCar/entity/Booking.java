package com.MySpringProject.BlaBlaCar.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import com.MySpringProject.BlaBlaCar.enums.BookingStatus;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BookingStatus status = BookingStatus.PENDING;

    @ManyToOne
    @JoinColumn(name = "ride_id")
    @JsonIgnoreProperties({"bookings"})
    private Ride ride;

    @ManyToOne
    @JoinColumn(name = "passenger_id")
    @JsonIgnoreProperties({"ridesAsDriver", "bookings"})
    private User passenger;

    // Constructors
    public Booking() {}

    public Booking(Ride ride, User passenger) {
        this.ride = ride;
        this.passenger = passenger;
        this.status = BookingStatus.PENDING;
    }

    // Getters
    public Long getId() { return id; }
    public BookingStatus getStatus() { return status; }
    public Ride getRide() { return ride; }
    public User getPassenger() { return passenger; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setStatus(BookingStatus status) { this.status = status; }
    public void setRide(Ride ride) { this.ride = ride; }
    public void setPassenger(User passenger) { this.passenger = passenger; }
}
