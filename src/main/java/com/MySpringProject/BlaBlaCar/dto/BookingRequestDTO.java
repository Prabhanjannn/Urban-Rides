package com.MySpringProject.BlaBlaCar.dto;

public class BookingRequestDTO {

    private Long rideId;
    private Long passengerId;

    public BookingRequestDTO() {}

    public Long getRideId() {
        return rideId;
    }
 
    public void setRideId(Long rideId) {
        this.rideId = rideId;
    }
 
    public Long getPassengerId() {
        return passengerId;
    }
 
    public void setPassengerId(Long passengerId) {
        this.passengerId = passengerId;
    }
}
