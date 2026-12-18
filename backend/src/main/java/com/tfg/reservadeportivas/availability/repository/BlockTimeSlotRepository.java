package com.tfg.reservadeportivas.availability.repository;

import com.tfg.reservadeportivas.availability.entity.BlockTimeSlot;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BlockTimeSlotRepository extends JpaRepository <BlockTimeSlot, Long>{

    List<BlockTimeSlot> findBySportFacility_IdAndDate(Long id, LocalDate date);

    Optional<BlockTimeSlot> findByIdAndSportFacilityId(Long blockId, Long facilityId);

    List<BlockTimeSlot> findBySportFacility_Id(Long facilityId);

}
