package com.tfg.reservadeportivas.owner.mapper;

import com.tfg.reservadeportivas.owner.dto.OwnerResponseDto;
import com.tfg.reservadeportivas.owner.entity.Owner;
import org.springframework.stereotype.Component;

@Component
public class OwnerMapper {

    public OwnerResponseDto ownerToDto(Owner owner){
        return new OwnerResponseDto(
                owner.getOwnerType().name(),
                owner.getNifOrCif(),
                owner.getBusinessName(),
                owner.getPhone()
        );
    }
}
