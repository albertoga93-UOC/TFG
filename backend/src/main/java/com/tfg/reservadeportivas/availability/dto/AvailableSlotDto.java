package com.tfg.reservadeportivas.availability.dto;

import java.time.LocalTime;

public class AvailableSlotDto {

    private LocalTime starHour;
    private LocalTime endHour;

    public AvailableSlotDto(LocalTime starHour, LocalTime endHour) {
        this.starHour = starHour;
        this.endHour = endHour;
    }

    public AvailableSlotDto() {
    }

    public LocalTime getStarHour() {
        return starHour;
    }

    public void setStarHour(LocalTime starHour) {
        this.starHour = starHour;
    }

    public LocalTime getEndHour() {
        return endHour;
    }

    public void setEndHour(LocalTime endHour) {
        this.endHour = endHour;
    }
}
