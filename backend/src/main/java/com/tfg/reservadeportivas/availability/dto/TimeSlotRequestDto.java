package com.tfg.reservadeportivas.availability.dto;



import jakarta.validation.constraints.NotNull;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class TimeSlotRequestDto {

    @NotNull(message = "El día es necesario")
    private DayOfWeek weekDay;

    @NotNull(message = "La hora en la que empieza el alquiler de las instalaciones es obligatoria")
    private LocalTime startHour;

    @NotNull(message = "La hora en la que termina el alquiler de las instalaciones es obligatoria")
    private LocalTime endHour;

    public TimeSlotRequestDto(DayOfWeek weekDay, LocalTime startHour, LocalTime endHour) {
        this.weekDay = weekDay;
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public TimeSlotRequestDto() {
    }

    public DayOfWeek getWeekDay() {
        return weekDay;
    }

    public void setWeekDay(DayOfWeek weekDay) {
        this.weekDay = weekDay;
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
