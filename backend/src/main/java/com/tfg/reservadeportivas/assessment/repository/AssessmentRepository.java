package com.tfg.reservadeportivas.assessment.repository;

import com.tfg.reservadeportivas.assessment.entity.Assessment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssessmentRepository extends JpaRepository<Assessment, Long> {
    Page<Assessment> findBySportFacility_IdOrderByDateDesc(
            Long facilityId, Pageable pageable);

    boolean existsByBookingId(Long bookingId);

}
