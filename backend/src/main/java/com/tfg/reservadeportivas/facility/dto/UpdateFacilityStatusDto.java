package com.tfg.reservadeportivas.facility.dto;

import com.tfg.reservadeportivas.enums.StateFacility;
import jakarta.validation.constraints.NotNull;

public class UpdateFacilityStatusDto {

    @NotNull(message = "El estado no puede estar vacío")
    private StateFacility state;

    public UpdateFacilityStatusDto(StateFacility state) {
        this.state = state;
    }

    public UpdateFacilityStatusDto() {
    }

    public StateFacility getState() {
        return state;
    }

    public void setState(StateFacility state) {
        this.state = state;
    }
}
