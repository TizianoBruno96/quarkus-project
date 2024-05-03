package controller;

import controller.utils.Paths;
import controller.utils.ResponseFactory;
import dto.forms.RoleConnectForm;
import dto.request.RoleDTORequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import service.client.RoleClient;

import static controller.utils.ResponseFactory.ResponseType.BAD_REQUEST;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.ROLE)
public class RoleController {

    @Inject
    private RoleClient client;

    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody RoleDTORequest dtoRequest) {
        if(dtoRequest.getName().isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.save(dtoRequest);
    }

    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody RoleDTORequest dtoRequest) {
        if(dtoRequest.getName().isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.update(dtoRequest);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteById(@QueryParam("id") long id) {
        if(id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteById(id);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETENAME)
    public Response deleteByName(@QueryParam("name") String name) {
        if(name.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteByName(name);
    }

    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response findById(@QueryParam("id") long id) {
        if(id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.findById(id);
    }

    @GET
    @Path(Paths.RelativePaths.FINDNAME)
    public Response findByName(@QueryParam("name") String name) {
        if(name.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.findByName(name);
    }

    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        return client.findAll();
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    public Response exists(@QueryParam("id") long id) {
        if(id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.exists(id);
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSNAME)
    public Response exists(@QueryParam("name") String name) {
        if(name.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.exists(name);
    }

    @PUT
    @Path(Paths.RelativePaths.CONNECT)
    public Response connect(@RequestBody RoleConnectForm connectForm) {
        if(connectForm.getRoles().isEmpty() || connectForm.getUsernames().isEmpty()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.connect(connectForm);
    }

    @PUT
    @Path(Paths.RelativePaths.REMOVE)
    public Response remove(@RequestBody RoleConnectForm connectForm) {
        if(connectForm.getRoles().isEmpty() || connectForm.getUsernames().isEmpty()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.remove(connectForm);
    }

    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        return client.count();
    }
}
