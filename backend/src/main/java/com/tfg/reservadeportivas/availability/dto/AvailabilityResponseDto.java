package com.tfg.reservadeportivas.availability.dto;

import java.time.LocalDate;
import java.util.List;

public class AvailabilityResponseDto {
    private LocalDate date;
    private List<AvailableSlotDto> availableSlot;

    public AvailabilityResponseDto(LocalDate date, List<AvailableSlotDto> availableSlot) {
        this.date = date;
        this.availableSlot = availableSlot;
    }

    public AvailabilityResponseDto() {
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<AvailableSlotDto> getAvailableSlot() {
        return availableSlot;
    }

    public void setAvailableSlot(List<AvailableSlotDto> availableSlot) {
        this.availableSlot = availableSlot;
    }
}
