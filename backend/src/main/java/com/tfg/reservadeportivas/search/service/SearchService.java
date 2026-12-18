package com.tfg.reservadeportivas.search.service;

import com.tfg.reservadeportivas.assessment.assessmentprojection.AssessmentsProjection;
import com.tfg.reservadeportivas.assessment.dto.AssessmentResponseDto;
import com.tfg.reservadeportivas.assessment.entity.Assessment;
import com.tfg.reservadeportivas.assessment.mapper.AssessmentMapper;
import com.tfg.reservadeportivas.assessment.repository.AssessmentRepository;
import com.tfg.reservadeportivas.availability.dto.AvailabilityResponseDto;
import com.tfg.reservadeportivas.availability.service.AvailabilityService;
import com.tfg.reservadeportivas.enums.SportType;
import com.tfg.reservadeportivas.enums.StateFacility;
import com.tfg.reservadeportivas.exception.exception.SportFacilityException;
import com.tfg.reservadeportivas.exception.exception.UserNotfoundException;
import com.tfg.reservadeportivas.facility.dto.FacilitiesResponseDto;
import com.tfg.reservadeportivas.facility.dto.FacilityResponseDto;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.facility.mapper.FacilityMapper;
import com.tfg.reservadeportivas.facility.repository.SportFacilityRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
            facilities = sportFacilityRepository.findAllByCityAndSportType(
                    city, sportType.name(), pageable);
        }

        // Filtrar instalaciones activas
        List<SportFacility> activeFacilities = facilities.getContent()
                .stream()
                .filter(facility -> facility.getStateFacility() == StateFacility.ASSET)
                .toList();

        List<Long> facilityIds = activeFacilities.stream()
                .map(SportFacility::getId)
                .toList();

        List<AssessmentsProjection> stats = facilityIds.isEmpty()
                ? List.of()
                : assessmentRepository.findStatsByFacilityIds(facilityIds);

        Map<Long, AssessmentsProjection> statsMap = stats.stream()
                .collect(Collectors.toMap(
                        AssessmentsProjection::getFacilityId,
                        stat -> stat
                ));

        List<FacilitiesResponseDto> content = activeFacilities.stream()
                .map(facility -> {

                    AssessmentsProjection stat = statsMap.get(facility.getId());

                    Double averageAssessment = stat != null
                            ? stat.getAverageAssessment()
                            : null;

                    Long numAssessment = stat != null
                            ? stat.getNumAssessment()
                            : 0L;

                    return facilityMapper.facilityToFacilitesDto(
                            facility,
                            averageAssessment,
                            numAssessment
                    );
                })
                .toList();

        return new PageImpl<>(content, pageable, facilities.getTotalElements());
    }

    @Transactional(readOnly = true)
    public FacilityResponseDto getFacility(Long id) {

        SportFacility sportFacility = sportFacilityRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotfoundException("Instalación no disponible"));

        Page<Assessment> assessments =
                assessmentRepository.findBySportFacility_IdOrderByDateDesc(
                        id, PageRequest.of(0, 5));

        AssessmentsProjection stats =
                assessmentRepository.findStatsByFacilityId(id).orElse(null);

        Double averageAssessment = stats != null
                ? stats.getAverageAssessment()
                : null;

        Long numAssessment = stats != null
                ? stats.getNumAssessment()
                : 0L;

        return facilityMapper.facilityToFacilityDto(
                sportFacility,
                assessments.getContent(),
                averageAssessment,
                numAssessment);
    }

    @Transactional(readOnly = true)
    public AvailabilityResponseDto getAvailability(Long id, LocalDate date){
        return availabilityService.getAvailability(id, date);
    }

    @Transactional(readOnly = true)
    public Page<AssessmentResponseDto> getAssessment(Long id, Pageable pageable){
        Page<Assessment> assessments =assessmentRepository.findBySportFacility_IdOrderByDateDesc(id, pageable);

        return assessments.map(assessmentMapper::assessmentToDto);
    }
}
