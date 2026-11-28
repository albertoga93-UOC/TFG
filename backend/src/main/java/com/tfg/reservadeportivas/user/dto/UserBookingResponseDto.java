package com.tfg.reservadeportivas.user.dto;

import com.tfg.reservadeportivas.enums.BookingState;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.time.LocalTime;

public class UserBookingResponseDto {

    private Long id;

    private LocalDate bookingDate;

    private LocalTime startBooking;

    private LocalTime endBooking;

    private BigDecimal price;

    private String state;

    private String sportFacilityName;

    private String sportfacilitPhoto;

    private String sportType;

    private boolean assessed;

    public UserBookingResponseDto(Long id, LocalDate bookingDate, LocalTime startBooking, LocalTime endBooking,
                                  BigDecimal price, String state, String sportFacilityName, String sportfacilitPhoto,
                                  String sportType, boolean assessed) {
        this.id = id;
        this.bookingDate = bookingDate;
        this.startBooking = startBooking;
        this.endBooking = endBooking;
        this.price = price;
        this.state = state;
        this.sportFacilityName = sportFacilityName;
        this.sportfacilitPhoto = sportfacilitPhoto;
        this.sportType = sportType;
        this.assessed = assessed;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public LocalTime getStartBooking() {
        return startBooking;
    }

    public void setStartBooking(LocalTime startBooking) {
        this.startBooking = startBooking;
    }

    public LocalTime getEndBooking() {
        return endBooking;
    }

    public void setEndBooking(LocalTime endBooking) {
        this.endBooking = endBooking;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getSportFacilityName() {
        return sportFacilityName;
    }

    public void setSportFacilityName(String sportFacilityName) {
        this.sportFacilityName = sportFacilityName;
    }

    public String getSportfacilitPhoto() {
        return sportfacilitPhoto;
    }

    public void setSportfacilitPhoto(String sportfacilitPhoto) {
        this.sportfacilitPhoto = sportfacilitPhoto;
    }

    public String getSportType() {
        return sportType;
    }

    public void setSportType(String sportType) {
        this.sportType = sportType;
    }

    public boolean isAssessed() {
        return assessed;
    }

    public void setAssessed(boolean assessed) {
        this.assessed = assessed;
    }
}
