package com.tfg.reservadeportivas.notification.repository;

import com.tfg.reservadeportivas.enums.NotificationContext;
import com.tfg.reservadeportivas.notification.entity.Notification;
import com.tfg.reservadeportivas.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserAndNotificationContextInAndReadFalse(
            User user,
            List<NotificationContext> contexts
    );

    Optional<Notification> findByUserAndId(User user, Long id);

}
