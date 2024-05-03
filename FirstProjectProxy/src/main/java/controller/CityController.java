package controller;

import controller.utils.Paths;
import controller.utils.ResponseFactory;
import dto.forms.CityConnectForm;
import dto.request.CityDTORequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import service.client.CityClient;

import static controller.utils.ResponseFactory.ResponseType.BAD_REQUEST;

/**
 * RESTful controller for handling City-related operations.
 */
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.CITY)
public class CityController {

    @Inject
    private CityClient client;

    /**
     * Save a new city.
     *
     * @param dtoRequest The request data for the new city.
     * @return Response indicating success or failure.
     */
    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody CityDTORequest dtoRequest) {
        if (dtoRequest.getName().isBlank() || dtoRequest.getCap().isBlank() || dtoRequest.getPresidentName().isBlank() || dtoRequest.getPopulation() <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.save(dtoRequest);
    }

    /**
     * Update an existing city.
     *
     * @param dtoRequest The updated data for the city.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody CityDTORequest dtoRequest) {
        if (dtoRequest.getName().isBlank() || dtoRequest.getCap().isBlank() || dtoRequest.getPresidentName().isBlank() || dtoRequest.getPopulation() <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.update(dtoRequest);
    }

    /**
     * Delete a city by its ID.
     *
     * @param id The ID of the city to delete.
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
     * Delete a city by its CAP (Postal Code).
     *
     * @param cap The CAP of the city to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETECAP)
    public Response deleteByCap(@QueryParam("cap") String cap) {
        if (cap.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteByCap(cap);
    }

    /**
     * Find a city by its ID.
     *
     * @param id The ID of the city to find.
     * @return Response containing the found city data.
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
     * Find a city by its CAP (Postal Code).
     *
     * @param cap The CAP of the city to find.
     * @return Response containing the found city data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDCAP)
    public Response findByCap(@QueryParam("cap") String cap) {

        if (cap.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.findByPlate(cap);
    }

    /**
     * Retrieve all cities.
     *
     * @return Response containing a list of all cities.
     */
    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        return client.findAll();
    }

    /**
     * Connect cities based on the provided form data.
     *
     * @param connectForm The form data for connecting cities.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.CONNECT)
    public Response connect(@RequestBody CityConnectForm connectForm) {

        if (connectForm.getCaps().isEmpty() || connectForm.getEmails().isEmpty()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.connect(connectForm);
    }

    /**
     * Remove connections between cities based on the provided form data.
     *
     * @param connectForm The form data for removing connections between cities.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.REMOVE)
    public Response remove(@RequestBody CityConnectForm connectForm) {

        if (connectForm.getCaps().isEmpty() || connectForm.getEmails().isEmpty()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.remove(connectForm);
    }

    /**
     * Check if a city with the given ID exists.
     *
     * @param id The ID of the city to check.
     * @return Response indicating whether the city exists or not.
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
     * Check if a city with the given CAP (Postal Code) exists.
     *
     * @param cap The CAP of the city to check.
     * @return Response indicating whether the city exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSCAP)
    public Response exists(@QueryParam("cap") String cap) {
        if (cap.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.exists(cap);
    }

    /**
     * Get the count of cities.
     *
     * @return Response containing the count of cities.
     */
    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        return client.count();
    }

    /**
     * Search for cities based on the provided request data.
     *
     * @param dtoRequest The request data for searching cities.
     * @return Response containing a list of cities matching the search criteria.
     */
    @POST
    @Path(Paths.RelativePaths.SEARCH)
    public Response searchQuery(@RequestBody CityDTORequest dtoRequest) {
        return client.searchQuery(dtoRequest);
    }
}
