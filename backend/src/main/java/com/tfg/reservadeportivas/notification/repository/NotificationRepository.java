package com.tfg.reservadeportivas.notification.repository;

import com.tfg.reservadeportivas.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
