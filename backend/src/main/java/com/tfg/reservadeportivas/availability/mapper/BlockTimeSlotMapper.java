
package com.tfg.reservadeportivas.availability.mapper;

import com.tfg.reservadeportivas.availability.dto.BlockTimeSlotResponseDto;
import com.tfg.reservadeportivas.availability.entity.BlockTimeSlot;
import org.springframework.stereotype.Component;

@Component
public class BlockTimeSlotMapper {

    public BlockTimeSlotResponseDto blockTimeSlotToDto(BlockTimeSlot block) {
        return new BlockTimeSlotResponseDto(
                block.getId(),
                block.getDate(),
                block.getStartHour(),
                block.getEndHour(),
                block.getCause()
        );
    }
}

