package org.acme.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.controller.utils.Paths;
import org.acme.controller.utils.ResponseFactory;
import org.acme.entity.dto.request.CarDTORequest;
import org.acme.entity.dto.response.CarDTOResponse;
import org.acme.entity.forms.CarConnectForm;
import org.acme.service.interfaces.ICarService;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import java.util.List;

import static org.acme.controller.utils.ResponseFactory.ResponseType.*;

/**
 * Controller class for handling car-related RESTful endpoints.
 */
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.CAR)
public class CarController {

    @Inject
    private ICarService carService;

    /**
     * Save a new car.
     *
     * @param dtoRequest The request object containing car information.
     * @return Response indicating the success or failure of the operation.
     */
    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody CarDTORequest dtoRequest) {
        String message;

        try {
            carService.save(dtoRequest);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Auto salvata correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Update an existing car.
     *
     * @param dtoRequest The request object containing updated car information.
     * @return Response indicating the success or failure of the operation.
     */
    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody CarDTORequest dtoRequest) {
        String message;

        try {
            carService.update(dtoRequest);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Auto aggiornata correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Delete a car by ID.
     *
     * @param id The ID of the car to be deleted.
     * @return Response indicating the success or failure of the operation.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteById(@QueryParam("id") long id) {
        String message;

        if (!carService.delete(id)) {
            message = "Errore nella rimozione dell'auto";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Auto rimossa correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Delete a car by plate number.
     *
     * @param plate The plate number of the car to be deleted.
     * @return Response indicating the success or failure of the operation.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEPLATE)
    public Response deleteByPlate(@QueryParam("plate") String plate) {
        String message;

        if (!carService.delete(plate)) {
            message = "Errore nella rimozione dell'auto";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Auto rimossa correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Find a car by ID.
     *
     * @param id The ID of the car to be retrieved.
     * @return Response containing the car information if found, or indicating not found.
     */
    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response findById(@QueryParam("id") long id) {
        try {
            CarDTOResponse response = carService.find(id);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    /**
     * Find a car by plate number.
     *
     * @param plate The plate number of the car to be retrieved.
     * @return Response containing the car information if found, or indicating not found.
     */
    @GET
    @Path(Paths.RelativePaths.FINDPLATE)
    public Response findByPlate(@QueryParam("plate") String plate) {
        try {
            CarDTOResponse response = carService.find(plate);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    /**
     * Retrieve all cars.
     *
     * @return Response containing a list of all cars if available, or indicating not found.
     */
    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        try {
            List<CarDTOResponse> responses = carService.selectAllCar();
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    /**
     * Connect cars to a driver.
     *
     * @param connectForm The form containing plates and email for connecting cars to a driver.
     * @return Response indicating the success or failure of the operation.
     */
    @PUT
    @Path(Paths.RelativePaths.CONNECT)
    public Response connect(@RequestBody CarConnectForm connectForm) {
        String message;

        try {
            carService.connectToDriver(connectForm);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Auto connesse correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Remove cars from a driver.
     *
     * @param plates The list of plates for removing cars from a driver.
     * @return Response indicating the success or failure of the operation.
     */
    @PUT
    @Path(Paths.RelativePaths.REMOVE)
    public Response remove(@RequestBody List<String> plates) {
        String message;

        carService.removeDriver(plates);
        message = "Drivers rimossi correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Check if a car exists by ID.
     *
     * @param id The ID of the car to be checked.
     * @return Response indicating whether the car exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    public Response exists(@QueryParam("id") long id) {
        String message;

        if (!carService.exists(id)) {
            message = "L'auto non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "L'auto esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Check if a car exists by plate number.
     *
     * @param plate The plate number of the car to be checked.
     * @return Response indicating whether the car exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSPLATE)
    public Response exists(@QueryParam("plate") String plate) {
        String message;

        if (!carService.exists(plate)) {
            message = "L'auto non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "L'auto esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Count the total number of cars.
     *
     * @return Response containing the count of cars.
     */
    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        String message = "Numero di auto: " + carService.count();
        return ResponseFactory.getResponse(OK, message);
    }

    /**
     * Search for cars based on criteria.
     *
     * @param dtoRequest The request object containing search criteria.
     * @return Response containing a list of cars matching the criteria.
     */
    @POST
    @Path(Paths.RelativePaths.SEARCH)
    public Response searchQuery(@RequestBody CarDTORequest dtoRequest) {
        try {
            List<CarDTOResponse> responses = carService.searchQuery(dtoRequest);
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(NOT_FOUND, e.getMessage());
        }
    }
}