package com.tfg.reservadeportivas.assessment.repository;

import com.tfg.reservadeportivas.assessment.assessmentprojection.AssessmentsProjection;
import com.tfg.reservadeportivas.assessment.entity.Assessment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface AssessmentRepository extends JpaRepository<Assessment, Long> {
    Page<Assessment> findBySportFacility_IdOrderByDateDesc(
            Long facilityId, Pageable pageable);

    boolean existsByBookingId(Long bookingId);



    @Query("""
    SELECT
        a.sportFacility.id AS facilityId,
        AVG(a.point) AS averageAssessment,
        COUNT(a.id) AS numAssessment
    FROM Assessment a
    WHERE a.sportFacility.id = :facilityId
    GROUP BY a.sportFacility.id
""")
    Optional<AssessmentsProjection> findStatsByFacilityId(
            @Param("facilityId") Long facilityId
    );


    @Query("""
    SELECT
        a.sportFacility.id AS facilityId,
        AVG(a.point) AS averageAssessment,
        COUNT(a.id) AS numAssessment
    FROM Assessment a
    WHERE a.sportFacility.id IN :facilityIds
    GROUP BY a.sportFacility.id
""")
    List<AssessmentsProjection> findStatsByFacilityIds(
            @Param("facilityIds") Collection<Long> facilityIds
    );

}
