package service.interfaces;

import controller.utils.Paths;
import dto.request.UserProfileDTORequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path(Paths.AbsolutePaths.USERPROFILE)
@RegisterRestClient
public interface IUserProfileClient {

    @POST
    @Path(Paths.RelativePaths.SAVE)
    Response save(@RequestBody UserProfileDTORequest dtoRequest);

    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    Response update(@RequestBody UserProfileDTORequest dtoRequest);

    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    Response deleteById(@QueryParam("id") long id);

    @GET
    @Path(Paths.RelativePaths.FINDID)
    Response findById(@QueryParam("id") long id);

    @GET
    @Path(Paths.RelativePaths.FIND)
    Response findAll();

    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    Response exists(@QueryParam("id") long id);

    @GET
    @Path(Paths.RelativePaths.COUNT)
    Response count();
}
