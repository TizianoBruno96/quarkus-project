package controller;

import controller.utils.Paths;
import controller.utils.ResponseFactory;
import dto.request.UserProfileDTORequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import service.client.UserProfileClient;

import static controller.utils.ResponseFactory.ResponseType.BAD_REQUEST;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.USERPROFILE)
public class UserProfileController {

    @Inject
    private UserProfileClient client;

    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody UserProfileDTORequest dtoRequest) {
        if (dtoRequest.getUserID() <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.save(dtoRequest);
    }

    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody UserProfileDTORequest dtoRequest) {
        if (dtoRequest.getUserID() <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.update(dtoRequest);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteById(@QueryParam("id") long id) {
        if (id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteById(id);
    }

    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response findById(@QueryParam("id") long id) {
        if (id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.findById(id);
    }

    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        return client.findAll();
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    public Response exists(@QueryParam("id") long id) {
        if (id <= 0) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.exists(id);
    }

    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        return client.count();
    }
}
