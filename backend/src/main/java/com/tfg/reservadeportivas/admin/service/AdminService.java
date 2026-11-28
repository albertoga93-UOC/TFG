package com.tfg.reservadeportivas.admin.service;

import com.tfg.reservadeportivas.admin.dto.FacilitiesAdmindResponseDto;
import com.tfg.reservadeportivas.admin.dto.FacilityToAdminResponseDto;
import com.tfg.reservadeportivas.admin.dto.UsersToAdminResponseDto;
import com.tfg.reservadeportivas.enums.Rol;
import com.tfg.reservadeportivas.enums.StateFacility;
import com.tfg.reservadeportivas.enums.UserState;
import com.tfg.reservadeportivas.exception.exception.InvalidOperationException;
import com.tfg.reservadeportivas.exception.exception.SportFacilityException;
import com.tfg.reservadeportivas.exception.exception.UserNotfoundException;

import com.tfg.reservadeportivas.facility.dto.FacilityResponseDto;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.facility.mapper.FacilityMapper;
import com.tfg.reservadeportivas.facility.repository.SportFacilityRepository;
import com.tfg.reservadeportivas.user.dto.UserResponseDto;
import com.tfg.reservadeportivas.user.entity.User;
import com.tfg.reservadeportivas.user.mapper.UserMapper;
import com.tfg.reservadeportivas.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class AdminService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final SportFacilityRepository sportFacilityRepository;
    private final FacilityMapper facilityMapper;

    public AdminService(UserRepository userRepository, UserMapper userMapper, SportFacilityRepository sportFacilityRepository,
                        FacilityMapper facilityMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.sportFacilityRepository = sportFacilityRepository;
        this.facilityMapper = facilityMapper;
    }

    @Transactional(readOnly = true)
    public Page<UsersToAdminResponseDto> getAllUser(Long userId, Pageable pageable){
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        if(user.getRol() != Rol.ADMIN){
            throw new InvalidOperationException("No tienes permiso para realizar esta operación");
        }

        Page<User> users = userRepository.findAll(pageable);

        return users.map(userMapper::usersResponseDto);
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUser(Long adminUserId, Long userId){
        User admind = userRepository.findById(adminUserId).orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        if(admind.getRol() != Rol.ADMIN){
            throw new InvalidOperationException("No tienes permiso para realizar esta operación");
        }

        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotfoundException("El usuario seleccionado no ha sido encontrado"));

        return userMapper.userToDto(user);
    }

    @Transactional
    public void deactivateUser(Long adminId, Long userId) {

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new UserNotfoundException("Administrador no encontrado"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("El usuario seleccionado no ha sido encontrado"));

        if (admin.getRol() != Rol.ADMIN) {
            throw new InvalidOperationException("No tienes permiso para realizar esta operación");
        }

        if (user.getRol() == Rol.ADMIN) {
            throw new InvalidOperationException("No puedes suspender a otro administrador");
        }

        if (user.getUserState() == UserState.SUSPENDED) {
            throw new InvalidOperationException("El usuario ya está suspendido");
        }

        user.setUserState(UserState.SUSPENDED);
        user.setEnabled(false);
    }

    @Transactional
    public void reactivateUser(Long adminId, Long userId) {

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new UserNotfoundException("Administrador no encontrado"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("El usuario seleccionado no ha sido encontrado"));

        if (admin.getRol() != Rol.ADMIN) {
            throw new InvalidOperationException("No tienes permiso para realizar esta operación");
        }

        if (user.getUserState() == UserState.ASSET) {
            throw new InvalidOperationException("El usuario ya está activado");
        }

        if (user.getUserState() == UserState.DELETED) {
            throw new InvalidOperationException("No puedes reactivar una cuenta eliminada");
        }

        user.setUserState(UserState.ASSET);
        user.setEnabled(true);
    }

    @Transactional(readOnly = true)
    public Page<FacilitiesAdmindResponseDto> getfacilities(Long adminId, Pageable pageable){
        User user = userRepository.findById(adminId).orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        if(user.getRol() != Rol.ADMIN){
            throw new InvalidOperationException("No tienes permiso para realizar esta operación");
        }

        Page<SportFacility> facilities = sportFacilityRepository.findAll(pageable);

        return facilities.map(facilityMapper::facilitiesToAdminToDto);
    }

    @Transactional(readOnly = true)
    public FacilityToAdminResponseDto getFacility(Long adminId, Long facilityId){
        User user = userRepository.findById(adminId).orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        if(user.getRol() != Rol.ADMIN){
            throw new InvalidOperationException("No tienes permiso para realizar esta operación");
        }

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId).orElseThrow(() -> new SportFacilityException("Instalación no encontrada"));

        return facilityMapper.facilityToAdminDto(sportFacility);
    }

    @Transactional
    public void deactivateFacility(Long adminId, Long facilityId){
        User admin = userRepository.findById(adminId).orElseThrow(() -> new UserNotfoundException("Administrador no encontrado"));

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId).orElseThrow(() -> new UserNotfoundException("La instalación seleccionada no ha sido encontrado"));

        if (admin.getRol() != Rol.ADMIN) {
            throw new InvalidOperationException("No tienes permiso para realizar esta operación");
        }

        if (sportFacility.getStateFacility() == StateFacility.SUSPENDED) {
            throw new InvalidOperationException("La instalación ya está suspendido");
        }

        sportFacility.setStateFacility(StateFacility.SUSPENDED);
    }

    @Transactional
    public void reactivateFacility(Long adminId, Long facilityId){
        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new UserNotfoundException("Administrador no encontrado"));

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new UserNotfoundException("La instalación seleccionada no ha sido encontrado"));

        if (admin.getRol() != Rol.ADMIN) {
            throw new InvalidOperationException("No tienes permiso para realizar esta operación");
        }

        if (sportFacility.getStateFacility() == StateFacility.ASSET) {
            throw new InvalidOperationException("La instalación ya está abilitada");
        }

        sportFacility.setStateFacility(StateFacility.ASSET);
    }
}