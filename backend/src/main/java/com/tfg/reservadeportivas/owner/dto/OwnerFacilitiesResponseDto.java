package com.tfg.reservadeportivas.owner.dto;


public class OwnerFacilitiesResponseDto {

    private Long id;

    private String name;

    private String sportType;

    private String city;

    private String sportFacilityPhotos;

    public OwnerFacilitiesResponseDto(Long id, String name, String sportType, String city, String sportFacilityPhotos) {
        this.id = id;
        this.name = name;
        this.sportType = sportType;
        this.city = city;
        this.sportFacilityPhotos = sportFacilityPhotos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSportType() {
        return sportType;
    }

    public void setSportType(String sportType) {
        this.sportType = sportType;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getSportFacilityPhotos() {
        return sportFacilityPhotos;
    }

    public void setSportFacilityPhotos(String sportFacilityPhotos) {
        this.sportFacilityPhotos = sportFacilityPhotos;
    }
}
