package com.tfg.reservadeportivas.auth.service;

import com.tfg.reservadeportivas.address.entity.Address;
import com.tfg.reservadeportivas.exception.exception.PasswordDismatchException;
import com.tfg.reservadeportivas.exception.exception.UserAlredyExitsException;
import com.tfg.reservadeportivas.geocoding.dto.GeocodingResponseDto;
import com.tfg.reservadeportivas.geocoding.service.GeocodingService;
import com.tfg.reservadeportivas.user.dto.UserRequestDto;
import com.tfg.reservadeportivas.user.entity.User;
import com.tfg.reservadeportivas.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final GeocodingService geocodingService;

    public AuthService(PasswordEncoder passwordEncoder, UserRepository userRepository, GeocodingService geocodingService) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.geocodingService = geocodingService;
    }

    public void register (UserRequestDto dto){

        if(userRepository.findByEmail(dto.getEmail()).isPresent()){
            throw new UserAlredyExitsException("El email ya se encuentra registrado.");
        }

        if(!dto.getPassword().equals(dto.getValidPassword())){
            throw new PasswordDismatchException("Las contraseñas no coinciden");
        }

        GeocodingResponseDto response = geocodingService.getCoordinates(
                dto.getAddress().getRoadType().getDescription(),
                dto.getAddress().getStreet(),
                dto.getAddress().getNumber(),
                dto.getAddress().getCity(),
                dto.getAddress().getPostalCode()
        );

        String encriptPassword = passwordEncoder.encode(dto.getPassword());

        Address address = new Address(
                dto.getAddress().getStreet(),
                dto.getAddress().getCity(),
                dto.getAddress().getPostalCode(),
                dto.getAddress().getNumber(),
                dto.getAddress().getRoadType(),
                Double.parseDouble(response.getLat()),
                Double.parseDouble(response.getLon())
        );

        User user = new User(
                dto.getEmail(),
                encriptPassword,
                dto.getName(),
                dto.getLastName(),
                dto.getPhone(),
                address
        );
        userRepository.save(user);
    }
}
