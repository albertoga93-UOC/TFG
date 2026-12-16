package com.tfg.reservadeportivas.notification.service;

import com.tfg.reservadeportivas.enums.NotificationContext;
import com.tfg.reservadeportivas.enums.NotificationType;
import com.tfg.reservadeportivas.notification.entity.Notification;
import com.tfg.reservadeportivas.notification.repository.NotificationRepository;
import com.tfg.reservadeportivas.user.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Transactional
    public void createNotification(User user, NotificationType type,
                                   String message, NotificationContext context, Long bookingId) {

        Notification notification = new Notification(
                type,
                message,
                false,
                user,
                context,
                bookingId
        );

        notificationRepository.save(notification);
    }
}