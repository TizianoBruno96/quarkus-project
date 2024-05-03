package service.interfaces;

import controller.utils.Paths;
import dto.forms.CarConnectForm;
import dto.request.CarDTORequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

/**
 * REST client interface for interacting with the Car resource.
 */
@Path(Paths.AbsolutePaths.CAR)
@RegisterRestClient
public interface ICarClient {

    /**
     * Save a new car.
     *
     * @param dtoRequest The request data for the new car.
     * @return Response indicating success or failure.
     */
    @POST
    @Path(Paths.RelativePaths.SAVE)
    Response save(@RequestBody CarDTORequest dtoRequest);

    /**
     * Update an existing car.
     *
     * @param dtoRequest The updated data for the car.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    Response update(@RequestBody CarDTORequest dtoRequest);

    /**
     * Delete a car by its ID.
     *
     * @param id The ID of the car to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    Response deleteById(@QueryParam("id") long id);

    /**
     * Delete a car by its plate.
     *
     * @param plate The plate of the car to delete.
     * @return Response indicating success or failure.
     */
    @DELETE
    @Path(Paths.RelativePaths.DELETEPLATE)
    Response deleteByPlate(@QueryParam("plate") String plate);

    /**
     * Find a car by its ID.
     *
     * @param id The ID of the car to find.
     * @return Response containing the found car data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDID)
    Response findById(@QueryParam("id") long id);

    /**
     * Find a car by its plate.
     *
     * @param plate The plate of the car to find.
     * @return Response containing the found car data.
     */
    @GET
    @Path(Paths.RelativePaths.FINDPLATE)
    Response findByPlate(@QueryParam("plate") String plate);

    /**
     * Retrieve all cars.
     *
     * @return Response containing a list of all cars.
     */
    @GET
    @Path(Paths.RelativePaths.FIND)
    Response findAll();

    /**
     * Connect a car to a driver.
     *
     * @param connectForm The form containing connection information.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.CONNECT)
    Response connect(@RequestBody CarConnectForm connectForm);

    /**
     * Remove a driver from multiple cars.
     *
     * @param plates List of plates for cars to disconnect from the driver.
     * @return Response indicating success or failure.
     */
    @PUT
    @Path(Paths.RelativePaths.REMOVE)
    Response remove(@RequestBody List<String> plates);

    /**
     * Check if a car with the given ID exists.
     *
     * @param id The ID of the car to check.
     * @return Response indicating whether the car exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    Response exists(@QueryParam("id") long id);

    /**
     * Check if a car with the given plate exists.
     *
     * @param plate The plate of the car to check.
     * @return Response indicating whether the car exists or not.
     */
    @GET
    @Path(Paths.RelativePaths.EXISTSPLATE)
    Response exists(@QueryParam("plate") String plate);

    /**
     * Get the count of cars.
     *
     * @return Response containing the count of cars.
     */
    @GET
    @Path(Paths.RelativePaths.COUNT)
    Response count();

    /**
     * Search for cars based on the provided request data.
     *
     * @param dtoRequest The request data for searching cars.
     * @return Response containing a list of cars matching the search criteria.
     */
    @POST
    @Path(Paths.RelativePaths.SEARCH)
    Response searchQuery(@RequestBody CarDTORequest dtoRequest);
}
