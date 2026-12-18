package com.tfg.reservadeportivas.facility.service;

import com.tfg.reservadeportivas.address.dto.AddressRequestDto;
import com.tfg.reservadeportivas.address.entity.Address;
import com.tfg.reservadeportivas.availability.dto.BlockTimeSlotResponseDto;
import com.tfg.reservadeportivas.availability.dto.BlocktimeSlotRequestDto;
import com.tfg.reservadeportivas.availability.dto.TimeSlotRequestDto;
import com.tfg.reservadeportivas.availability.entity.BlockTimeSlot;
import com.tfg.reservadeportivas.availability.entity.TimeSlot;
import com.tfg.reservadeportivas.availability.mapper.BlockTimeSlotMapper;
import com.tfg.reservadeportivas.availability.repository.BlockTimeSlotRepository;
import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.booking.repository.BookingRepository;
import com.tfg.reservadeportivas.cloudinary.dto.CloudinaryResponseDto;
import com.tfg.reservadeportivas.cloudinary.service.CloudinaryService;
import com.tfg.reservadeportivas.enums.BookingState;
import com.tfg.reservadeportivas.enums.StateFacility;
import com.tfg.reservadeportivas.exception.exception.*;
import com.tfg.reservadeportivas.facility.dto.*;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.facility.entity.SportFacilityPhoto;
import com.tfg.reservadeportivas.facility.repository.SportFacilityRepository;
import com.tfg.reservadeportivas.geocoding.dto.GeocodingResponseDto;
import com.tfg.reservadeportivas.geocoding.service.GeocodingService;
import com.tfg.reservadeportivas.owner.entity.Owner;
import com.tfg.reservadeportivas.user.entity.User;
import com.tfg.reservadeportivas.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Service
public class SportFacilityService {

    private final UserRepository userRepository;
    private final GeocodingService geocodingService;
    private final SportFacilityRepository sportFacilityRepository;
    private final BookingRepository bookingRepository;
    private final BlockTimeSlotRepository blockTimeSlotRepository;
    private final CloudinaryService cloudinaryService;
    private final BlockTimeSlotMapper blockTimeSlotMapper;

    public SportFacilityService(UserRepository userRepository, GeocodingService geocodingService,
                                SportFacilityRepository sportFacilityRepository, BookingRepository bookingRepository,
                                BlockTimeSlotRepository blockTimeSlotRepository, CloudinaryService cloudinaryService,
                                BlockTimeSlotMapper blockTimeSlotMapper) {
        this.userRepository = userRepository;
        this.geocodingService = geocodingService;
        this.sportFacilityRepository = sportFacilityRepository;
        this.bookingRepository = bookingRepository;
        this.blockTimeSlotRepository = blockTimeSlotRepository;
        this.cloudinaryService = cloudinaryService;
        this.blockTimeSlotMapper = blockTimeSlotMapper;
    }


    @Transactional
    public void createSportFacility(Long id, SportfacilityRequestDto dto, List<MultipartFile> photos){

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        Owner owner = user.getOwner();

        if(owner == null){
            throw new OwnerNotFoundException("Propietario no encontrado");
        }

        //validacion bloques de tiempo

        validateTimeSlot(dto.getTimeSlots());

        SportFacility sportFacility = new SportFacility(
                dto.getName(),
                dto.getDescription(),
                dto.getSportType(),
                dto.getAbility(),
                dto.getPricePerHour(),
                dto.getMinDuration(),
                owner
        );

        GeocodingResponseDto response = geocodingService.getCoordinates(
                dto.getAddress().getRoadType().getDescription(),
                dto.getAddress().getStreet(),
                dto.getAddress().getNumber(),
                dto.getAddress().getCity(),
                dto.getAddress().getPostalCode()
        );

        if (response == null || response.getLat() == null || response.getLon() == null) {
            throw new IllegalStateException("No se han podido obtener las coordenadas de la dirección");
        }

        Address address = new Address(
                dto.getAddress().getStreet(),
                dto.getAddress().getCity(),
                dto.getAddress().getPostalCode(),
                dto.getAddress().getNumber(),
                dto.getAddress().getRoadType(),
                Double.parseDouble(response.getLat()),
                Double.parseDouble(response.getLon())
        );

        sportFacility.setAddress(address);

        List<SportFacilityPhoto> sportFacilityPhotos = new ArrayList<>();

        if(photos != null && !photos.isEmpty()) {
            if (photos.size() > 5) {
                throw new SportFacilityException("El número máximo de fotos son 5");
            }

            for (int i = 0; i < photos.size(); i++){
                try{
                    CloudinaryResponseDto photoRespose = cloudinaryService.uploadImage(photos.get(i));

                    SportFacilityPhoto photo = new SportFacilityPhoto(
                            photoRespose.getUrl(),
                            photoRespose.getPublicId(),
                            i,
                            sportFacility
                    );

                    sportFacilityPhotos.add(photo);
                }catch (IOException ex) {
                    throw new SportFacilityException("Error al subir la fotogrfías");
                }
            }
        }

        sportFacility.setSportFacilityPhotos(sportFacilityPhotos);

        List<TimeSlot> timeSlots = new ArrayList<>();

        for(TimeSlotRequestDto time : dto.getTimeSlots()){
            TimeSlot timeToSave = new TimeSlot(
                    time.getWeekDay(),
                    time.getStartHour(),
                    time.getEndHour(),
                    sportFacility
            );

            timeSlots.add(timeToSave);
        }

        sportFacility.setTimeSlots(timeSlots);

        if(dto.getBlockTimeSlots() != null && !dto.getBlockTimeSlots().isEmpty()){
            validateBlockTimeSlot(dto.getBlockTimeSlots());

            List<BlockTimeSlot> blockTimeSlots = new ArrayList<>();

            for(BlocktimeSlotRequestDto time : dto.getBlockTimeSlots()){
                BlockTimeSlot blockToSave = new BlockTimeSlot(
                        time.getDate(),
                        time.getStartHour(),
                        time.getEndHour(),
                        time.getCause(),
                        sportFacility
                );

                blockTimeSlots.add(blockToSave);
            }

            sportFacility.setBlockTimeSlots(blockTimeSlots);
        }

        sportFacilityRepository.save(sportFacility);

    }



    @Transactional
    public void updateFacility(
            Long userId,
            Long facilityId,
            UpdateFacilitySportRequestDto dto,
            List<MultipartFile> photos) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        Owner owner = user.getOwner();

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new SportFacilityException("Instalación no encontrada"));

        if (owner == null) {
            throw new OwnerException("El usuario no tiene un perfil de propietario");
        }

        if (!owner.getId().equals(sportFacility.getOwner().getId())) {
            throw new OwnerException("No tienes permiso para modificar esta instalación deportiva");
        }

        if (dto.getName() != null) {
            sportFacility.setName(dto.getName());
        }

        if (dto.getDescription() != null) {
            sportFacility.setDescription(dto.getDescription());
        }

        if (dto.getSportType() != null) {
            sportFacility.setSportType(dto.getSportType());
        }

        if (dto.getAbility() != null) {
            sportFacility.setAbility(dto.getAbility());
        }

        if (dto.getPricePerHour() != null) {
            sportFacility.setPricePerHour(dto.getPricePerHour());
        }

        if (dto.getAddress() != null) {

            AddressRequestDto addressDto = dto.getAddress();
            Address addressFacility = sportFacility.getAddress();

            if (addressDto.getCity() != null) {
                addressFacility.setCity(addressDto.getCity());
            }

            if (addressDto.getNumber() != null) {
                addressFacility.setNumber(addressDto.getNumber());
            }

            if (addressDto.getPostalCode() != null) {
                addressFacility.setPostalCode(addressDto.getPostalCode());
            }

            if (addressDto.getRoadType() != null) {
                addressFacility.setRoadType(addressDto.getRoadType());
            }

            if (addressDto.getStreet() != null) {
                addressFacility.setStreet(addressDto.getStreet());
            }

            GeocodingResponseDto response = geocodingService.getCoordinates(
                    addressFacility.getRoadType().getDescription(),
                    addressFacility.getStreet(),
                    addressFacility.getNumber(),
                    addressFacility.getCity(),
                    addressFacility.getPostalCode()
            );

            if (response == null || response.getLat() == null || response.getLon() == null) {
                throw new IllegalStateException("No se han podido obtener las coordenadas de la dirección");
            }

            addressFacility.setLatitude(Double.parseDouble(response.getLat()));
            addressFacility.setLongitude(Double.parseDouble(response.getLon()));

            sportFacility.setAddress(addressFacility);
        }

        if (photos != null && !photos.isEmpty()) {

            if (photos.size() > 5) {
                throw new SportFacilityException("El número máximo de fotos son 5");
            }

            List<SportFacilityPhoto> currentPhotos =
                    sportFacility.getSportFacilityPhotos();

            List<String> oldPublicIds = currentPhotos.stream()
                    .map(SportFacilityPhoto::getIdCloudinary)
                    .filter(Objects::nonNull)
                    .toList();

            List<SportFacilityPhoto> newPhotos = new ArrayList<>();

            for (int i = 0; i < photos.size(); i++) {

                try {
                    CloudinaryResponseDto photoResponse =
                            cloudinaryService.uploadImage(photos.get(i));

                    SportFacilityPhoto photo = new SportFacilityPhoto(
                            photoResponse.getUrl(),
                            photoResponse.getPublicId(),
                            i,
                            sportFacility
                    );

                    newPhotos.add(photo);

                } catch (IOException ex) {
                    throw new SportFacilityException(
                            "Error al subir las fotografías");
                }
            }

            currentPhotos.clear();
            currentPhotos.addAll(newPhotos);

            TransactionSynchronizationManager.registerSynchronization(
                    new TransactionSynchronization() {
                        @Override
                        public void afterCommit() {

                            for (String publicId : oldPublicIds) {
                                try {
                                    cloudinaryService.deleteImage(publicId);

                                } catch (IOException ex) {
                                    throw new SportFacilityException("Error al eliminar las fotografias");
                                }
                            }
                        }
                    }
            );
        }
    }


    @Transactional
    public void updateAvailability(Long userId, Long facilityId, UpdateSlotTimeDto dto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        Owner owner = user.getOwner();

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new SportFacilityException("Instalación no encontrada"));

        if (owner == null) {
            throw new OwnerException("El usuario no tiene un perfil de propietario");
        }

        if (!owner.getId().equals(sportFacility.getOwner().getId())) {
            throw new OwnerException("No tienes permiso para modificar esta instalación deportiva");
        }

        if (dto.getMinDuration() != null) {
            sportFacility.setMinDuration(dto.getMinDuration());
        }

        if (dto.getTimeSlot() != null) {

            validateTimeSlot(dto.getTimeSlot());

            List<Booking> bookings = bookingRepository.findBySportFacilityIdAndState(
                    facilityId,
                    BookingState.CONFIRMED
            );

            validateBookings(bookings, dto.getTimeSlot());

            List<TimeSlot> timeSlots = sportFacility.getTimeSlots();

            timeSlots.clear();

            for (TimeSlotRequestDto timeSlotDto : dto.getTimeSlot()) {

                TimeSlot timeSlot = new TimeSlot(
                        timeSlotDto.getWeekDay(),
                        timeSlotDto.getStartHour(),
                        timeSlotDto.getEndHour(),
                        sportFacility
                );

                timeSlots.add(timeSlot);
            }
        }
    }

    @Transactional
    public void createBlockSlot(Long userId, Long facilityId, BlocktimeSlotRequestDto dto){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        Owner owner = user.getOwner();

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new SportFacilityException("Instalación no encontrada"));

        if (owner == null) {
            throw new OwnerException("El usuario no tiene un perfil de propietario");
        }

        if (!owner.getId().equals(sportFacility.getOwner().getId())) {
            throw new OwnerException("No tienes permiso para modificar esta instalación deportiva");
        }

        if (!dto.getStartHour().isBefore(dto.getEndHour())) {
            throw new TimeException("La hora inicial debe ser anterior a la hora final");
        }

        LocalDateTime blockStart = LocalDateTime.of(dto.getDate(), dto.getStartHour());
        LocalDateTime blockEnd = LocalDateTime.of(dto.getDate(), dto.getEndHour());

        List<Booking> bookings = bookingRepository
                .findBySportFacility_IdAndStartBookingLessThanAndEndBookingGreaterThanAndStateNot(
                        facilityId,
                        blockEnd,
                        blockStart,
                        BookingState.CANCELED
                );

        if (!bookings.isEmpty()) {
            throw new BookingException("No puedes bloquear este horario porque existen reservas pendientes o confirmadas");
        }

        BlockTimeSlot blockTimeSlot = new BlockTimeSlot(
                dto.getDate(),
                dto.getStartHour(),
                dto.getEndHour(),
                dto.getCause(),
                sportFacility
        );

        sportFacility.getBlockTimeSlots().add(blockTimeSlot);

    }

    @Transactional
    public void deleteBlockSlot(Long userId, Long facilityId, Long blockId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        Owner owner = user.getOwner();

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new SportFacilityException("Instalación no encontrada"));

        if (owner == null) {
            throw new OwnerException("El usuario no tiene un perfil de propietario");
        }

        if (!owner.getId().equals(sportFacility.getOwner().getId())) {
            throw new OwnerException("No tienes permiso para modificar esta instalación deportiva");
        }

        BlockTimeSlot block = blockTimeSlotRepository.findByIdAndSportFacilityId(blockId, facilityId).orElseThrow(() -> new TimeException("Bloqueo no encontrado"));

        sportFacility.getBlockTimeSlots().remove(block);
    }

    @Transactional
    public void updateStatus(Long userId, Long facilityId, UpdateFacilityStatusDto dto){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        Owner owner = user.getOwner();

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new SportFacilityException("Instalación no encontrada"));

        if (owner == null) {
            throw new OwnerException("El usuario no tiene un perfil de propietario");
        }

        if (!owner.getId().equals(sportFacility.getOwner().getId())) {
            throw new OwnerException("No tienes permiso para modificar esta instalación deportiva");
        }

        sportFacility.setStateFacility(dto.getState());
    }

    @Transactional
    public void deleteFacility(Long userId, Long facilityId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        Owner owner = user.getOwner();

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new SportFacilityException("Instalación no encontrada"));

        if (owner == null) {
            throw new OwnerException("El usuario no tiene un perfil de propietario");
        }

        if (!owner.getId().equals(sportFacility.getOwner().getId())) {
            throw new OwnerException("No tienes permiso para modificar esta instalación deportiva");
        }

        List<Booking> bookings = sportFacility.getBookings();

        bookings = bookings.stream()
                .filter(bk -> bk.getState() == BookingState.CONFIRMED || bk.getState() ==BookingState.PENDING)
                .filter(bk -> bk.getEndBooking().isAfter(LocalDateTime.now()))
                .toList();

        if(!bookings.isEmpty()){
            throw new SportFacilityException("No se pueden eliminar instalaciones que tengan reservas pendiente");
        }

        sportFacility.setStateFacility(StateFacility.DELETED);
        sportFacility.setTerminationDate(LocalDate.now());
    }


    /*
    Metodos para validaciones
     */

    private void validateTimeSlot(List<TimeSlotRequestDto> timeSlotRequestDto) {

        for (TimeSlotRequestDto timeSlot : timeSlotRequestDto) {
            if (!timeSlot.getStartHour().isBefore(timeSlot.getEndHour())) {
                throw new TimeException("La hora de apertura debe ser anterior a la hora de cierre");
            }
        }
        for (int i = 0; i < timeSlotRequestDto.size(); i++) {
            TimeSlotRequestDto timeSlot1 = timeSlotRequestDto.get(i);
            for (int j = i + 1; j < timeSlotRequestDto.size(); j++) {
                TimeSlotRequestDto timeSlot2 = timeSlotRequestDto.get(j);
                if (timeSlot1.getWeekDay() == timeSlot2.getWeekDay()) {
                    if (timeSlot1.getStartHour().isBefore(timeSlot2.getEndHour()) &&
                            timeSlot1.getEndHour().isAfter(timeSlot2.getStartHour())) {
                        throw new TimeException("Existen horarios solapados para el mismo día");
                    }
                }
            }
        }
    }

    private void validateBlockTimeSlot(List<BlocktimeSlotRequestDto> blocktimeSlotRequestDto){
        for (BlocktimeSlotRequestDto timeSlot : blocktimeSlotRequestDto) {
            if (!timeSlot.getStartHour().isBefore(timeSlot.getEndHour())) {
                throw new TimeException("La horainicial del bloqueo debe ser anterior a la hora de cierre");
            }
        }

        for (int i = 0; i < blocktimeSlotRequestDto.size(); i++) {
            BlocktimeSlotRequestDto block1 = blocktimeSlotRequestDto.get(i);
            for(int j =i + 1; j < blocktimeSlotRequestDto.size(); j++){
                BlocktimeSlotRequestDto block2 = blocktimeSlotRequestDto.get(j);
                if(block1.getDate().equals(block2.getDate())){
                    if(block1.getStartHour().isBefore(block2.getEndHour()) &&
                    block1.getEndHour().isAfter(block2.getStartHour())){
                        throw new TimeException("Existen horarios solapados para el mismo día");
                    }
                }
            }
        }


    }

    private void validateBookings(List<Booking> bookings, List<TimeSlotRequestDto> newTimeSlots) {

        for (Booking booking : bookings) {

            DayOfWeek bookingDay = booking.getStartBooking().getDayOfWeek();

            LocalTime bookingStart = booking.getStartBooking().toLocalTime();
            LocalTime bookingEnd = booking.getEndBooking().toLocalTime();

            boolean validBooking = newTimeSlots.stream().anyMatch(timeSlot ->
                    timeSlot.getWeekDay() == bookingDay &&
                            !bookingStart.isBefore(timeSlot.getStartHour()) &&
                            !bookingEnd.isAfter(timeSlot.getEndHour())
            );

            if (!validBooking) {
                throw new IllegalStateException(
                        "No puedes modificar el horario porque existen reservas confirmadas que quedarían fuera del nuevo horario"
                );
            }
        }
    }


    @Transactional(readOnly = true)
    public List<BlockTimeSlotResponseDto> getBlockSlots(Long userId, Long facilityId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        Owner owner = user.getOwner();

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new SportFacilityException("Instalación no encontrada"));

        if (owner == null) {
            throw new OwnerException("El usuario no tiene un perfil de propietario");
        }

        if (!owner.getId().equals(sportFacility.getOwner().getId())) {
            throw new OwnerException("No tienes permiso para consultar esta instalación deportiva");
        }

        return blockTimeSlotRepository.findBySportFacility_Id(facilityId)
                .stream()
                .map(blockTimeSlotMapper::blockTimeSlotToDto)
                .toList();
    }

}
