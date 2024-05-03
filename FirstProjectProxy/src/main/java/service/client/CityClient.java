package service.client;

import dto.forms.CityConnectForm;
import dto.request.CityDTORequest;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.resteasy.reactive.ClientWebApplicationException;
import service.interfaces.ICityClient;

/**
 * Client class for interacting with the City API through the {@link ICityClient} interface.
 * This class delegates requests to the corresponding methods in the REST client interface.
 */
@ApplicationScoped
public class CityClient {

    @Inject
    @RestClient
    ICityClient restClient;

    /**
     * Save a new city.
     *
     * @param dtoRequest The request data for the new city.
     * @return Response indicating success or failure.
     */
    public Response save(CityDTORequest dtoRequest) {
        try {
            return restClient.save(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Update an existing city.
     *
     * @param dtoRequest The updated data for the city.
     * @return Response indicating success or failure.
     */
    public Response update(CityDTORequest dtoRequest) {
        try {
            return restClient.update(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Delete a city by its ID.
     *
     * @param id The ID of the city to delete.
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
     * Delete a city by its CAP (postal code).
     *
     * @param cap The CAP of the city to delete.
     * @return Response indicating success or failure.
     */
    public Response deleteByCap(String cap) {
        try {
            return restClient.deleteByCap(cap);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Find a city by its ID.
     *
     * @param id The ID of the city to find.
     * @return Response containing the found city data.
     */
    public Response findById(long id) {
        try {
            return restClient.findById(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Find a city by its CAP (postal code).
     *
     * @param cap The CAP of the city to find.
     * @return Response containing the found city data.
     */
    public Response findByPlate(String cap) {
        try {
            return restClient.findByPlate(cap);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Retrieve all cities.
     *
     * @return Response containing a list of all cities.
     */
    public Response findAll() {
        try {
            return restClient.findAll();
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Connect cities based on the provided form data.
     *
     * @param connectForm The form data for connecting cities.
     * @return Response indicating success or failure.
     */
    public Response connect(CityConnectForm connectForm) {
        try {
            return restClient.connect(connectForm);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Remove connections between cities based on the provided form data.
     *
     * @param connectForm The form data for removing connections between cities.
     * @return Response indicating success or failure.
     */
    public Response remove(CityConnectForm connectForm) {
        try {
            return restClient.remove(connectForm);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Check if a city with the given ID exists.
     *
     * @param id The ID of the city to check.
     * @return Response indicating whether the city exists or not.
     */
    public Response exists(long id) {
        try {
            return restClient.exists(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Check if a city with the given CAP (postal code) exists.
     *
     * @param cap The CAP of the city to check.
     * @return Response indicating whether the city exists or not.
     */
    public Response exists(String cap) {
        try {
            return restClient.exists(cap);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Get the count of cities.
     *
     * @return Response containing the count of cities.
     */
    public Response count() {
        try {
            return restClient.count();
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Search for cities based on the provided request data.
     *
     * @param request The request data for searching cities.
     * @return Response containing a list of cities matching the search criteria.
     */
    public Response searchQuery(CityDTORequest request) {
        try {
            return restClient.searchQuery(request);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }
}
