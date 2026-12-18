
package com.tfg.reservadeportivas.availability.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class BlockTimeSlotResponseDto {

    private Long id;
    private LocalDate date;
    private LocalTime startHour;
    private LocalTime endHour;
    private String cause;

    public BlockTimeSlotResponseDto(Long id, LocalDate date, LocalTime startHour,
                                    LocalTime endHour, String cause) {
        this.id = id;
        this.date = date;
        this.startHour = startHour;
        this.endHour = endHour;
        this.cause = cause;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartHour() {
        return startHour;
    }

    public LocalTime getEndHour() {
        return endHour;
    }

    public String getCause() {
        return cause;
    }
}

