package com.tfg.reservadeportivas.facility.dto;

import com.tfg.reservadeportivas.address.dto.AddressRequestDto;
import com.tfg.reservadeportivas.enums.SportType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class UpdateFacilitySportRequestDto {
    @NotBlank(message = "El nombre de la instalación es obligatorio")
    private String name;

    private String description;

    @NotNull(message = "El tipo de instalación es obligatorio")
    private SportType sportType;

    @NotNull(message = "La capacidad de la instalación es obligatoria")
    @Min(value = 1,message = "La capcacidad debe ser mayor de 0")
    private Integer ability;

    @NotNull(message = "El precio de la instalación es obligatorio")
    private BigDecimal pricePerHour;

    @Valid
    @NotNull(message = "La dirección de la instalación es obligatoria")
    private AddressRequestDto address;

    @Valid
    @Size(max = 7, message = "El máximo de fotografías permitido son 7")
    private List<SportFacilityPhotoRequestDto> sportFacilityPhotos = new ArrayList<>();

    public UpdateFacilitySportRequestDto(String name, String description, SportType sportType, Integer ability,
                                         BigDecimal pricePerHour, AddressRequestDto address,
                                         List<SportFacilityPhotoRequestDto> sportFacilityPhotos) {
        this.name = name;
        this.description = description;
        this.sportType = sportType;
        this.ability = ability;
        this.pricePerHour = pricePerHour;
        this.address = address;
        this.sportFacilityPhotos = sportFacilityPhotos;
    }

    public UpdateFacilitySportRequestDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public SportType getSportType() {
        return sportType;
    }

    public void setSportType(SportType sportType) {
        this.sportType = sportType;
    }

    public Integer getAbility() {
        return ability;
    }

    public void setAbility(Integer ability) {
        this.ability = ability;
    }

    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public AddressRequestDto getAddress() {
        return address;
    }

    public void setAddress(AddressRequestDto address) {
        this.address = address;
    }

    public List<SportFacilityPhotoRequestDto> getSportFacilityPhotos() {
        return sportFacilityPhotos;
    }

    public void setSportFacilityPhotos(List<SportFacilityPhotoRequestDto> sportFacilityPhotos) {
        this.sportFacilityPhotos = sportFacilityPhotos;
    }
}
