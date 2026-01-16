package com.MySpringProject.BlaBlaCar.dto;

public class RecentActivityDTO {

    private String message;
    private String time;

    // ✅ REQUIRED constructor
    public RecentActivityDTO(String message, String time) {
        this.message = message;
        this.time = time;
    }

    // ✅ No-args constructor (optional but good practice)
    public RecentActivityDTO() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
