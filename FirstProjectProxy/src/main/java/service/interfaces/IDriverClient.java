package service.interfaces;

import controller.utils.Paths;
import dto.request.DriverDTORequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 * REST client interface for interacting with the Driver resource.
 */
@Path(Paths.AbsolutePaths.DRIVER)
@RegisterRestClient
public interface IDriverClient {

    /**
     * Save a new driver.
     *
     * @param dtoRequest The request data for the new driver.
     * @return Response indicating success or failure.
     */
    @POST
    @Path(Paths.RelativePaths.SAVE)
    Response save(@RequestBody DriverDTORequest dtoRequest);

    /**
     * Update an existing driver.
     *
     * @param dtoRequest The updated data for the driver.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    Response update(@RequestBody DriverDTORequest dtoRequest);

    /**
     * Delete a driver by its ID.
     *
     * @param id The ID of the driver to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    Response deleteByID(@QueryParam("id") long id);

    /**
     * Delete a driver by its email address.
     *
     * @param email The email address of the driver to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEEMAIL)
    Response deleteByEmail(@QueryParam("email") String email);

    /**
     * Find a driver by its ID.
     *
     * @param id The ID of the driver to find.
     * @return Response containing the found driver data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDID)
    Response find(@QueryParam("id") long id);

    /**
     * Find a driver by its email address.
     *
     * @param email The email address of the driver to find.
     * @return Response containing the found driver data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDEMAIL)
    Response find(@QueryParam("email") String email);

    /**
     * Retrieve all drivers.
     *
     * @return Response containing a list of all drivers.
     */
    @GET
    @Path(Paths.RelativePaths.FIND)
    Response findAll();

    /**
     * Check if a driver with the given ID exists.
     *
     * @param id The ID of the driver to check.
     * @return Response indicating whether the driver exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    Response exists(@QueryParam("id") long id);

    /**
     * Check if a driver with the given email address exists.
     *
     * @param email The email address of the driver to check.
     * @return Response indicating whether the driver exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSEMAIL)
    Response exists(@QueryParam("email") String email);

    /**
     * Get the count of drivers.
     *
     * @return Response containing the count of drivers.
     */
    @GET
    @Path(Paths.RelativePaths.COUNT)
    Response count();

    /**
     * Search for drivers based on the provided request data.
     *
     * @param dtoRequest The request data for searching drivers.
     * @return Response containing a list of drivers matching the search criteria.
     */
    @POST
    @Path(Paths.RelativePaths.SEARCH)
    Response searchQuery(@RequestBody DriverDTORequest dtoRequest);
}
