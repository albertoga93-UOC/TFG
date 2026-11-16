package com.tfg.reservadeportivas.address.mapper;


import com.tfg.reservadeportivas.address.dto.AddressResponseDto;
import com.tfg.reservadeportivas.address.entity.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public AddressResponseDto addressToDto(Address address){

        return new AddressResponseDto(
                address.getStreet(),
                address.getCity(),
                address.getNumber(),
                address.getPostalCode(),
                address.getRoadType().getDescription()
        );

    }
}
