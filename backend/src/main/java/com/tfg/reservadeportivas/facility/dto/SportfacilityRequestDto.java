package com.tfg.reservadeportivas.facility.dto;

import com.tfg.reservadeportivas.address.dto.AddressRequestDto;
import com.tfg.reservadeportivas.availability.dto.BlocktimeSlotRequestDto;
import com.tfg.reservadeportivas.availability.dto.TimeSlotRequestDto;
import com.tfg.reservadeportivas.enums.SportType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SportfacilityRequestDto {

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

    @NotNull(message = "El tiempo mínimo para el alquiler de la instalación es obligatorio")
    @Min(value = 1, message = "El tiempo debe ser mayor de 0")
    private Integer minDuration;

    @Valid
    @NotNull(message = "La dirección de la instalación es obligatoria")
    private AddressRequestDto address;

    @Valid
    @Size(max = 7, message = "El máximo de fotografías permitido son 7")
    private List<SportFacilityPhotoRequestDto> sportFacilityPhotos = new ArrayList<>();

    @Valid
    @NotEmpty(message = "El horario de apertura es obligatorio")
    private List<TimeSlotRequestDto> timeSlots = new ArrayList<>();

    @Valid
    private List<BlocktimeSlotRequestDto> blockTimeSlots = new ArrayList<>();

    public SportfacilityRequestDto(String name, String description, SportType sportType, Integer ability,
                                   BigDecimal pricePerHour, Integer minDuration, AddressRequestDto address,
                                   List<SportFacilityPhotoRequestDto> sportFacilityPhotos, List<TimeSlotRequestDto> timeSlots,
                                   List<BlocktimeSlotRequestDto> blockTimeSlots) {
        this.name = name;
        this.description = description;
        this.sportType = sportType;
        this.ability = ability;
        this.pricePerHour = pricePerHour;
        this.minDuration = minDuration;
        this.address = address;
        this.sportFacilityPhotos = sportFacilityPhotos;
        this.timeSlots = timeSlots;
        this.blockTimeSlots = blockTimeSlots;
    }

    public SportfacilityRequestDto() {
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

    public Integer getMinDuration() {
        return minDuration;
    }

    public void setMinDuration(Integer minDuration) {
        this.minDuration = minDuration;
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

    public List<TimeSlotRequestDto> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlotRequestDto> timeSlots) {
        this.timeSlots = timeSlots;
    }

    public List<BlocktimeSlotRequestDto> getBlockTimeSlots() {
        return blockTimeSlots;
    }

    public void setBlockTimeSlots(List<BlocktimeSlotRequestDto> blockTimeSlots) {
        this.blockTimeSlots = blockTimeSlots;
    }
}
