package com.tfg.reservadeportivas.admin.controller;

import com.tfg.reservadeportivas.admin.dto.FacilitiesAdmindResponseDto;
import com.tfg.reservadeportivas.admin.dto.FacilityToAdminResponseDto;
import com.tfg.reservadeportivas.admin.dto.UsersToAdminResponseDto;
import com.tfg.reservadeportivas.admin.service.AdminService;


import com.tfg.reservadeportivas.user.dto.UserResponseDto;
import com.tfg.reservadeportivas.user.entity.User;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users")
    public ResponseEntity<Page<UsersToAdminResponseDto>> getAllUser(@AuthenticationPrincipal User user, @PageableDefault(size = 10) Pageable pageable){
        return ResponseEntity.ok(adminService.getAllUser(user.getId(), pageable));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<UserResponseDto> getUser(@AuthenticationPrincipal User user, @PathVariable Long userId){
        return ResponseEntity.ok(adminService.getUser(user.getId(), userId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("user/{userId}/deactivate")
    public ResponseEntity<Void> deactivateUser(@AuthenticationPrincipal User user, @PathVariable Long userId){
        adminService.deactivateUser(user.getId(), userId);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("user/{userId}/reactivate")
    public ResponseEntity<Void> reactivateUser(@AuthenticationPrincipal User user, @PathVariable Long userId){
        adminService.reactivateUser(user.getId(), userId);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/facilities")
    public ResponseEntity<Page<FacilitiesAdmindResponseDto>> getFacilities(@AuthenticationPrincipal User user, @PageableDefault(size = 10) Pageable pageable){
        return ResponseEntity.ok(adminService.getfacilities(user.getId(), pageable));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/facilities/{facilityId}")
    public ResponseEntity<FacilityToAdminResponseDto> getFacility(@AuthenticationPrincipal User user, @PathVariable Long facilityId){
        return ResponseEntity.ok(adminService.getFacility(user.getId(),facilityId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/facilities/{facilityId}/deactivate")
    public ResponseEntity<Void> deactivateFacility(@AuthenticationPrincipal User user, @PathVariable Long facilityId){
        adminService.deactivateFacility(user.getId(), facilityId);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/facilities/{facilityId}/activate")
    public ResponseEntity<Void> reactivateFacility(@AuthenticationPrincipal User user, @PathVariable Long facilityId){
        adminService.reactivateFacility(user.getId(), facilityId);
        return ResponseEntity.ok().build();
    }



}
