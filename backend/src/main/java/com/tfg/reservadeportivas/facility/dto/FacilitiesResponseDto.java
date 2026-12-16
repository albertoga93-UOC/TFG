package com.tfg.reservadeportivas.facility.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class FacilitiesResponseDto {

    private Long id;

    private String name;

    private String sportType;

    private int ability;

    private Double averageAssessment;

    private int numAssesment;

    private BigDecimal pricePerHour;

    private int minDuration;

    private String city;

    private List<SportFacilityPhotoResponseDto> sportFacilityPhotos = new ArrayList<>();

    public FacilitiesResponseDto() {
    }

    public FacilitiesResponseDto(Long id, String name, String sportType, int ability, Double averageAssessment, int numAssesment,
    BigDecimal pricePerHour, int minDuration, String city, List<SportFacilityPhotoResponseDto> sportFacilityPhotos) {
        this.id = id;
        this.name = name;
        this.sportType = sportType;
        this.ability = ability;
        this.pricePerHour = pricePerHour;
        this.minDuration = minDuration;
        this.city = city;
        this.sportFacilityPhotos = sportFacilityPhotos;
        this.averageAssessment = averageAssessment;
        this.numAssesment = numAssesment;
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

    public int getAbility() {
        return ability;
    }

    public void setAbility(int ability) {
        this.ability = ability;
    }

    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public int getMinDuration() {
        return minDuration;
    }

    public void setMinDuration(int minDuration) {
        this.minDuration = minDuration;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<SportFacilityPhotoResponseDto> getSportFacilityPhotos() {
        return sportFacilityPhotos;
    }

    public void setSportFacilityPhotos(List<SportFacilityPhotoResponseDto> sportFacilityPhotos) {
        this.sportFacilityPhotos = sportFacilityPhotos;
    }

    public Double getAverageAssessment() {
        return averageAssessment;
    }

    public void setAverageAssessment(Double averageAssessment) {
        this.averageAssessment = averageAssessment;
    }

    public int getNumAssesment() {
        return numAssesment;
    }

    public void setNumAssesment(int numAssesment) {
        this.numAssesment = numAssesment;
    }
}
