package com.tfg.reservadeportivas.messaging.event;

import java.time.LocalDateTime;

public record BookingConfirmedEvent(
        Long bookingId,
        Long customerId,
        Long ownerId,
        String facilityName,
        LocalDateTime startBooking,
        LocalDateTime endBooking,
        LocalDateTime eventDate
) {
}
