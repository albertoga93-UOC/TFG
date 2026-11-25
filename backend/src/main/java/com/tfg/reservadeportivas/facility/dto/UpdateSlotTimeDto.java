package com.tfg.reservadeportivas.facility.dto;

import com.tfg.reservadeportivas.availability.dto.TimeSlotRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

import java.util.List;

public class UpdateSlotTimeDto {

    @Min(value = 1, message = "El minimo de duración debe ser mayor de 0")
    private Integer minDuration;

    @Valid
    private List<TimeSlotRequestDto> timeSlot;

    public UpdateSlotTimeDto(Integer minDuration, List<TimeSlotRequestDto> timeSlot) {
        this.minDuration = minDuration;
        this.timeSlot = timeSlot;
    }

    public UpdateSlotTimeDto() {
    }

    public List<TimeSlotRequestDto> getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(List<TimeSlotRequestDto> timeSlot) {
        this.timeSlot = timeSlot;
    }

    public Integer getMinDuration() {
        return minDuration;
    }

    public void setMinDuration(Integer minDuration) {
        this.minDuration = minDuration;
    }
}
