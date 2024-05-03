package controller;

import controller.utils.Paths;
import controller.utils.ResponseFactory;
import dto.request.DriverDTORequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import service.client.DriverClient;

import static controller.utils.ResponseFactory.ResponseType.BAD_REQUEST;

/**
 * RESTful controller for handling Driver-related operations.
 */
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.DRIVER)
public class DriverController {

    @Inject
    DriverClient client;

    /**
     * Save a new driver.
     *
     * @param dtoRequest The request data for the new driver.
     * @return Response indicating success or failure.
     */
    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody DriverDTORequest dtoRequest) {
        if (dtoRequest.getEmail().isBlank() || dtoRequest.getName().isBlank() || dtoRequest.getSurname().isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.save(dtoRequest);
    }

    /**
     * Update an existing driver.
     *
     * @param dtoRequest The updated data for the driver.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody DriverDTORequest dtoRequest) {
        if (dtoRequest.getEmail().isBlank() || dtoRequest.getName().isBlank() || dtoRequest.getSurname().isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.update(dtoRequest);
    }

    /**
     * Delete a driver by its ID.
     *
     * @param id The ID of the driver to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteByID(@QueryParam("id") long id) {
        if (id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteByID(id);
    }

    /**
     * Delete a driver by its email address.
     *
     * @param email The email address of the driver to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEEMAIL)
    public Response deleteByEmail(@QueryParam("email") String email) {
        if (email.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteByEmail(email);
    }

    /**
     * Find a driver by its ID.
     *
     * @param id The ID of the driver to find.
     * @return Response containing the found driver data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response find(@QueryParam("id") long id) {
        if (id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.find(id);
    }

    /**
     * Find a driver by its email address.
     *
     * @param email The email address of the driver to find.
     * @return Response containing the found driver data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDEMAIL)
    public Response find(@QueryParam("email") String email) {
        if (email.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.find(email);
    }

    /**
     * Retrieve all drivers.
     *
     * @return Response containing a list of all drivers.
     */
    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        return client.findAll();
    }

    /**
     * Check if a driver with the given ID exists.
     *
     * @param id The ID of the driver to check.
     * @return Response indicating whether the driver exists or not.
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
     * Check if a driver with the given email address exists.
     *
     * @param email The email address of the driver to check.
     * @return Response indicating whether the driver exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSEMAIL)
    public Response exists(@QueryParam("email") String email) {
        if (email.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.exists(email);
    }

    /**
     * Get the count of drivers.
     *
     * @return Response containing the count of drivers.
     */
    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        return client.count();
    }

    /**
     * Search for drivers based on the provided request data.
     *
     * @param dtoRequest The request data for searching drivers.
     * @return Response containing a list of drivers matching the search criteria.
     */
    @POST
    @Path(Paths.RelativePaths.SEARCH)
    public Response searchQuery(@RequestBody DriverDTORequest dtoRequest) {
        return client.searchQuery(dtoRequest);
    }
}
