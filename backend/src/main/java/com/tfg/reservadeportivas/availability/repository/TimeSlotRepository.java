package com.tfg.reservadeportivas.availability.repository;

import com.tfg.reservadeportivas.availability.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findBySportFacility_IdAndWeekDay(Long id, DayOfWeek dayOfWeek);
}
