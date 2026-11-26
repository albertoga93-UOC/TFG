package com.tfg.reservadeportivas.payment.dto;

import com.tfg.reservadeportivas.enums.BookingState;
import com.tfg.reservadeportivas.enums.PayState;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class PaymentResponseDto {

    private LocalDate bookingDate;

    private LocalTime startHour;

    private LocalTime endHour;

    private BookingState bookingState;

    private String facilityName;

    private BigDecimal amount;

    private PayState payState;

    private LocalDateTime payDate;

    public PaymentResponseDto(LocalDate bookingDate, LocalTime startHour, LocalTime endHour, BookingState bookingState,
                              String facilityName, BigDecimal amount, PayState payState, LocalDateTime payDate) {
        this.bookingDate = bookingDate;
        this.startHour = startHour;
        this.endHour = endHour;
        this.bookingState = bookingState;
        this.facilityName = facilityName;
        this.amount = amount;
        this.payState = payState;
        this.payDate = payDate;
    }

    public PaymentResponseDto() {
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public LocalTime getStartHour() {
        return startHour;
    }

    public void setStartHour(LocalTime startHour) {
        this.startHour = startHour;
    }

    public LocalTime getEndHour() {
        return endHour;
    }

    public void setEndHour(LocalTime endHour) {
        this.endHour = endHour;
    }

    public BookingState getBookingState() {
        return bookingState;
    }

    public void setBookingState(BookingState bookingState) {
        this.bookingState = bookingState;
    }

    public String getFacilityName() {
        return facilityName;
    }

    public void setFacilityName(String facilityName) {
        this.facilityName = facilityName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public PayState getPayState() {
        return payState;
    }

    public void setPayState(PayState payState) {
        this.payState = payState;
    }

    public LocalDateTime getPayDate() {
        return payDate;
    }

    public void setPayDate(LocalDateTime payDate) {
        this.payDate = payDate;
    }
}
