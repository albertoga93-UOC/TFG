package com.tfg.reservadeportivas.messaging.consumer;

import com.tfg.reservadeportivas.messaging.event.BookingConfirmedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BookingEventConsumer {

    @KafkaListener(
            topics = "booking-events",
            groupId = "reserva-me-group"
    )
    public void consumeBookingConfirmed(BookingConfirmedEvent event) {

        System.out.println("Evento de reserva confirmada recibido:");
        System.out.println("Reserva: " + event.bookingId());
        System.out.println("Cliente: " + event.customerId());
        System.out.println("Propietario: " + event.ownerId());
        System.out.println("Instalación: " + event.facilityName());
    }
}
