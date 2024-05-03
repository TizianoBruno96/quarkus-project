package org.acme.service.utils;

import org.acme.entity.Car;
import org.acme.entity.City;
import org.acme.entity.Driver;
import org.acme.entity.dto.request.DriverDTORequest;
import org.acme.entity.dto.response.CarDTOResponse;
import org.acme.entity.dto.response.CityDTOResponse;
import org.acme.entity.dto.response.DriverDTOResponse;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for mapping between Driver entities and DriverDTORequest/DriverDTOResponse objects.
 */
public class DriverMapper {
    private DriverMapper() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Maps a DriverDTORequest object to a Driver entity.
     *
     * @param request The DriverDTORequest object to map.
     * @return The mapped Driver entity, or null if the input is null.
     */
    public static Driver requestMapper(DriverDTORequest request) {
        if (request == null) return null;

        Driver driver = new Driver();
        driver.setSurname(request.getSurname());
        driver.setName(request.getName());
        driver.setEmail(request.getEmail());

        return driver;
    }

    /**
     * Maps a Driver entity to a DriverDTOResponse object.
     *
     * @param driver The Driver entity to map.
     * @return The mapped DriverDTOResponse object, or null if the input is null.
     */
    public static DriverDTOResponse responseMapper(Driver driver) {
        if (driver == null) return null;

        DriverDTOResponse response = new DriverDTOResponse();
        response.setEmail(driver.getEmail());
        response.setName(driver.getName());
        response.setSurname(driver.getSurname());

        return response;
    }

    /**
     * Maps a list of Driver entities to a list of DriverDTOResponse objects.
     *
     * @param drivers The list of Driver entities to map.
     * @return The list of mapped DriverDTOResponse objects, or null if the input list is empty.
     */
    public static List<DriverDTOResponse> responseMapper(List<Driver> drivers) {
        if (drivers.isEmpty()) return null;

        List<DriverDTOResponse> responses = new ArrayList<>();

        for (Driver driver : drivers) {
            DriverDTOResponse response = new DriverDTOResponse();
            response.setEmail(driver.getEmail());
            response.setName(driver.getName());
            response.setSurname(driver.getSurname());

            for (Car car : driver.getCars()) {
                CarDTOResponse carDTOResponse = CarMapper.responseMapper(car);
                response.getCars().add(carDTOResponse);
            }

            for (City city : driver.getCities()) {
                CityDTOResponse cityDTOResponse = CityMapper.responseMapper(city);
                response.getCities().add(cityDTOResponse);
            }

            responses.add(response);
        }

        return responses;
    }
}
