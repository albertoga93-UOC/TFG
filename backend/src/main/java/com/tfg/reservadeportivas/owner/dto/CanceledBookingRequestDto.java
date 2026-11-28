package com.tfg.reservadeportivas.owner.dto;

public class CanceledBookingRequestDto {
    private String message;

    public CanceledBookingRequestDto(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
