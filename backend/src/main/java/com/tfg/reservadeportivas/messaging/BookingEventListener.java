package com.tfg.reservadeportivas.messaging;

import com.tfg.reservadeportivas.messaging.event.BookingCanceledEvent;
import com.tfg.reservadeportivas.messaging.event.BookingConfirmedEvent;
import com.tfg.reservadeportivas.messaging.producer.BookingEventProducer;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;

@Component
public class BookingEventListener {

    private final BookingEventProducer producer;

    public BookingEventListener(BookingEventProducer producer) {
        this.producer = producer;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handle(BookingConfirmedEvent event) {
        producer.publishBookingConfirmed(event);
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleCanceled(BookingCanceledEvent event) {
        producer.publishBookingCanceled(event);
    }
}