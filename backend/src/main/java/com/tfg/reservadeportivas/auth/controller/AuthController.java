package com.tfg.reservadeportivas.auth.controller;


import com.tfg.reservadeportivas.auth.dto.LoginRequestDto;
import com.tfg.reservadeportivas.auth.dto.LoginResponseDto;
import com.tfg.reservadeportivas.auth.service.AuthService;
import com.tfg.reservadeportivas.auth.service.JwtService;
import com.tfg.reservadeportivas.user.dto.UserRequestDto;
import com.tfg.reservadeportivas.user.entity.User;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final AuthService authService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService, AuthService authService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.authService = authService;
    }
    /*
    Endpoint para iniciar sesión de usuarios ya registrados
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login (@Valid @RequestBody LoginRequestDto dto){

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String token = jwtService.generateToken(user);

        LoginResponseDto response = new LoginResponseDto(
                token, user.getName(), user.getRol().name()
        );

        return ResponseEntity.ok(response);
    }
    /*
    Endpoint para el registro de un nuevo usuario
     */
    @PostMapping("/register")
    public ResponseEntity<Void> register (@Valid @RequestBody UserRequestDto dto){
        authService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
