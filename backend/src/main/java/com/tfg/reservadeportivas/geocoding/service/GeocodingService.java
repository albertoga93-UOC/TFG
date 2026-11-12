package com.tfg.reservadeportivas.geocoding.service;

import com.tfg.reservadeportivas.enums.RoadType;
import com.tfg.reservadeportivas.geocoding.dto.GeocodingResponseDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class GeocodingService {

    private final RestClient restClient;

    public GeocodingService(RestClient restClient) {
        this.restClient = restClient;
    }

    public GeocodingResponseDto getCoordinates(String roadType, String street, String number, String city, String postalCode) {

        String completStreet = roadType + " " + street + " " + number;
        List<GeocodingResponseDto> response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search")
                        .queryParam("street", completStreet)
                        .queryParam("city", city)
                        .queryParam("postalcode", postalCode)
                        .queryParam("country", "Spain")
                        .queryParam("format", "jsonv2")
                        .queryParam("limit", 1)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<GeocodingResponseDto>>() {
                });

        if (response == null || response.isEmpty()) {
            throw new RuntimeException("No se han encontrado coordenadas para la dirección indicada");
        }

        return response.get(0);
    }

}

