package com.tfg.reservadeportivas.messaging.producer;

import com.tfg.reservadeportivas.messaging.event.BookingCanceledEvent;
import com.tfg.reservadeportivas.messaging.event.BookingConfirmedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class BookingEventProducer {

    private static final String CONFIRMED_TOPIC = "booking-events";
    private static final String CANCELED_TOPIC = "booking-canceled-events";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public BookingEventProducer(
            KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishBookingConfirmed(BookingConfirmedEvent event) {
        kafkaTemplate.send(CONFIRMED_TOPIC, event.bookingId().toString(), event);
    }

    public void publishBookingCanceled(BookingCanceledEvent event) {
        kafkaTemplate.send(CANCELED_TOPIC, event.bookingId().toString(), event);
    }
}
