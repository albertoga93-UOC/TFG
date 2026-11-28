package com.tfg.reservadeportivas.owner.controller;

import com.tfg.reservadeportivas.owner.dto.OwnerBookingResponseDto;
import com.tfg.reservadeportivas.owner.dto.CanceledBookingRequestDto;
import com.tfg.reservadeportivas.owner.dto.OwnerFacilitiesResponseDto;
import com.tfg.reservadeportivas.owner.service.OwnerService;
import com.tfg.reservadeportivas.user.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owner")
public class OwnerController {

    private final OwnerService ownerService;

    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @PreAuthorize("hasRole('BOTH')")
    @GetMapping
    public ResponseEntity<List<OwnerFacilitiesResponseDto>> getFacilities(@AuthenticationPrincipal User user){
        List<OwnerFacilitiesResponseDto> facilities = ownerService.getfacilities(user.getOwner().getId());
        return ResponseEntity.ok(facilities);
    }

    @PreAuthorize("hasRole('BOTH')")
    @GetMapping("/booking")
    public ResponseEntity<List<OwnerBookingResponseDto>> getBooking(@AuthenticationPrincipal User user){

        List<OwnerBookingResponseDto> bokkings = ownerService.getBooking(user.getOwner().getId());
        return ResponseEntity.ok(bokkings);
    }

    @PreAuthorize("hasRole('BOTH')")
    @PatchMapping("/{bookingId}")
    public ResponseEntity<Void> cancelbookink (@AuthenticationPrincipal User user, @PathVariable Long bookingId,
                                               @RequestBody CanceledBookingRequestDto dto){
        ownerService.cancelBooking(user.getOwner().getId(), bookingId, dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }


}
