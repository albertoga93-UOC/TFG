package com.tfg.reservadeportivas.facility.dto;

import com.tfg.reservadeportivas.address.dto.AddressResponseDto;
import com.tfg.reservadeportivas.assessment.dto.AssessmentResponseDto;
import com.tfg.reservadeportivas.assessment.entity.Assessment;
import com.tfg.reservadeportivas.availability.dto.TimeSlotResponseDto;
import com.tfg.reservadeportivas.facility.entity.SportFacilityPhoto;


import java.math.BigDecimal;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class FacilityResponseDto {

    private Long id;

    private String name;

    private String description;

    private String sportType;

    private int ability;

    private BigDecimal pricePerHour;

    private Double averageAssessment;

    private int numAssesment;

    private int minDuration;

    private String city;

    private Double latitude;

    private Double longitude;

    private List<AssessmentResponseDto> assessments;

    private List<SportFacilityPhotoResponseDto> sportFacilityPhotos = new ArrayList<>();

    private List<TimeSlotResponseDto> timeSlots;

    private AddressResponseDto address;



    public FacilityResponseDto(Long id, String name, String description, String sportType, Double averageAssessment, int numAssesment, int ability,
                               BigDecimal pricePerHour, int minDuration, String city, List<AssessmentResponseDto> assessments,
                               List<SportFacilityPhotoResponseDto> sportFacilityPhotos, List<TimeSlotResponseDto> timeSlot,
                               Double latitude, Double longitude, AddressResponseDto address) {
        this.name = name;
        this.description = description;
        this.sportType = sportType;
        this.ability = ability;
        this.pricePerHour = pricePerHour;
        this.minDuration = minDuration;
        this.city = city;
        this.assessments = assessments;
        this.sportFacilityPhotos = sportFacilityPhotos;
        this.timeSlots = timeSlot;
        this.id = id;
        this.averageAssessment = averageAssessment;
        this.numAssesment = numAssesment;
        this.latitude = latitude;
        this.longitude = longitude;
        this.address = address;
    }

    public FacilityResponseDto() {
    }

    public AddressResponseDto getAddress() {
        return address;
    }

    public void setAddress(AddressResponseDto address) {
        this.address = address;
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

    public List<AssessmentResponseDto> getAssessments() {
        return assessments;
    }

    public void setAssessments(List<AssessmentResponseDto> assessments) {
        this.assessments = assessments;
    }

    public List<SportFacilityPhotoResponseDto> getSportFacilityPhotos() {
        return sportFacilityPhotos;
    }

    public void setSportFacilityPhotos(List<SportFacilityPhotoResponseDto> sportFacilityPhotos) {
        this.sportFacilityPhotos = sportFacilityPhotos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<TimeSlotResponseDto> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlotResponseDto> timeSlots) {
        this.timeSlots = timeSlots;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
}
