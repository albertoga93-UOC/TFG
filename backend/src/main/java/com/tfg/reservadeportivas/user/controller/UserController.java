package com.tfg.reservadeportivas.user.controller;

import com.tfg.reservadeportivas.enums.NotificationContext;
import com.tfg.reservadeportivas.notification.dto.NotificationResponseDto;
import com.tfg.reservadeportivas.user.dto.UpdatePasswordRequestDto;
import com.tfg.reservadeportivas.user.dto.UserResponseDto;
import com.tfg.reservadeportivas.user.dto.UserUpdateRequestDto;
import com.tfg.reservadeportivas.user.entity.User;
import com.tfg.reservadeportivas.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/me")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'BOTH')")
    public ResponseEntity<UserResponseDto> getUser(@AuthenticationPrincipal User user){

        return ResponseEntity.status(HttpStatus.OK).body(userService.getUser(user.getEmail()));
    }

    @PatchMapping("/me")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'BOTH')")
    public ResponseEntity<Void> updateUser(@AuthenticationPrincipal User user, @Valid @RequestBody UserUpdateRequestDto dto){
        userService.updateUser(user.getEmail(), dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }


    @PatchMapping("/me/password")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'BOTH')")
    public ResponseEntity<Void> updatePassword (@AuthenticationPrincipal User user, @Valid @RequestBody UpdatePasswordRequestDto dto){
        userService.updatePassword(user.getEmail(), dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/notification")
    @PreAuthorize("hasAnyRole('CUSTOMER','BOTH')")
    public ResponseEntity<List<NotificationResponseDto>> getNotification(@AuthenticationPrincipal User user, @RequestParam NotificationContext context){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getNotification(user.getEmail(), context));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'BOTH')")
    public ResponseEntity<Void> readNotification(@AuthenticationPrincipal User user, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PatchMapping("/delete")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'BOTH')")
    public ResponseEntity<Void> delete(@AuthenticationPrincipal User user){
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
