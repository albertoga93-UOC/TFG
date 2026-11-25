package com.tfg.reservadeportivas.user.service;

import com.tfg.reservadeportivas.address.dto.AddressUpdateRequestDto;
import com.tfg.reservadeportivas.enums.NotificationContext;
import com.tfg.reservadeportivas.enums.OwneType;
import com.tfg.reservadeportivas.enums.UserState;
import com.tfg.reservadeportivas.exception.exception.*;
import com.tfg.reservadeportivas.geocoding.dto.GeocodingResponseDto;
import com.tfg.reservadeportivas.geocoding.service.GeocodingService;
import com.tfg.reservadeportivas.notification.NotificationMapper;
import com.tfg.reservadeportivas.notification.dto.NotificationResponseDto;
import com.tfg.reservadeportivas.notification.entity.Notification;
import com.tfg.reservadeportivas.notification.repository.NotificationRepository;
import com.tfg.reservadeportivas.owner.dto.OwnerUpdateRequestDto;
import com.tfg.reservadeportivas.owner.entity.Owner;
import com.tfg.reservadeportivas.owner.repository.OwnerRepository;
import com.tfg.reservadeportivas.user.dto.UpdatePasswordRequestDto;
import com.tfg.reservadeportivas.user.dto.UserResponseDto;
import com.tfg.reservadeportivas.user.dto.UserUpdateRequestDto;
import com.tfg.reservadeportivas.user.entity.User;
import com.tfg.reservadeportivas.user.mapper.UserMapper;
import com.tfg.reservadeportivas.user.repository.UserRepository;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final GeocodingService geocodingService;
    private final OwnerRepository ownerRepository;
    private final PasswordEncoder passwordEncoder;
    private final NotificationMapper notificationMapper;
    private final NotificationRepository notificationRepository;

    public UserService(UserRepository userRepository, UserMapper userMapper, GeocodingService geocodingService,
                       OwnerRepository ownerRepository, PasswordEncoder passwordEncoder, NotificationMapper notificationMapper,
                       NotificationRepository notificationRepository) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.geocodingService = geocodingService;
        this.ownerRepository = ownerRepository;
        this.passwordEncoder = passwordEncoder;
        this.notificationMapper = notificationMapper;
        this.notificationRepository = notificationRepository;
    }
    @Transactional
    public UserResponseDto getUser(String email){

        User user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        return userMapper.userToDto(user);
    }

    @Transactional
    public void updateUser(String email, UserUpdateRequestDto dto) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        updatePersonalData(user, dto);

        if(dto.getAddress() != null){
            updateAddress(user, dto.getAddress());
        }

        if (dto.getOwner() != null) {
            if (user.getOwner() != null) {
                updateExistingOwner(user.getOwner(), dto.getOwner());
            } else {
                createOwner(user, dto.getOwner());
            }
        }

    }

    @Transactional
    public void updatePassword(String email, UpdatePasswordRequestDto dto){
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        if(!dto.getPassword().equals(dto.getValidPassword())){
            throw new PasswordDismatchException("La contraseña no coinciden");
        }
        if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPassword())) {
            throw new PasswordDismatchException("La contraseña actual no es correcta");
        }

        String passwordEncoderTochanig = passwordEncoder.encode(dto.getPassword());

        user.setPassword(passwordEncoderTochanig);
    }

    @Transactional(readOnly = true)
    public List<NotificationResponseDto> getNotification(String email, NotificationContext context) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        List<Notification> notifications =
                notificationRepository.findByUserAndNotificationContext(user, context);

        return notifications.stream()
                .map(notificationMapper::notificationToDto)
                .toList();
    }

    @Transactional
    public void readNotification(User user, Long id) {

        User userToRepository = userRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        Notification notification = notificationRepository
                .findByUserAndId(userToRepository, id)
                .orElseThrow(() -> new NotificationException("Notificación no encontrada"));

        notification.setRead(true);
    }

    @Transactional
    public void delete(User user){
        User userToDelete = userRepository.findByEmail(user.getEmail()).orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        userToDelete.setEnabled(false);
        userToDelete.setTerminationDate(LocalDate.now());
        userToDelete.setUserState(UserState.DELETED);
    }





    /*
    Metodos para la separacion de responsabilidades
     */

    private void updatePersonalData(User user, UserUpdateRequestDto dto){
        if (dto.getEmail() != null) {

            if (userRepository.existsByEmailAndIdNot(dto.getEmail(), user.getId())) {
                throw new UserAlreadyExitsException("El email ya se encuentra registrado.");
            }

            user.setEmail(dto.getEmail());
        }

        if (dto.getName() != null) {
            user.setName(dto.getName());
        }

        if (dto.getLastname() != null) {
            user.setLastName(dto.getLastname());
        }

        if (dto.getPhone() != null) {
            user.setPhone(dto.getPhone());
        }
    }

    private void updateAddress(User user, AddressUpdateRequestDto dto) {

        if (dto.getCity() != null) {
            user.getAddress().setCity(dto.getCity());
        }

        if (dto.getNumber() != null) {
            user.getAddress().setNumber(dto.getNumber());
        }

        if (dto.getPostalCode() != null) {
            user.getAddress().setPostalCode(dto.getPostalCode());
        }

        if (dto.getRoadType() != null) {
            user.getAddress().setRoadType(dto.getRoadType());
        }

        if (dto.getStreet() != null) {
            user.getAddress().setStreet(dto.getStreet());
        }

        GeocodingResponseDto response = geocodingService.getCoordinates(
                user.getAddress().getRoadType().getDescription(),
                user.getAddress().getStreet(),
                user.getAddress().getNumber(),
                user.getAddress().getCity(),
                user.getAddress().getPostalCode()
        );

        if (response == null || response.getLat() == null || response.getLon() == null) {
            throw new IllegalStateException("No se han podido obtener las coordenadas de la dirección");
        }

        user.getAddress().setLatitude(Double.parseDouble(response.getLat()));
        user.getAddress().setLongitude(Double.parseDouble(response.getLon()));
    }

    private void updateExistingOwner(Owner owner, OwnerUpdateRequestDto dto) {

        if (dto.getOwnerType() != null) {
            owner.setOwnerType(dto.getOwnerType());
        }

        if (dto.getNifOrCif() != null) {
            owner.setNifOrCif(dto.getNifOrCif());
        }

        if (dto.getBusinessName() != null) {
            owner.setBusinessName(dto.getBusinessName());
        }

        if (dto.getPhone() != null) {
            owner.setPhone(dto.getPhone());
        }

        if (dto.getEmail() != null) {
            owner.setEmail(dto.getEmail());
        }

        if (dto.getIban() != null) {
            owner.setIban(dto.getIban());
        }

        if (dto.getNameIban() != null) {
            owner.setNameIban(dto.getNameIban());
        }

        if (owner.getOwnerType() == OwneType.COMPANY &&
                (owner.getBusinessName() == null || owner.getBusinessName().isBlank())) {

            throw new OwnerException(
                    "El nombre de la empresa es obligatorio para los propietarios de tipo EMPRESA."
            );
        }
    }

    private void createOwner(User user, OwnerUpdateRequestDto dto) {

        // Comprobar los campos obligatorios.
        if (dto.getOwnerType() == null ||
                dto.getNifOrCif() == null || dto.getNifOrCif().isBlank() ||
                dto.getPhone() == null || dto.getPhone().isBlank() ||
                dto.getIban() == null || dto.getIban().isBlank() ||
                dto.getNameIban() == null || dto.getNameIban().isBlank()) {

            throw new OwnerException(
                    "Para crear un propietario debes proporcionar todos los datos obligatorios."
            );
        }

        // Comprobar el nombre comercial cuando sea una empresa.
        if (dto.getOwnerType() == OwneType.COMPANY &&
                (dto.getBusinessName() == null || dto.getBusinessName().isBlank())) {

            throw new OwnerException(
                    "El nombre de la empresa es obligatorio para los propietarios de tipo EMPRESA."
            );
        }

        Owner owner = new Owner(
                dto.getOwnerType(),
                dto.getNifOrCif(),
                dto.getBusinessName(),
                dto.getPhone(),
                dto.getEmail(),
                dto.getIban(),
                dto.getNameIban(),
                user
        );

        // Mantener ambos lados de la relación.
        user.setOwner(owner);

        ownerRepository.save(owner);
    }


}
