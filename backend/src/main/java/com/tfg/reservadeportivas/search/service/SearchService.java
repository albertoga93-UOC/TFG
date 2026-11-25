package com.tfg.reservadeportivas.search.service;

import com.tfg.reservadeportivas.assessment.dto.AssessmentResponseDto;
import com.tfg.reservadeportivas.assessment.entity.Assessment;
import com.tfg.reservadeportivas.assessment.mapper.AssessmentMapper;
import com.tfg.reservadeportivas.assessment.repository.AssessmentRepository;
import com.tfg.reservadeportivas.availability.dto.AvailabilityResponseDto;
import com.tfg.reservadeportivas.availability.service.AvailabilityService;
import com.tfg.reservadeportivas.enums.SportType;
import com.tfg.reservadeportivas.exception.exception.SportFacilityException;
import com.tfg.reservadeportivas.exception.exception.UserNotfoundException;
import com.tfg.reservadeportivas.facility.dto.FacilitiesResponseDto;
import com.tfg.reservadeportivas.facility.dto.FacilityResponseDto;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.facility.mapper.FacilityMapper;
import com.tfg.reservadeportivas.facility.repository.SportFacilityRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class SearchService {
    private final SportFacilityRepository sportFacilityRepository;
    private final FacilityMapper facilityMapper;
    private final AvailabilityService availabilityService;
    private final AssessmentRepository assessmentRepository;
    private final AssessmentMapper assessmentMapper;

    public SearchService(SportFacilityRepository sportFacilityRepository, FacilityMapper facilityMapper,
                         AvailabilityService availabilityService, AssessmentRepository assessmentRepository,
                         AssessmentMapper assessmentMapper) {
        this.sportFacilityRepository = sportFacilityRepository;
        this.facilityMapper = facilityMapper;
        this.availabilityService = availabilityService;
        this.assessmentRepository = assessmentRepository;
        this.assessmentMapper = assessmentMapper;
    }

    @Transactional(readOnly = true)
    public Page<FacilitiesResponseDto> getFacilities(
            String city,
            SportType sportType,
            Pageable pageable) {

        boolean hasCity = city != null && !city.isBlank();

        Page<SportFacility> facilities;

        if (!hasCity && sportType == null) {
            facilities = sportFacilityRepository.findAll(pageable);

        } else if (hasCity && sportType == null) {
            facilities = sportFacilityRepository.findByCity(city, pageable);

        } else if (!hasCity) {
            facilities = sportFacilityRepository.findBySportType(sportType, pageable);

        } else {
            facilities = sportFacilityRepository.findAllByCityAndSportType(city, sportType.name(), pageable);
        }

        return facilities.map(facilityMapper::facilityToFacilitesDto);
    }

    @Transactional(readOnly = true)
    public FacilityResponseDto getFacility(Long id){
        SportFacility sportFacility = sportFacilityRepository.findById(id).orElseThrow(() ->
                new UserNotfoundException("Instalación no disponible"));

        Page<Assessment> assessments = assessmentRepository.findBySportFacility_IdOrderByDateDesc(id, PageRequest.of(0, 5));

        return facilityMapper.facilityToFacilityDto(sportFacility, assessments.getContent());
    }

    @Transactional(readOnly = true)
    public AvailabilityResponseDto getAvailability(Long id, LocalDate date){
        return availabilityService.getAvailability(id, date);
    }

    public Page<AssessmentResponseDto> getAssessment(Long id, Pageable pageable){
        Page<Assessment> assessments =assessmentRepository.findBySportFacility_IdOrderByDateDesc(id, pageable);

        return assessments.map(assessmentMapper::assessmentToDto);
    }
}
