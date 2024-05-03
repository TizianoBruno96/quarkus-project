package org.acme.service.interfaces;

import org.acme.entity.dto.request.DriverDTORequest;
import org.acme.entity.dto.response.DriverDTOResponse;

import java.util.List;

/**
 * Interface defining the contract for operations related to Driver entities.
 */
public interface IDriverService {

    /**
     * Saves a new driver based on the provided DriverDTORequest.
     *
     * @param driverDTORequest The DriverDTORequest object containing the information for the new driver.
     */
    void save(DriverDTORequest driverDTORequest);

    /**
     * Updates the details of an existing driver based on the provided DriverDTORequest.
     *
     * @param dtoRequest The DriverDTORequest object containing the updated information for the driver.
     */
    void update(DriverDTORequest dtoRequest);

    /**
     * Retrieves a DriverDTOResponse object for the driver with the specified ID.
     *
     * @param id The ID of the driver to retrieve.
     * @return The DriverDTOResponse object for the specified driver.
     */
    DriverDTOResponse find(long id);

    /**
     * Retrieves a DriverDTOResponse object for the driver with the specified email.
     *
     * @param email The email of the driver to retrieve.
     * @return The DriverDTOResponse object for the specified driver.
     */
    DriverDTOResponse find(String email);

    /**
     * Retrieves a list of DriverDTOResponse objects for all drivers.
     *
     * @return A list of DriverDTOResponse objects representing all drivers.
     */
    List<DriverDTOResponse> selectAll();

    /**
     * Deletes the driver with the specified ID.
     *
     * @param id The ID of the driver to delete.
     * @return True if the deletion is successful, false otherwise.
     */
    boolean delete(long id);

    /**
     * Deletes the driver with the specified email.
     *
     * @param email The email of the driver to delete.
     * @return True if the deletion is successful, false otherwise.
     */
    boolean delete(String email);

    /**
     * Checks if a driver with the specified ID exists.
     *
     * @param id The ID of the driver to check.
     * @return True if the driver exists, false otherwise.
     */
    boolean exists(long id);

    /**
     * Checks if a driver with the specified email exists.
     *
     * @param email The email of the driver to check.
     * @return True if the driver exists, false otherwise.
     */
    boolean exists(String email);

    /**
     * Retrieves the count of all drivers.
     *
     * @return The total number of drivers.
     */
    long count();

    /**
     * Retrieves a list of DriverDTOResponse objects based on the specified search criteria.
     *
     * @param request The DriverDTORequest object containing the search criteria.
     * @return A list of DriverDTOResponse objects matching the search criteria.
     */
    List<DriverDTOResponse> searchQuery(DriverDTORequest request);
}