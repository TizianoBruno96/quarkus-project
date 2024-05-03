package service.interfaces;

import controller.utils.Paths;
import dto.forms.CityConnectForm;
import dto.request.CityDTORequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 * REST client interface for interacting with the City resource.
 */
@Path(Paths.AbsolutePaths.CITY)
@RegisterRestClient
public interface ICityClient {

    /**
     * Save a new city.
     *
     * @param dtoRequest The request data for the new city.
     * @return Response indicating success or failure.
     */
    @POST
    @Path(Paths.RelativePaths.SAVE)
    Response save(@RequestBody CityDTORequest dtoRequest);

    /**
     * Update an existing city.
     *
     * @param dtoRequest The updated data for the city.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    Response update(@RequestBody CityDTORequest dtoRequest);

    /**
     * Delete a city by its ID.
     *
     * @param id The ID of the city to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    Response deleteByID(@QueryParam("id") long id);

    /**
     * Delete a city by its CAP code.
     *
     * @param cap The CAP code of the city to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETECAP)
    Response deleteByCap(@QueryParam("cap") String cap);

    /**
     * Find a city by its ID.
     *
     * @param id The ID of the city to find.
     * @return Response containing the found city data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDID)
    Response findById(@QueryParam("id") long id);

    /**
     * Find a city by its CAP code.
     *
     * @param cap The CAP code of the city to find.
     * @return Response containing the found city data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDCAP)
    Response findByPlate(@QueryParam("cap") String cap);

    /**
     * Retrieve all cities.
     *
     * @return Response containing a list of all cities.
     */
    @GET
    @Path(Paths.RelativePaths.FIND)
    Response findAll();

    /**
     * Connect a city to a driver.
     *
     * @param connectForm The form containing connection information.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.CONNECT)
    Response connect(@RequestBody CityConnectForm connectForm);

    /**
     * Remove a driver from a city.
     *
     * @param connectForm The form containing disconnection information.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.REMOVE)
    Response remove(@RequestBody CityConnectForm connectForm);

    /**
     * Check if a city with the given ID exists.
     *
     * @param id The ID of the city to check.
     * @return Response indicating whether the city exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    Response exists(@QueryParam("id") long id);

    /**
     * Check if a city with the given CAP code exists.
     *
     * @param cap The CAP code of the city to check.
     * @return Response indicating whether the city exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSEMAIL)
    Response exists(@QueryParam("cap") String cap);

    /**
     * Get the count of cities.
     *
     * @return Response containing the count of cities.
     */
    @GET
    @Path(Paths.RelativePaths.COUNT)
    Response count();

    /**
     * Search for cities based on the provided request data.
     *
     * @param dtoRequest The request data for searching cities.
     * @return Response containing a list of cities matching the search criteria.
     */
    @POST
    @Path(Paths.RelativePaths.SEARCH)
    Response searchQuery(@RequestBody CityDTORequest dtoRequest);
}
