package com.tfg.reservadeportivas.availability.dto;

import java.time.LocalTime;

public class AvailableSlotDto {

    private LocalTime startHour;
    private LocalTime endHour;

    public AvailableSlotDto(LocalTime startHour, LocalTime endHour) {
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public AvailableSlotDto() {
    }

    public LocalTime getStartHour() {
        return startHour;
    }

    public void setStartHour(LocalTime startHour) {
        this.startHour = startHour;
    }

    public LocalTime getEndHour() {
        return endHour;
    }

    public void setEndHour(LocalTime endHour) {
        this.endHour = endHour;
    }
}
