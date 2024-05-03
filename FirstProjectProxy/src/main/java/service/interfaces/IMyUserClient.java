package service.interfaces;

import controller.utils.Paths;
import dto.request.MyUserDTORequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path(Paths.AbsolutePaths.USER)
@RegisterRestClient
public interface IMyUserClient {

    @POST
    @Path(Paths.RelativePaths.SAVE)
    Response save(@RequestBody MyUserDTORequest dtoRequest);

    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    Response update(@RequestBody MyUserDTORequest dtoRequest);

    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    Response deleteById(@QueryParam("id") long id);

    @DELETE
    @Path(Paths.RelativePaths.DELETEEMAIL)
    Response deleteByEmail(@QueryParam("email") String email);

    @DELETE
    @Path(Paths.RelativePaths.DELETEUSERNAME)
    Response deleteByUsername(@QueryParam("username") String username);

    @GET
    @Path(Paths.RelativePaths.FINDID)
    Response findById(@QueryParam("id") long id);

    @GET
    @Path(Paths.RelativePaths.FINDEMAIL)
    Response findByEmail(@QueryParam("email") String email);

    @GET
    @Path(Paths.RelativePaths.FINDUSERNAME)
    Response findByUsername(@QueryParam("username") String username);

    @GET
    @Path(Paths.RelativePaths.FIND)
    Response findAll();

    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    Response exists(@QueryParam("id") long id);

    @GET
    @Path(Paths.RelativePaths.EXISTSEMAIL)
    Response existsEmail(@QueryParam("email") String email);

    @GET
    @Path(Paths.RelativePaths.EXISTSUSERNAME)
    Response existsUsername(@QueryParam("username") String username);

    @GET
    @Path(Paths.RelativePaths.COUNT)
    Response count();

    @POST
    @Path(Paths.RelativePaths.SEARCH)
    Response searchQuery(@RequestBody MyUserDTORequest dtoRequest);

    @GET
    @Path(Paths.RelativePaths.CHECK)
    Response checkPassword(@QueryParam("email") String email, @QueryParam("password") String password);
}
