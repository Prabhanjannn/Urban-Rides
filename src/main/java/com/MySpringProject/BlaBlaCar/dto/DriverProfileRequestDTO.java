package com.MySpringProject.BlaBlaCar.dto;

public class DriverProfileRequestDTO {

    private Long userId; // ✅ REQUIRED FOR ADMIN
    private String licenseNumber;
    private String carDetails;
    private String phoneNumber;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public String getCarDetails() { return carDetails; }
    public void setCarDetails(String carDetails) { this.carDetails = carDetails; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}

