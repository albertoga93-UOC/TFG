package com.tfg.reservadeportivas.booking.controller;

import com.tfg.reservadeportivas.booking.dto.BookingRequestDto;
import com.tfg.reservadeportivas.booking.service.BookiengService;
import com.tfg.reservadeportivas.user.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookiengService bookiengService;

    public BookingController(BookiengService bookiengService) {
        this.bookiengService = bookiengService;
    }

    @PreAuthorize("hasAnyRole('CUSTOMER', 'BOTH')")
    @PostMapping("/{facilityId}")
    public ResponseEntity<Long> createBooking(@AuthenticationPrincipal User user, @PathVariable Long facilityId, @RequestBody BookingRequestDto dto){
        Long id = bookiengService.createBooking(user.getId(), facilityId, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }
}
