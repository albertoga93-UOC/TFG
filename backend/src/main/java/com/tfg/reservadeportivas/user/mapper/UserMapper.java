package com.tfg.reservadeportivas.user.mapper;

import com.tfg.reservadeportivas.address.mapper.AddressMapper;
import com.tfg.reservadeportivas.admin.dto.UsersToAdminResponseDto;
import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.owner.mapper.OwnerMapper;
import com.tfg.reservadeportivas.user.dto.UserBookingResponseDto;
import com.tfg.reservadeportivas.user.dto.UserResponseDto;
import com.tfg.reservadeportivas.user.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    private final OwnerMapper ownerMapper;
    private final AddressMapper addressMapper;

    public UserMapper(OwnerMapper ownerMapper, AddressMapper addressMapper) {
        this.ownerMapper = ownerMapper;
        this.addressMapper = addressMapper;
    }

    public UserResponseDto userToDto(User user) {

        return new UserResponseDto(
                user.getEmail(),
                user.getName(),
                user.getPhone(),
                user.getLastName(),
                user.getRol().name(),
                user.getRegistrationDate(),
                addressMapper.addressToDto(user.getAddress()),
                user.getOwner() != null
                        ? ownerMapper.ownerToDto(user.getOwner())
                        : null
        );
    }
    public UserBookingResponseDto userBookingToDto(Booking booking, boolean assessed){
        return new UserBookingResponseDto(
                booking.getId(),
                booking.getStartBooking().toLocalDate(),
                booking.getStartBooking().toLocalTime(),
                booking.getEndBooking().toLocalTime(),
                booking.getPrice(),
                booking.getState().name(),
                booking.getSportFacility().getName(),
                booking.getSportFacility().getSportFacilityPhotos().isEmpty() ? null : booking.getSportFacility().getSportFacilityPhotos().getFirst().getUrl(),
                booking.getSportFacility().getSportType().name(),
                assessed
        );
    }

    public UsersToAdminResponseDto usersResponseDto(User user){
        return new UsersToAdminResponseDto(
                user.getId(),
                user.getName(),
                user.getLastName(),
                user.getRol().name(),
                user.getUserState().name()
        );
    }
}
