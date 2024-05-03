package org.acme.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.controller.utils.Paths;
import org.acme.controller.utils.ResponseFactory;
import org.acme.entity.dto.request.CityDTORequest;
import org.acme.entity.dto.response.CityDTOResponse;
import org.acme.entity.forms.CityConnectForm;
import org.acme.service.interfaces.ICityService;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import java.util.List;

import static org.acme.controller.utils.ResponseFactory.ResponseType.*;

/**
 * Controller class for handling city-related RESTful endpoints.
 */
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.CITY)
public class CityController {

    @Inject
    private ICityService cityService;

    /**
     * Save a new city.
     *
     * @param dtoRequest The request object containing city information.
     * @return Response indicating the success or failure of the operation.
     */
    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody CityDTORequest dtoRequest) {
        String message;

        try {
            cityService.save(dtoRequest);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Città salvata correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Update an existing city.
     *
     * @param dtoRequest The request object containing updated city information.
     * @return Response indicating the success or failure of the operation.
     */
    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody CityDTORequest dtoRequest) {
        String message;

        try {
            cityService.update(dtoRequest);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Città aggiornata correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Delete a city by ID.
     *
     * @param id The ID of the city to be deleted.
     * @return Response indicating the success or failure of the operation.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteByID(@QueryParam("id") long id) {
        String message;

        if (!cityService.delete(id)) {
            message = "Errore nella rimozione della città";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Città rimossa correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Delete a city by CAP (Postal Code).
     *
     * @param cap The CAP of the city to be deleted.
     * @return Response indicating the success or failure of the operation.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETECAP)
    public Response deleteByCap(@QueryParam("cap") String cap) {
        String message;

        if (!cityService.delete(cap)) {
            message = "Errore nella rimozione della città";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Città rimossa correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Find a city by ID.
     *
     * @param id The ID of the city to be retrieved.
     * @return Response containing the city information if found, or indicating not found.
     */
    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response findById(@QueryParam("id") long id) {
        try {
            CityDTOResponse response = cityService.find(id);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    /**
     * Find a city by CAP (Postal Code).
     *
     * @param cap The CAP of the city to be retrieved.
     * @return Response containing the city information if found, or indicating not found.
     */
    @GET
    @Path(Paths.RelativePaths.FINDCAP)
    public Response findByPlate(@QueryParam("cap") String cap) {
        try {
            CityDTOResponse response = cityService.find(cap);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    /**
     * Retrieve all cities.
     *
     * @return Response containing a list of all cities if available, or indicating not found.
     */
    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        try {
            List<CityDTOResponse> responses = cityService.selectAllCities();
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    /**
     * Connect cities to a driver.
     *
     * @param connectForm The form containing emails and CAPs for connecting cities to a driver.
     * @return Response indicating the success or failure of the operation.
     */
    @PUT
    @Path(Paths.RelativePaths.CONNECT)
    public Response connect(@RequestBody CityConnectForm connectForm) {
        String message;

        try {
            if (!cityService.connectToDriver(connectForm)) {
                message = "Errore durante il salvataggio";
                return ResponseFactory.getResponse(BAD_REQUEST, message);
            }

            message = "Città collegate correttamente";
            return ResponseFactory.getResponse(OK, message);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    /**
     * Remove cities from a driver.
     *
     * @param connectForm The form containing emails and CAPs for removing cities from a driver.
     * @return Response indicating the success or failure of the operation.
     */
    @PUT
    @Path(Paths.RelativePaths.REMOVE)
    public Response remove(@RequestBody CityConnectForm connectForm) {
        String message;

        if (!cityService.removeToDriver(connectForm)) {
            message = "Errore durante il salvataggio";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Città scollegate correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Check if a city exists by ID.
     *
     * @param id The ID of the city to be checked.
     * @return Response indicating whether the city exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    public Response exists(@QueryParam("id") long id) {
        String message;

        if (cityService.exists(id)) {
            message = "La città esiste";
            return ResponseFactory.getResponse(OK, message);
        }

        message = "La città non esiste";
        return ResponseFactory.getResponse(NOT_FOUND, message);
    }

    /**
     * Check if a city exists by CAP (Postal Code).
     *
     * @param cap The CAP of the city to be checked.
     * @return Response indicating whether the city exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSCAP)
    public Response exists(@QueryParam("cap") String cap) {
        String message;

        if (cityService.exists(cap)) {
            message = "La città esiste";
            return ResponseFactory.getResponse(OK, message);
        }

        message = "La città non esiste";
        return ResponseFactory.getResponse(NOT_FOUND, message);
    }

    /**
     * Count the total number of cities.
     *
     * @return Response containing the count of cities.
     */
    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        long count = cityService.count();
        return ResponseFactory.getResponse(OK, count);
    }

    /**
     * Search for cities based on criteria.
     *
     * @param dtoRequest The request object containing search criteria.
     * @return Response containing a list of cities matching the criteria.
     */
    @POST
    @Path(Paths.RelativePaths.SEARCH)
    public Response searchQuery(@RequestBody CityDTORequest dtoRequest) {
        try {
            List<CityDTOResponse> responses = cityService.searchQuery(dtoRequest);
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(NOT_FOUND, e.getMessage());
        }
    }
}