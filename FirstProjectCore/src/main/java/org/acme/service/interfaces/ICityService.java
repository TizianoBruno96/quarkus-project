package org.acme.service.interfaces;

import org.acme.entity.dto.request.CityDTORequest;
import org.acme.entity.dto.response.CityDTOResponse;
import org.acme.entity.forms.CityConnectForm;

import java.util.List;

/**
 * Interface defining the contract for operations related to City entities.
 */
public interface ICityService {

    /**
     * Saves a new city based on the provided CityDTORequest.
     *
     * @param cityDTORequest The CityDTORequest object containing the information for the new city.
     */
    void save(CityDTORequest cityDTORequest);

    /**
     * Updates the details of an existing city based on the provided CityDTORequest.
     *
     * @param dtoRequest The CityDTORequest object containing the updated information for the city.
     */
    void update(CityDTORequest dtoRequest);

    /**
     * Deletes the city with the specified ID.
     *
     * @param id The ID of the city to delete.
     * @return True if the deletion is successful, false otherwise.
     */
    boolean delete(long id);

    /**
     * Deletes the city with the specified CAP (Postal Code).
     *
     * @param cap The CAP (Postal Code) of the city to delete.
     * @return True if the deletion is successful, false otherwise.
     */
    boolean delete(String cap);

    /**
     * Retrieves a CityDTOResponse object for the city with the specified ID.
     *
     * @param id The ID of the city to retrieve.
     * @return The CityDTOResponse object for the specified city.
     */
    CityDTOResponse find(long id);

    /**
     * Retrieves a CityDTOResponse object for the city with the specified CAP (Postal Code).
     *
     * @param cap The CAP (Postal Code) of the city to retrieve.
     * @return The CityDTOResponse object for the specified city.
     */
    CityDTOResponse find(String cap);

    /**
     * Connects a driver to the city based on the provided CityConnectForm.
     *
     * @param connectForm The CityConnectForm object containing the connection information.
     * @return True if the connection is successful, false otherwise.
     */
    boolean connectToDriver(CityConnectForm connectForm);

    /**
     * Removes a driver from the city based on the provided CityConnectForm.
     *
     * @param connectForm The CityConnectForm object containing the disconnection information.
     * @return True if the disconnection is successful, false otherwise.
     */
    boolean removeToDriver(CityConnectForm connectForm);

    /**
     * Retrieves a list of CityDTOResponse objects for all cities.
     *
     * @return A list of CityDTOResponse objects representing all cities.
     */
    List<CityDTOResponse> selectAllCities();

    /**
     * Checks if a city with the specified ID exists.
     *
     * @param id The ID of the city to check.
     * @return True if the city exists, false otherwise.
     */
    boolean exists(long id);

    /**
     * Checks if a city with the specified CAP (Postal Code) exists.
     *
     * @param cap The CAP (Postal Code) of the city to check.
     * @return True if the city exists, false otherwise.
     */
    boolean exists(String cap);

    /**
     * Retrieves the count of all cities.
     *
     * @return The total number of cities.
     */
    long count();

    /**
     * Retrieves a list of CityDTOResponse objects based on the specified search criteria.
     *
     * @param request The CityDTORequest object containing the search criteria.
     * @return A list of CityDTOResponse objects matching the search criteria.
     */
    List<CityDTOResponse> searchQuery(CityDTORequest request);
}
