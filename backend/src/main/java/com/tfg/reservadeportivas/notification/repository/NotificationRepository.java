package com.tfg.reservadeportivas.notification.repository;

import com.tfg.reservadeportivas.enums.NotificationContext;
import com.tfg.reservadeportivas.notification.entity.Notification;
import com.tfg.reservadeportivas.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserAndNotificationContext(
            User user,
            NotificationContext notificationContext
    );


    Optional<Notification> findByUserAndNotificationById(User user, Long id);

}
