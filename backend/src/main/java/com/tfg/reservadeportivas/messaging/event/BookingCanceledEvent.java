package com.tfg.reservadeportivas.messaging.event;

import com.tfg.reservadeportivas.enums.CanceledBy;

import java.time.LocalDateTime;

public record BookingCanceledEvent(
        Long bookingId,
        Long customerId,
        Long ownerId,
        String facilityName,
        LocalDateTime startBooking,
        LocalDateTime endBooking,
        LocalDateTime eventDate,
        String message,
        CanceledBy canceledBy
) {
}
