package com.tfg.reservadeportivas.owner.dto;

import com.tfg.reservadeportivas.enums.BookingState;

import java.time.LocalDate;
import java.time.LocalTime;

public class OwnerBookingResponseDto {

    private Long id;

    private LocalDate date;

    private LocalTime startBooking;

    private LocalTime endBooking;

    private String state;

    private String userName;

    private String email;

    private String sportFacilityname;

    public OwnerBookingResponseDto(Long id, LocalDate date, LocalTime startBooking, LocalTime endBooking,
                                   String state, String userName, String email, String sportFacilityname) {
        this.id = id;
        this.date = date;
        this.startBooking = startBooking;
        this.endBooking = endBooking;
        this.state = state;
        this.userName = userName;
        this.email = email;
        this.sportFacilityname = sportFacilityname;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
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

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSportFacilityname() {
        return sportFacilityname;
    }

    public void setSportFacilityname(String sportFacilityname) {
        this.sportFacilityname = sportFacilityname;
    }
}
