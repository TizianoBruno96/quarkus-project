package org.acme.service.utils;

import org.acme.entity.Car;
import org.acme.entity.dto.request.CarDTORequest;
import org.acme.entity.dto.response.CarDTOResponse;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for mapping between Car entities and CarDTORequest/CarDTOResponse objects.
 */
public class CarMapper {
    private CarMapper() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Maps a CarDTORequest object to a Car entity.
     *
     * @param request The CarDTORequest object to map.
     * @return The mapped Car entity, or null if the input is null.
     */
    public static Car requestMapper(CarDTORequest request) {
        if (request == null) return null;

        Car car = new Car();
        car.setBrand(request.getBrand());
        car.setName(request.getName());
        car.setPlate(request.getPlate());
        car.setFuelCap(request.getFuelCap());
        car.setWheelsNum(request.getWheelsNum());

        return car;
    }

    /**
     * Maps a Car entity to a CarDTOResponse object.
     *
     * @param car The Car entity to map.
     * @return The mapped CarDTOResponse object, or null if the input is null.
     */
    public static CarDTOResponse responseMapper(Car car) {
        if (car == null) return null;

        CarDTOResponse response = new CarDTOResponse();
        response.setBrand(car.getBrand());
        response.setName(car.getName());
        response.setPlate(car.getPlate());
        response.setFuelCap(car.getFuelCap());
        response.setWheelsNum(car.getWheelsNum());

        return response;
    }

    /**
     * Maps a list of Car entities to a list of CarDTOResponse objects.
     *
     * @param cars The list of Car entities to map.
     * @return The list of mapped CarDTOResponse objects, or null if the input list is empty.
     */
    public static List<CarDTOResponse> responseMapper(List<Car> cars) {
        if (cars.isEmpty()) return null;

        List<CarDTOResponse> responses = new ArrayList<>();

        for (Car car : cars) {
            CarDTOResponse response = new CarDTOResponse();
            response.setBrand(car.getBrand());
            response.setName(car.getName());
            response.setPlate(car.getPlate());
            response.setFuelCap(car.getFuelCap());
            response.setWheelsNum(car.getWheelsNum());

            responses.add(response);
        }

        return responses;
    }
}
