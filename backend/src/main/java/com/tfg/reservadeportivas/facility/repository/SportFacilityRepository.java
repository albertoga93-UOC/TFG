package com.tfg.reservadeportivas.facility.repository;

import com.tfg.reservadeportivas.enums.SportType;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SportFacilityRepository extends JpaRepository<SportFacility, Long> {

    @Query(value = """
        SELECT sf.*
        FROM sport_facility sf
        JOIN address a ON a.id = sf.address_id
        WHERE unaccent(lower(a.city)) = unaccent(lower(:city))
        AND sf.sport_type = :sportType
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM sport_facility sf
        JOIN address a ON a.id = sf.address_id
        WHERE unaccent(lower(a.city)) = unaccent(lower(:city))
        AND sf.sport_type = :sportType
        """,
            nativeQuery = true)
    Page<SportFacility> findAllByCityAndSportType(
            @Param("city") String city,
            @Param("sportType") String sportType,
            Pageable pageable);


    @Query(value = """
        SELECT sf.*
        FROM sport_facility sf
        JOIN address a ON a.id = sf.address_id
        WHERE unaccent(lower(a.city)) = unaccent(lower(:city))
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM sport_facility sf
        JOIN address a ON a.id = sf.address_id
        WHERE unaccent(lower(a.city)) = unaccent(lower(:city))
        """,
            nativeQuery = true)
    Page<SportFacility> findByCity(
            @Param("city") String city,
            Pageable pageable);


    Page<SportFacility> findBySportType(SportType sportType, Pageable pageable);


}
