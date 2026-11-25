package com.tfg.reservadeportivas.availability.dto;


import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public class BlocktimeSlotRequestDto {

    @NotNull(message = "La fecha de bloqueo es obligatoria")
    private LocalDate date;

    @NotNull(message = "La hora inicial de bloqueo es obligatoria")
    private LocalTime startHour;

    @NotNull(message = "La hora final de bloqueo es obligatoria")
    private LocalTime endHour;

    private String cause;

    public BlocktimeSlotRequestDto(LocalDate date, LocalTime startHour, LocalTime endHour, String cause) {
        this.date = date;
        this.startHour = startHour;
        this.endHour = endHour;
        this.cause = cause;
    }

    public BlocktimeSlotRequestDto() {
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStartHour() {
        return startHour;
    }

    public void setStartHour(LocalTime startHour) {
        this.startHour = startHour;
    }

    public String getCause() {
        return cause;
    }

    public void setCause(String cause) {
        this.cause = cause;
    }

    public LocalTime getEndHour() {
        return endHour;
    }

    public void setEndHour(LocalTime endHour) {
        this.endHour = endHour;
    }
}
