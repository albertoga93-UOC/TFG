package com.tfg.reservadeportivas.availability.repository;

import com.tfg.reservadeportivas.availability.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {
}
