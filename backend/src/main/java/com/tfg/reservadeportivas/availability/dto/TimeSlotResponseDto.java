package com.tfg.reservadeportivas.availability.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class TimeSlotResponseDto {
    private DayOfWeek dayOfWeek;
    private LocalTime startHour;
    private LocalTime closeHour;

    public TimeSlotResponseDto(DayOfWeek dayOfWeek, LocalTime startHour, LocalTime closeHour) {
        this.dayOfWeek = dayOfWeek;
        this.startHour = startHour;
        this.closeHour = closeHour;
    }

    public TimeSlotResponseDto() {
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartHour() {
        return startHour;
    }

    public void setStartHour(LocalTime startHour) {
        this.startHour = startHour;
    }

    public LocalTime getCloseHour() {
        return closeHour;
    }

    public void setCloseHour(LocalTime closeHour) {
        this.closeHour = closeHour;
    }
}
