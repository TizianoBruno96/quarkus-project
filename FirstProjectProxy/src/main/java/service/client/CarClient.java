package service.client;

import controller.utils.ResponseFactory;
import dto.forms.CarConnectForm;
import dto.request.CarDTORequest;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.resteasy.reactive.ClientWebApplicationException;
import service.interfaces.ICarClient;

import java.util.List;

/**
 * Client class for interacting with the Car API through the {@link ICarClient} interface.
 * This class delegates requests to the corresponding methods in the REST client interface.
 */
@ApplicationScoped
public class CarClient {

    @Inject
    @RestClient
    ICarClient restClient;

    /**
     * Save a new car.
     *
     * @param dtoRequest The request data for the new car.
     * @return Response indicating success or failure.
     */
    public Response save(CarDTORequest dtoRequest) {
        try {
            return restClient.save(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Update an existing car.
     *
     * @param dtoRequest The updated data for the car.
     * @return Response indicating success or failure.
     */
    public Response update(CarDTORequest dtoRequest) {
        try {
            return restClient.update(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Delete a car by its ID.
     *
     * @param id The ID of the car to delete.
     * @return Response indicating success or failure.
     */
    public Response deleteById(long id) {
        try {
            return restClient.deleteById(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Delete a car by its plate number.
     *
     * @param plate The plate number of the car to delete.
     * @return Response indicating success or failure.
     */
    public Response deleteByPlate(String plate) {
        try {
            return restClient.deleteByPlate(plate);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Find a car by its ID.
     *
     * @param id The ID of the car to find.
     * @return Response containing the found car data.
     */
    public Response findById(long id) {
        try {
            return restClient.findById(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Find a car by its plate number.
     *
     * @param plate The plate number of the car to find.
     * @return Response containing the found car data.
     */
    public Response findByPlate(String plate) {
        try {
            return restClient.findByPlate(plate);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Retrieve all cars.
     *
     * @return Response containing a list of all cars.
     */
    public Response findAll() {
        try {
            return restClient.findAll();
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Connect cars based on the provided form data.
     *
     * @param connectForm The form data for connecting cars.
     * @return Response indicating success or failure.
     */
    public Response connect(CarConnectForm connectForm) {
        try {
            return restClient.connect(connectForm);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Remove connections between cars based on the provided list of plates.
     *
     * @param plates The list of plates for removing connections between cars.
     * @return Response indicating success or failure.
     */
    public Response remove(List<String> plates) {
        try {
            return restClient.remove(plates);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Check if a car with the given ID exists.
     *
     * @param id The ID of the car to check.
     * @return Response indicating whether the car exists or not.
     */
    public Response exists(long id) {
        try {
            return restClient.exists(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Check if a car with the given plate number exists.
     *
     * @param plate The plate number of the car to check.
     * @return Response indicating whether the car exists or not.
     */
    public Response exists(String plate) {
        try {
            return restClient.exists(plate);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Get the count of cars.
     *
     * @return Response containing the count of cars.
     */
    public Response count() {
        try {
            return restClient.count();
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    /**
     * Search for cars based on the provided request data.
     *
     * @param request The request data for searching cars.
     * @return Response containing a list of cars matching the search criteria.
     */
    public Response searchQuery(CarDTORequest request) {
        try {
            return restClient.searchQuery(request);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }
}
