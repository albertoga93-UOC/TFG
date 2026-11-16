package com.tfg.reservadeportivas.user.mapper;

import com.tfg.reservadeportivas.address.mapper.AddressMapper;
import com.tfg.reservadeportivas.owner.mapper.OwnerMapper;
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
}
