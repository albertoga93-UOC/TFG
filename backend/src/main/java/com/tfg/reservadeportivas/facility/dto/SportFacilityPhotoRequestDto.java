package com.tfg.reservadeportivas.facility.dto;

import jakarta.validation.constraints.NotBlank;

public class SportFacilityPhotoRequestDto {
    @NotBlank(message = "La url de la fotografía es obligatoria")
    private String url;

    public SportFacilityPhotoRequestDto(String url) {
        this.url = url;
    }

    public SportFacilityPhotoRequestDto() {
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
