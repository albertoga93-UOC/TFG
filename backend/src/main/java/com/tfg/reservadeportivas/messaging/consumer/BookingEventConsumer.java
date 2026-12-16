package com.tfg.reservadeportivas.messaging.consumer;

import com.tfg.reservadeportivas.enums.CanceledBy;
import com.tfg.reservadeportivas.enums.NotificationContext;
import com.tfg.reservadeportivas.enums.NotificationType;
import com.tfg.reservadeportivas.messaging.event.BookingCanceledEvent;
import com.tfg.reservadeportivas.messaging.event.BookingConfirmedEvent;
import com.tfg.reservadeportivas.notification.service.NotificationService;
import com.tfg.reservadeportivas.user.entity.User;
import com.tfg.reservadeportivas.user.repository.UserRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class BookingEventConsumer {

    private final NotificationService notificationService;
    private final UserRepository userRepository;

    public BookingEventConsumer(NotificationService notificationService,
                                UserRepository userRepository) {
        this.notificationService = notificationService;
        this.userRepository = userRepository;
    }

    @KafkaListener(
            topics = "booking-events",
            groupId = "sportspot-group"
    )
    @Transactional
    public void consumeBookingConfirmed(BookingConfirmedEvent event) {

        User customer = userRepository.findById(event.customerId())
                .orElseThrow(() -> new RuntimeException(
                        "No se ha encontrado el cliente: " + event.customerId()));

        User owner = userRepository.findById(event.ownerId())
                .orElseThrow(() -> new RuntimeException(
                        "No se ha encontrado el propietario: " + event.ownerId()));

        String customerMessage = "Tu reserva en " + event.facilityName()
                + " ha sido confirmada.";

        String ownerMessage = "Se ha confirmado una nueva reserva en "
                + event.facilityName();

        notificationService.createNotification(
                customer,
                NotificationType.CONFIRMED_RESERVATION,
                customerMessage,
                NotificationContext.CUSTOMER,
                event.bookingId()
        );

        notificationService.createNotification(
                owner,
                NotificationType.NEW_RESERVATION,
                ownerMessage,
                NotificationContext.OWNER,
                event.ownerId()
        );

        System.out.println("Notificaciones creadas para la reserva: "
                + event.bookingId());
    }

    @KafkaListener(
            topics = "booking-canceled-events",
            groupId = "sportspot-group")
    @Transactional
    public void consumeBookingcanceled(BookingCanceledEvent event){
        System.out.println(">>> HA LLEGADO UN EVENTO DE CANCELACIÓN <<<");
        System.out.println("Cancelado por: " + event.canceledBy());
        System.out.println("ID cliente: " + event.customerId());
        System.out.println("ID propietario: " + event.ownerId());
        if (event.canceledBy() == CanceledBy.OWNER) {

            User customer = userRepository.findById(event.customerId())
                    .orElseThrow(() -> new RuntimeException(
                            "No se ha encontrado el cliente: " + event.customerId()));

            String message = "El propietario ha cancelado tu reserva en "
                    + event.facilityName() + ".";

            if (event.message() != null && !event.message().isBlank()) {
                message += " Motivo: " + event.message();
            }

            System.out.println(">>> CREANDO NOTIFICACIÓN PARA EL CLIENTE <<<");

            notificationService.createNotification(
                    customer,
                    NotificationType.CANCELLED_RESERVATION,
                    message,
                    NotificationContext.CUSTOMER,
                    event.bookingId()
            );

        } else if (event.canceledBy() == CanceledBy.CUSTOMER) {

            User owner = userRepository.findById(event.ownerId())
                    .orElseThrow(() -> new RuntimeException(
                            "No se ha encontrado el propietario: " + event.ownerId()));

            String message = "Un cliente ha cancelado su reserva en "
                    + event.facilityName() + ".";

            if (event.message() != null && !event.message().isBlank()) {
                message += " Motivo: " + event.message();
            }
            System.out.println(">>> CREANDO NOTIFICACIÓN PARA EL PROPIETARIO <<<");


            notificationService.createNotification(
                    owner,
                    NotificationType.CANCELLED_RESERVATION,
                    message,
                    NotificationContext.OWNER,
                    event.bookingId()
            );
        }

        System.out.println("Notificación de cancelación creada para la reserva: "
                + event.bookingId());
    }
}