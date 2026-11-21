package com.tfg.reservadeportivas.facility.repository;

import com.tfg.reservadeportivas.enums.SportType;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SportFacilityRepository extends JpaRepository<SportFacility, Long> {

    Page<SportFacility> findAllByCityAndSportType(String city, SportType sportType, Pageable pageable);

    Page<SportFacility> findByCity(String city, Pageable pageable);

    Page<SportFacility> findBySportType(SportType sportType, Pageable pageable);

}
