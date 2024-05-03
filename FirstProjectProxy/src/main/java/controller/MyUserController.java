package controller;

import controller.utils.Paths;
import controller.utils.ResponseFactory;
import dto.request.MyUserDTORequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import service.client.MyUserClient;

import static controller.utils.ResponseFactory.ResponseType.BAD_REQUEST;
import static controller.utils.ResponseFactory.ResponseType.OK;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.USER)
public class MyUserController {

    @Inject
    private MyUserClient client;

    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody MyUserDTORequest dtoRequest) {
        if(dtoRequest.getName().isBlank() || dtoRequest.getSurname().isBlank() || dtoRequest.getEmail().isBlank() || dtoRequest.getUsername().isBlank() || dtoRequest.getPassword().isBlank() || dtoRequest.getRoles().isEmpty()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.save(dtoRequest);
    }

    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody MyUserDTORequest dtoRequest) {
        if(dtoRequest.getName().isBlank() || dtoRequest.getSurname().isBlank() || dtoRequest.getEmail().isBlank() || dtoRequest.getUsername().isBlank() || dtoRequest.getPassword().isBlank() || dtoRequest.getRoles().isEmpty()) {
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

    @DELETE
    @Path(Paths.RelativePaths.DELETEEMAIL)
    public Response deleteByEmail(@QueryParam("email") String email) {
        if (email.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteByEmail(email);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETEUSERNAME)
    public Response deleteByUsername(@QueryParam("username") String username) {
        if (username.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.deleteByUsername(username);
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
    @Path(Paths.RelativePaths.FINDEMAIL)
    public Response findByEmail(@QueryParam("email") String email) {
        if (email.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.findByEmail(email);
    }

    @GET
    @Path(Paths.RelativePaths.FINDUSERNAME)
    public Response findByUsername(@QueryParam("username") String username) {
        if (username.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.findByUsername(username);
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
    @Path(Paths.RelativePaths.EXISTSEMAIL)
    public Response existsEmail(@QueryParam("email") String email) {
        if (email.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.existsEmail(email);
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSUSERNAME)
    public Response existsUsername(@QueryParam("username") String username) {
        if (username.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.existsUsername(username);
    }

    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        return client.count();
    }

    @GET
    @Path(Paths.RelativePaths.CHECK)
    public Response checkPassword(@QueryParam("email") String email, @QueryParam("password") String password) {
        if (email.isBlank() || password.isBlank()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.checkPassword(email, password);
    }

    @POST
    @Path(Paths.RelativePaths.SEARCH)
    public Response searchQuery(@RequestBody MyUserDTORequest dtoRequest) {
        if(dtoRequest.getName().isBlank() || dtoRequest.getSurname().isBlank() || dtoRequest.getEmail().isBlank() || dtoRequest.getUsername().isBlank() || dtoRequest.getPassword().isBlank() || dtoRequest.getRoles().isEmpty()) {
            return ResponseFactory.getResponse(BAD_REQUEST);
        }

        return client.searchQuery(dtoRequest);
    }
}
