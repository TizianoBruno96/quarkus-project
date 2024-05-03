package org.acme.service.utils;

import org.acme.entity.City;
import org.acme.entity.dto.request.CityDTORequest;
import org.acme.entity.dto.response.CityDTOResponse;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for mapping between City entities and CityDTORequest/CityDTOResponse objects.
 */
public class CityMapper {
    private CityMapper() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Maps a CityDTORequest object to a City entity.
     *
     * @param request The CityDTORequest object to map.
     * @return The mapped City entity, or null if the input is null.
     */
    public static City requestMapper(CityDTORequest request) {
        if (request == null) return null;

        City city = new City();
        city.setName(request.getName());
        city.setPopulation(request.getPopulation());
        city.setPresidentName(request.getPresidentName());
        city.setCap(request.getCap());

        return city;
    }

    /**
     * Maps a City entity to a CityDTOResponse object.
     *
     * @param city The City entity to map.
     * @return The mapped CityDTOResponse object, or null if the input is null.
     */
    public static CityDTOResponse responseMapper(City city) {
        if (city == null) return null;

        CityDTOResponse response = new CityDTOResponse();
        response.setName(city.getName());
        response.setPopulation(city.getPopulation());
        response.setPresidentName(city.getPresidentName());
        response.setCap(city.getCap());

        return response;
    }

    /**
     * Maps a list of City entities to a list of CityDTOResponse objects.
     *
     * @param cities The list of City entities to map.
     * @return The list of mapped CityDTOResponse objects, or null if the input list is empty.
     */
    public static List<CityDTOResponse> responseMapper(List<City> cities) {
        if (cities.isEmpty()) return null;

        List<CityDTOResponse> responses = new ArrayList<>();

        for (City city : cities) {
            CityDTOResponse response = new CityDTOResponse();
            response.setName(city.getName());
            response.setPopulation(city.getPopulation());
            response.setPresidentName(city.getPresidentName());
            response.setCap(city.getCap());

            responses.add(response);
        }

        return responses;
    }
}
