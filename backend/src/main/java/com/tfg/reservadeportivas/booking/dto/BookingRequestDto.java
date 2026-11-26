package com.tfg.reservadeportivas.booking.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class BookingRequestDto {

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDateTime startBooking;

    @NotNull(message = "La fecha de finalización es obligatoria")
    private LocalDateTime endBooking;

    public BookingRequestDto(LocalDateTime startBooking, LocalDateTime endBooking) {
        this.startBooking = startBooking;
        this.endBooking = endBooking;
    }

    public BookingRequestDto() {
    }

    public LocalDateTime getStartBooking() {
        return startBooking;
    }

    public void setStartBooking(LocalDateTime startBooking) {
        this.startBooking = startBooking;
    }

    public LocalDateTime getEndBooking() {
        return endBooking;
    }

    public void setEndBooking(LocalDateTime endBooking) {
        this.endBooking = endBooking;
    }
}
