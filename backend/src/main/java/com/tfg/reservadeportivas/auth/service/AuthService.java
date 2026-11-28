package com.tfg.reservadeportivas.auth.service;

import com.tfg.reservadeportivas.address.entity.Address;
import com.tfg.reservadeportivas.auth.dto.ForgotPasswordRequestDto;
import com.tfg.reservadeportivas.auth.dto.ResetPasswordRequestDto;
import com.tfg.reservadeportivas.email.emailservice.EmailService;
import com.tfg.reservadeportivas.enums.OwneType;
import com.tfg.reservadeportivas.enums.UserState;
import com.tfg.reservadeportivas.exception.exception.OwnerException;
import com.tfg.reservadeportivas.exception.exception.PasswordDismatchException;
import com.tfg.reservadeportivas.exception.exception.UserAlreadyExitsException;
import com.tfg.reservadeportivas.geocoding.dto.GeocodingResponseDto;
import com.tfg.reservadeportivas.geocoding.service.GeocodingService;
import com.tfg.reservadeportivas.owner.entity.Owner;
import com.tfg.reservadeportivas.owner.repository.OwnerRepository;
import com.tfg.reservadeportivas.passwordreset.entity.PasswordResetToken;
import com.tfg.reservadeportivas.passwordreset.service.PasswordResetService;
import com.tfg.reservadeportivas.user.dto.UserRequestDto;
import com.tfg.reservadeportivas.user.entity.User;
import com.tfg.reservadeportivas.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final PasswordResetService passwordResetService;
    private final UserRepository userRepository;
    private final GeocodingService geocodingService;
    private final EmailService emailService;
    private final OwnerRepository ownerRepository;

    public AuthService(PasswordEncoder passwordEncoder, UserRepository userRepository, GeocodingService geocodingService,
                       PasswordResetService passwordResetService, EmailService emailService, OwnerRepository ownerRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.geocodingService = geocodingService;
        this.passwordResetService = passwordResetService;
        this.emailService = emailService;
        this.ownerRepository = ownerRepository;
    }

    @Transactional
    public void register(UserRequestDto dto) {

        Optional<User> existingUser = userRepository.findByEmail(dto.getEmail());

        if (existingUser.isPresent() &&
                existingUser.get().getUserState() != UserState.DELETED) {
            throw new UserAlreadyExitsException("El email ya se encuentra registrado.");
        }

        if (!dto.getPassword().equals(dto.getValidPassword())) {
            throw new PasswordDismatchException("Las contraseñas no coinciden");
        }

        if (dto.getOwner() != null) {
            if (dto.getOwner().getOwnerType() == OwneType.COMPANY &&
                    (dto.getOwner().getBusinessName() == null ||
                            dto.getOwner().getBusinessName().isBlank())) {

                throw new OwnerException(
                        "El nombre del negocio es obligatorio para propietarios de tipo empresa"
                );
            }
        }

        GeocodingResponseDto response = geocodingService.getCoordinates(
                dto.getAddress().getRoadType().getDescription(),
                dto.getAddress().getStreet(),
                dto.getAddress().getNumber(),
                dto.getAddress().getCity(),
                dto.getAddress().getPostalCode()
        );

        String encryptedPassword = passwordEncoder.encode(dto.getPassword());

        Address address = new Address(
                dto.getAddress().getStreet(),
                dto.getAddress().getCity(),
                dto.getAddress().getPostalCode(),
                dto.getAddress().getNumber(),
                dto.getAddress().getRoadType(),
                Double.parseDouble(response.getLat()),
                Double.parseDouble(response.getLon())
        );

        if (existingUser.isPresent()) {

            User user = existingUser.get();

            user.setName(dto.getName());
            user.setLastName(dto.getLastName());
            user.setPhone(dto.getPhone());
            user.setPassword(encryptedPassword);

            Address oldAddress = user.getAddress();
            oldAddress.setStreet(address.getStreet());
            oldAddress.setCity(address.getCity());
            oldAddress.setPostalCode(address.getPostalCode());
            oldAddress.setNumber(address.getNumber());
            oldAddress.setRoadType(address.getRoadType());
            oldAddress.setLatitude(address.getLatitude());
            oldAddress.setLongitude(address.getLongitude());

            user.setUserState(UserState.ASSET);
            user.setEnabled(true);
            user.setTerminationDate(null);

            if (dto.getOwner() != null) {

                Owner owner = user.getOwner();

                if (owner == null) {
                    owner = new Owner(
                            dto.getOwner().getOwnerType(),
                            dto.getOwner().getNifOrCif(),
                            dto.getOwner().getBusinessName(),
                            dto.getOwner().getPhone(),
                            dto.getOwner().getEmail(),
                            dto.getOwner().getIban(),
                            dto.getOwner().getNameIban(),
                            user
                    );

                    user.setOwner(owner);
                    ownerRepository.save(owner);

                } else {
                    owner.setOwnerType(dto.getOwner().getOwnerType());
                    owner.setNifOrCif(dto.getOwner().getNifOrCif());
                    owner.setBusinessName(dto.getOwner().getBusinessName());
                    owner.setPhone(dto.getOwner().getPhone());
                    owner.setEmail(dto.getOwner().getEmail());
                    owner.setIban(dto.getOwner().getIban());
                    owner.setNameIban(dto.getOwner().getNameIban());
                }
            }

            return;
        }

        User user = new User(
                dto.getEmail(),
                encryptedPassword,
                dto.getName(),
                dto.getLastName(),
                dto.getPhone(),
                address
        );

        userRepository.save(user);

        if (dto.getOwner() != null) {

            Owner owner = new Owner(
                    dto.getOwner().getOwnerType(),
                    dto.getOwner().getNifOrCif(),
                    dto.getOwner().getBusinessName(),
                    dto.getOwner().getPhone(),
                    dto.getOwner().getEmail(),
                    dto.getOwner().getIban(),
                    dto.getOwner().getNameIban(),
                    user
            );

            user.setOwner(owner);
            ownerRepository.save(owner);
        }
    }

    public void forgotPassword(ForgotPasswordRequestDto dto){

        Optional<User> user = userRepository.findByEmail(dto.getEmail());

        if(user.isEmpty()){
            return;
        }

        User userentity = user.get();

        String token = passwordResetService.createPasswordResetToken(userentity);

        emailService.sendPasswordResetEmail(
                userentity.getEmail(),
                token
        );
    }

    @Transactional
    public String resetPassord(ResetPasswordRequestDto dto){

        String password = dto.getPassword();
        String validPassword = dto.getValidPassword();
        PasswordResetToken token = passwordResetService.isValidtoken(dto.getToken());
        User user = token.getUser();

        if(!password.equals(validPassword)){
            throw new PasswordDismatchException("Las contraseñas no coinciden");
        }

        if(passwordEncoder.matches(password, user.getPassword())){
           throw new PasswordDismatchException("La nueva contraseña no puede ser igual a la anterior");
        }

        user.setPassword(passwordEncoder.encode(password));
        userRepository.save(user);

        token.setUsedAt(LocalDateTime.now());

        passwordResetService.updateToken(token);

        return "Contraseña actualizada";
    }
}
