package org.acme.service.interfaces;

import org.acme.entity.dto.request.CarDTORequest;
import org.acme.entity.dto.response.CarDTOResponse;
import org.acme.entity.forms.CarConnectForm;

import java.util.List;

/**
 * Interface defining the contract for operations related to Car entities.
 */
public interface ICarService {

    /**
     * Saves a new car based on the provided CarDTORequest.
     *
     * @param carDTORequest The CarDTORequest object containing the information for the new car.
     */
    void save(CarDTORequest carDTORequest);

    /**
     * Deletes the car with the specified ID.
     *
     * @param id The ID of the car to delete.
     * @return True if the deletion is successful, false otherwise.
     */
    boolean delete(long id);

    /**
     * Deletes the car with the specified plate.
     *
     * @param plate The plate of the car to delete.
     * @return True if the deletion is successful, false otherwise.
     */
    boolean delete(String plate);

    /**
     * Retrieves a CarDTOResponse object for the car with the specified ID.
     *
     * @param id The ID of the car to retrieve.
     * @return The CarDTOResponse object for the specified car.
     */
    CarDTOResponse find(long id);

    /**
     * Retrieves a CarDTOResponse object for the car with the specified plate.
     *
     * @param plate The plate of the car to retrieve.
     * @return The CarDTOResponse object for the specified car.
     */
    CarDTOResponse find(String plate);

    /**
     * Retrieves a list of CarDTOResponse objects for all cars.
     *
     * @return A list of CarDTOResponse objects representing all cars.
     */
    List<CarDTOResponse> selectAllCar();

    /**
     * Connects a driver to the specified cars based on the provided CarConnectForm.
     *
     * @param connectForm The CarConnectForm object containing the connection information.
     */
    void connectToDriver(CarConnectForm connectForm);

    /**
     * Removes a driver from the specified cars based on the provided list of plates.
     *
     * @param plates The list of plates of cars from which to remove the driver.
     */
    void removeDriver(List<String> plates);

    /**
     * Checks if a car with the specified ID exists.
     *
     * @param id The ID of the car to check.
     * @return True if the car exists, false otherwise.
     */
    boolean exists(long id);

    /**
     * Checks if a car with the specified plate exists.
     *
     * @param plate The plate of the car to check.
     * @return True if the car exists, false otherwise.
     */
    boolean exists(String plate);

    /**
     * Retrieves the count of all cars.
     *
     * @return The total number of cars.
     */
    long count();

    /**
     * Updates the details of an existing car based on the provided CarDTORequest.
     *
     * @param dtoRequest The CarDTORequest object containing the updated information for the car.
     */
    void update(CarDTORequest dtoRequest);

    /**
     * Retrieves a list of CarDTOResponse objects based on the specified search criteria.
     *
     * @param request The CarDTORequest object containing the search criteria.
     * @return A list of CarDTOResponse objects matching the search criteria.
     */
    List<CarDTOResponse> searchQuery(CarDTORequest request);
}