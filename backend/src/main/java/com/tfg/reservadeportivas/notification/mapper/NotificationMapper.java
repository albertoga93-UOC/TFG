package com.tfg.reservadeportivas.notification.mapper;

import com.tfg.reservadeportivas.notification.dto.NotificationResponseDto;
import com.tfg.reservadeportivas.notification.entity.Notification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public NotificationResponseDto notificationToDto(Notification notification) {
        return new NotificationResponseDto(
                notification.getId(),
                notification.getType().name(),
                notification.getMessage(),
                notification.getNotificationContext().name(),
                notification.isRead(),
                notification.getCreationDate(),
                notification.getBookingId()
        );
    }
}
