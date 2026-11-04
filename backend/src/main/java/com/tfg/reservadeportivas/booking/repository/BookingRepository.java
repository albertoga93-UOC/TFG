package com.tfg.reservadeportivas.booking.repository;

import com.tfg.reservadeportivas.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
