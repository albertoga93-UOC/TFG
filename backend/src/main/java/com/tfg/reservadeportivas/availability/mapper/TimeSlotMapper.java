package com.tfg.reservadeportivas.availability.mapper;

import com.tfg.reservadeportivas.availability.dto.TimeSlotResponseDto;
import com.tfg.reservadeportivas.availability.entity.TimeSlot;
import org.springframework.stereotype.Component;

@Component
public class TimeSlotMapper {

    public TimeSlotResponseDto timeSlotYoDto(TimeSlot timeSlot){

        return new TimeSlotResponseDto(
                timeSlot.getWeekDay(),
                timeSlot.getStartHour(),
                timeSlot.getEndtHour());
    }
}
