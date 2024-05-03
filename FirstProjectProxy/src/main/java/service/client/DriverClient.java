package service.client;

import dto.request.DriverDTORequest;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.resteasy.reactive.ClientWebApplicationException;
import service.interfaces.IDriverClient;

/**
 * Client class for interacting with the Driver API through the {@link IDriverClient} interface.
 * This class delegates requests to the corresponding methods in the REST client interface.
 */
@ApplicationScoped
public class DriverClient {

    @Inject
    @RestClient
    IDriverClient restClient;

    /**
     * Save a new driver.
     *
     * @param dtoRequest The request data for the new driver.
     * @return Response indicating success or failure.
     */
    public Response save(DriverDTORequest dtoRequest) {
        try {
            return restClient.save(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Update an existing driver.
     *
     * @param dtoRequest The updated data for the driver.
     * @return Response indicating success or failure.
     */
    public Response update(DriverDTORequest dtoRequest) {
        try {
            return restClient.update(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Delete a driver by its ID.
     *
     * @param id The ID of the driver to delete.
     * @return Response indicating success or failure.
     */
    public Response deleteByID(long id) {
        try {
            return restClient.deleteByID(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Delete a driver by its email.
     *
     * @param email The email of the driver to delete.
     * @return Response indicating success or failure.
     */
    public Response deleteByEmail(String email) {
        try {
            return restClient.deleteByEmail(email);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Find a driver by its ID.
     *
     * @param id The ID of the driver to find.
     * @return Response containing the found driver data.
     */
    public Response find(long id) {
        try {
            return restClient.find(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Find a driver by its email.
     *
     * @param email The email of the driver to find.
     * @return Response containing the found driver data.
     */
    public Response find(String email) {
        try {
            return restClient.find(email);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Retrieve all drivers.
     *
     * @return Response containing a list of all drivers.
     */
    public Response findAll() {
        try {
            return restClient.findAll();
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Check if a driver with the given ID exists.
     *
     * @param id The ID of the driver to check.
     * @return Response indicating whether the driver exists or not.
     */
    public Response exists(long id) {
        try {
            return restClient.exists(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Check if a driver with the given email exists.
     *
     * @param email The email of the driver to check.
     * @return Response indicating whether the driver exists or not.
     */
    public Response exists(String email) {
        try {
            return restClient.exists(email);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Get the count of drivers.
     *
     * @return Response containing the count of drivers.
     */
    public Response count() {
        try {
            return restClient.count();
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Search for drivers based on the provided request data.
     *
     * @param request The request data for searching drivers.
     * @return Response containing a list of drivers matching the search criteria.
     */
    public Response searchQuery(DriverDTORequest request) {
        try {
            return restClient.searchQuery(request);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }
}
