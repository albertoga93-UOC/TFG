package com.tfg.reservadeportivas.facility.controller;

import com.tfg.reservadeportivas.availability.dto.BlockTimeSlotResponseDto;
import com.tfg.reservadeportivas.availability.dto.BlocktimeSlotRequestDto;
import com.tfg.reservadeportivas.availability.entity.BlockTimeSlot;
import com.tfg.reservadeportivas.facility.dto.SportfacilityRequestDto;
import com.tfg.reservadeportivas.facility.dto.UpdateFacilitySportRequestDto;
import com.tfg.reservadeportivas.facility.dto.UpdateFacilityStatusDto;
import com.tfg.reservadeportivas.facility.dto.UpdateSlotTimeDto;
import com.tfg.reservadeportivas.facility.service.SportFacilityService;
import com.tfg.reservadeportivas.user.entity.User;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/facility")
public class SportFacilityController {
    private final SportFacilityService sportFacilityService;


    public SportFacilityController(SportFacilityService sportFacilityService) {
        this.sportFacilityService = sportFacilityService;
    }

    @PreAuthorize("hasAnyRole('BOTH')")
    @PostMapping
    public ResponseEntity<Void> createSportFacility(@AuthenticationPrincipal User user, @Valid @RequestPart("data") SportfacilityRequestDto dto,
                                                    @RequestPart(value = "photo", required = false) List<MultipartFile> photos){
        sportFacilityService.createSportFacility(user.getId(), dto, photos);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PreAuthorize("hasAnyRole('BOTH')")
    @PatchMapping("/{id}")
    public ResponseEntity<Void> updateFacility(@AuthenticationPrincipal User user, @PathVariable Long id, @Valid @RequestPart("data") UpdateFacilitySportRequestDto dto,
                                               @RequestPart(value = "photo", required = false)List<MultipartFile> photos){
        sportFacilityService.updateFacility(user.getId(), id, dto, photos);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize("hasAnyRole('BOTH')")
    @PatchMapping("/{id}/availability")
    public ResponseEntity<Void> updateAvailability(@AuthenticationPrincipal User user, @PathVariable Long id,
                                                   @Valid @RequestBody UpdateSlotTimeDto dto){
        sportFacilityService.updateAvailability(user.getId(), id, dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize("hasAnyRole('BOTH')")
    @PostMapping("/{id}/block-slot")
    public ResponseEntity<Void> createBlockSlot(@AuthenticationPrincipal User user, @PathVariable Long id,
                                                @Valid @RequestBody BlocktimeSlotRequestDto dto){
        sportFacilityService.createBlockSlot(user.getId(), id, dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize("hasAnyRole('BOTH')")
    @DeleteMapping("/{id}/block-slots/{blockId}")
    public ResponseEntity<Void> deleteBlockSlot(@AuthenticationPrincipal User user, @PathVariable Long id,
                                                @PathVariable Long blockId ){
        sportFacilityService.deleteBlockSlot(user.getId(), id, blockId);
        return ResponseEntity.status(HttpStatus.OK).build();

    }

    @PreAuthorize("hasAnyRole('BOTH')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(@AuthenticationPrincipal User user, @PathVariable Long id,
                                             @Valid @RequestBody UpdateFacilityStatusDto dto){
        sportFacilityService.updateStatus(user.getId(), id, dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize("hasAnyRole('BOTH')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFacility(@AuthenticationPrincipal User user, @PathVariable Long id){
        sportFacilityService.deleteFacility(user.getId(), id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize("hasAnyRole('BOTH')")
    @GetMapping("/{id}/block-slots")
    public ResponseEntity<List<BlockTimeSlotResponseDto>> getBlockSlots(@AuthenticationPrincipal User user, @PathVariable Long id) {
        return ResponseEntity.ok(sportFacilityService.getBlockSlots(user.getId(), id)
        );
    }
}
