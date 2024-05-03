package org.acme.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.controller.utils.Paths;
import org.acme.controller.utils.ResponseFactory;
import org.acme.entity.dto.request.DriverDTORequest;
import org.acme.entity.dto.response.DriverDTOResponse;
import org.acme.service.interfaces.IDriverService;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import java.util.List;

import static org.acme.controller.utils.ResponseFactory.ResponseType.*;

/**
 * Controller class for handling driver-related RESTful endpoints.
 */
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.DRIVER)
public class DriverController {

    @Inject
    IDriverService driverService;

    /**
     * Save a new driver.
     *
     * @param dtoRequest The request object containing driver information.
     * @return Response indicating the success or failure of the operation.
     */
    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody DriverDTORequest dtoRequest) {
        String message;

        try {
            driverService.save(dtoRequest);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Driver salvato correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Update an existing driver.
     *
     * @param dtoRequest The request object containing updated driver information.
     * @return Response indicating the success or failure of the operation.
     */
    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody DriverDTORequest dtoRequest) {
        String message;

        try {
            driverService.update(dtoRequest);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        driverService.update(dtoRequest);
        message = "Driver aggiornato correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Delete a driver by ID.
     *
     * @param id The ID of the driver to be deleted.
     * @return Response indicating the success or failure of the operation.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteByID(@QueryParam("id") long id) {
        String message;

        if (!driverService.delete(id)) {
            message = "Errore durante la cancellazione";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Driver eliminato correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Delete a driver by email.
     *
     * @param email The email of the driver to be deleted.
     * @return Response indicating the success or failure of the operation.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEEMAIL)
    public Response deleteByEmail(@QueryParam("email") String email) {
        String message;

        if (!driverService.delete(email)) {
            message = "Errore durante la cancellazione";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Driver eliminato correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Find a driver by ID.
     *
     * @param id The ID of the driver to be retrieved.
     * @return Response containing the driver information if found, or indicating not found.
     */
    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response find(@QueryParam("id") long id) {
        try {
            DriverDTOResponse response = driverService.find(id);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(NOT_FOUND, e.getMessage());
        }
    }

    /**
     * Find a driver by email.
     *
     * @param email The email of the driver to be retrieved.
     * @return Response containing the driver information if found, or indicating not found.
     */
    @GET
    @Path(Paths.RelativePaths.FINDEMAIL)
    public Response find(@QueryParam("email") String email) {
        try {
            DriverDTOResponse response = driverService.find(email);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(NOT_FOUND, e.getMessage());
        }
    }

    /**
     * Retrieve all drivers.
     *
     * @return Response containing a list of all drivers if available, or indicating not found.
     */
    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        try {
            List<DriverDTOResponse> responses = driverService.selectAll();
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(NOT_FOUND, e.getMessage());
        }
    }

    /**
     * Check if a driver exists by ID.
     *
     * @param id The ID of the driver to be checked.
     * @return Response indicating whether the driver exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    public Response exists(@QueryParam("id") long id) {
        String message;

        if (!driverService.exists(id)) {
            message = "Il driver non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "Il driver esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Check if a driver exists by email.
     *
     * @param email The email of the driver to be checked.
     * @return Response indicating whether the driver exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSPLATE)
    public Response exists(@QueryParam("email") String email) {
        String message;

        if (!driverService.exists(email)) {
            message = "Il driver non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "Il driver esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Count the total number of drivers.
     *
     * @return Response containing the count of drivers.
     */
    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        long count = driverService.count();
        return ResponseFactory.getResponse(OK, count);
    }

    /**
     * Search for drivers based on criteria.
     *
     * @param dtoRequest The request object containing search criteria.
     * @return Response containing a list of drivers matching the criteria.
     */
    @POST
    @Path(Paths.RelativePaths.SEARCH)
    public Response searchQuery(@RequestBody DriverDTORequest dtoRequest) {
        try {
            List<DriverDTOResponse> responses = driverService.searchQuery(dtoRequest);
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(NOT_FOUND, e.getMessage());
        }
    }
}
