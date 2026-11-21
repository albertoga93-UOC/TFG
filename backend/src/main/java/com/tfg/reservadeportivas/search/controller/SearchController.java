package com.tfg.reservadeportivas.search.controller;

import com.tfg.reservadeportivas.availability.dto.AvailabilityResponseDto;
import com.tfg.reservadeportivas.enums.SportType;
import com.tfg.reservadeportivas.facility.dto.FacilitiesResponseDto;
import com.tfg.reservadeportivas.facility.dto.FacilityResponseDto;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.search.service.SearchService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    private final SearchService searchServicec;

    public SearchController(SearchService searchService) {
        this.searchServicec = searchService;
    }

    @GetMapping
    public ResponseEntity<Page<FacilitiesResponseDto>> getFacilities(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) SportType sportType,
            @PageableDefault(size = 10) Pageable pageable) {

        return ResponseEntity.ok(searchServicec.getFacilities(city, sportType, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacilityResponseDto> getFacility(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(searchServicec.getFacility(id));
    }

    @GetMapping("/{id}/availability")
    public ResponseEntity<AvailabilityResponseDto> getAvailability(@PathVariable Long id, @RequestParam LocalDate date){
        return ResponseEntity.status(HttpStatus.OK).body(searchServicec.getAvailability(id, date));
    }
}
