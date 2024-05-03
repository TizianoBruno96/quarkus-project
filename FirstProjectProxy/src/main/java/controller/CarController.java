package controller;

import controller.utils.Paths;
import controller.utils.ResponseFactory;
import dto.forms.CarConnectForm;
import dto.request.CarDTORequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import service.client.CarClient;

import java.util.List;

import static controller.utils.ResponseFactory.ResponseType.BAD_REQUEST;

/**
 * RESTful controller for handling Car-related operations.
 */
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.CAR)
public class CarController {

    @Inject
    private CarClient client;

    /**
     * Save a new car.
     *
     * @param dtoRequest The request data for the new car.
     * @return Response indicating success or failure.
     */
    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody CarDTORequest dtoRequest) {
        if (dtoRequest.getName().isBlank() || dtoRequest.getPlate().isBlank() || dtoRequest.getFuelCap() <= 0 || dtoRequest.getWheelsNum() <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.save(dtoRequest);
    }

    /**
     * Update an existing car.
     *
     * @param dtoRequest The updated data for the car.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody CarDTORequest dtoRequest) {
        if (dtoRequest.getName().isBlank() || dtoRequest.getPlate().isBlank() || dtoRequest.getFuelCap() <= 0 || dtoRequest.getWheelsNum() <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.update(dtoRequest);
    }

    /**
     * Delete a car by its ID.
     *
     * @param id The ID of the car to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteById(@QueryParam("id") long id) {

        if (id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteById(id);
    }

    /**
     * Delete a car by its plate number.
     *
     * @param plate The plate number of the car to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEPLATE)
    public Response deleteByPlate(@QueryParam("plate") String plate) {

        if (plate.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteByPlate(plate);
    }

    /**
     * Find a car by its ID.
     *
     * @param id The ID of the car to find.
     * @return Response containing the found car data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response findById(@QueryParam("id") long id) {

        if (id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.findById(id);
    }

    /**
     * Find a car by its plate number.
     *
     * @param plate The plate number of the car to find.
     * @return Response containing the found car data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDPLATE)
    public Response findByPlate(@QueryParam("plate") String plate) {

        if (plate.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.findByPlate(plate);
    }

    /**
     * Retrieve all cars.
     *
     * @return Response containing a list of all cars.
     */
    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        return client.findAll();
    }

    /**
     * Connect cars based on the provided form data.
     *
     * @param connectForm The form data for connecting cars.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.CONNECT)
    public Response connect(@RequestBody CarConnectForm connectForm) {
        if (connectForm.getEmail().isEmpty() || connectForm.getPlates().isEmpty()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.connect(connectForm);
    }

    /**
     * Remove connections between cars based on the provided list of plates.
     *
     * @param plates The list of plates for removing connections between cars.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.REMOVE)
    public Response remove(@RequestBody List<String> plates) {
        if (plates.isEmpty()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.remove(plates);
    }

    /**
     * Check if a car with the given ID exists.
     *
     * @param id The ID of the car to check.
     * @return Response indicating whether the car exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    public Response exists(@QueryParam("id") long id) {
        if (id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.exists(id);
    }

    /**
     * Check if a car with the given plate number exists.
     *
     * @param plate The plate number of the car to check.
     * @return Response indicating whether the car exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSPLATE)
    public Response exists(@QueryParam("plate") String plate) {
        if (plate.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.exists(plate);
    }

    /**
     * Get the count of cars.
     *
     * @return Response containing the count of cars.
     */
    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        return client.count();
    }

    /**
     * Search for cars based on the provided request data.
     *
     * @param dtoRequest The request data for searching cars.
     * @return Response containing a list of cars matching the search criteria.
     */
    @POST
    @Path(Paths.RelativePaths.SEARCH)
    public Response searchQuery(@RequestBody CarDTORequest dtoRequest) {
        return client.searchQuery(dtoRequest);
    }
}
