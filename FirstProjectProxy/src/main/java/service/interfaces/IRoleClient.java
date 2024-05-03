package service.interfaces;

import controller.utils.Paths;
import dto.forms.RoleConnectForm;
import dto.request.RoleDTORequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path(Paths.AbsolutePaths.ROLE)
@RegisterRestClient
public interface IRoleClient {

    @POST
    @Path(Paths.RelativePaths.SAVE)
    Response save(@RequestBody RoleDTORequest dtoRequest);

    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    Response update(@RequestBody RoleDTORequest dtoRequest);

    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    Response deleteById(@QueryParam("id") long id);

    @DELETE
    @Path(Paths.RelativePaths.DELETENAME)
    Response deleteByName(@QueryParam("name") String name);

    @GET
    @Path(Paths.RelativePaths.FINDID)
    Response findById(@QueryParam("id") long id);

    @GET
    @Path(Paths.RelativePaths.FINDNAME)
    Response findByName(@QueryParam("name") String name);

    @GET
    @Path(Paths.RelativePaths.FIND)
    Response findAll();

    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    Response exists(@QueryParam("id") long id);

    @GET
    @Path(Paths.RelativePaths.EXISTSNAME)
    Response exists(@QueryParam("name") String name);

    @PUT
    @Path(Paths.RelativePaths.CONNECT)
    Response connect(@RequestBody RoleConnectForm connectForm);

    @PUT
    @Path(Paths.RelativePaths.REMOVE)
    Response remove(@RequestBody RoleConnectForm connectForm);

    @GET
    @Path(Paths.RelativePaths.COUNT)
    Response count();
}
