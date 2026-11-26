package com.tfg.reservadeportivas.payment.controller;

import com.tfg.reservadeportivas.payment.dto.PaymentRequestDto;
import com.tfg.reservadeportivas.payment.dto.PaymentResponseDto;
import com.tfg.reservadeportivas.payment.service.PayService;
import com.tfg.reservadeportivas.user.entity.User;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pay")
public class PayController {

    private final PayService payService;

    public PayController(PayService payService) {
        this.payService = payService;
    }

    @PreAuthorize("hasAnyRole('BOTH', 'CUSTOMER')")
    @PostMapping("/{bookingId}")
    public ResponseEntity<PaymentResponseDto> payBooking(@AuthenticationPrincipal User user, @PathVariable Long bookingId,@Valid @RequestBody PaymentRequestDto dto){
        return ResponseEntity.ok(payService.payBooking(user.getId(), bookingId, dto));
    }
}
