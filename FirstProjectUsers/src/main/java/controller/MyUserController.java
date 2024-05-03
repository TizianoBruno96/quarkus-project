package controller;

import controller.utils.Paths;
import controller.utils.ResponseFactory;
import entity.dto.request.MyUserDTORequest;
import entity.dto.response.MyUserDTOResponse;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import service.interfaces.IMyUserService;

import java.util.List;

import static controller.utils.ResponseFactory.ResponseType.*;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.USER)
public class MyUserController {

    @Inject
    IMyUserService userService;

    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody MyUserDTORequest dtoRequest) {

        String message;

        try {
            userService.save(dtoRequest);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Utente salvato correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody MyUserDTORequest dtoRequest) {

        String message;

        try {
            userService.update(dtoRequest);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Utente salvato correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteById(@QueryParam("id") long id) {
        String message;

        if (!userService.delete(id)) {
            message = "Errore nella rimozione dell'utente";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Utente rimosso correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETEEMAIL)
    public Response deleteByEmail(@QueryParam("email") String email) {
        String message;

        if (!userService.deleteEmail(email)) {
            message = "Errore nella rimozione dell'utente";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Utente rimosso correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETEUSERNAME)
    public Response deleteByUsername(@QueryParam("username") String username) {
        String message;

        if (!userService.deleteUsername(username)) {
            message = "Errore nella rimozione dell'utente";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Utente rimosso correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response findById(@QueryParam("id") long id) {
        try {
            MyUserDTOResponse response = userService.find(id);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    @GET
    @Path(Paths.RelativePaths.FINDEMAIL)
    public Response findByEmail(@QueryParam("email") String email) {
        try {
            MyUserDTOResponse response = userService.findByEmail(email);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    @GET
    @Path(Paths.RelativePaths.FINDUSERNAME)
    public Response findByUsername(@QueryParam("username") String username) {
        try {
            MyUserDTOResponse response = userService.findByUsername(username);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        try {
            List<MyUserDTOResponse> responses = userService.findAll();
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    public Response exists(@QueryParam("id") long id) {
        String message;

        if (!userService.exists(id)) {
            message = "L'utente non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "L'utente esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSEMAIL)
    public Response existsEmail(@QueryParam("email") String email) {
        String message;

        if (!userService.existsByEmail(email)) {
            message = "L'utente non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "L'utente esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSUSERNAME)
    public Response existsUsername(@QueryParam("username") String username) {
        String message;

        if (!userService.existsByUsername(username)) {
            message = "L'utente non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "L'utente esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        String message = "Numero di utenti: " + userService.count();
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.CHECK)
    public Response checkPassword(@QueryParam("email") String email, @QueryParam("password") String password) {
        if (!userService.existsByEmail(email)) {
            return ResponseFactory.getResponse(BAD_REQUEST, "L'utente non esiste");
        }
        boolean response = userService.checkPassword(email, password);
        return ResponseFactory.getResponse(OK, response);
    }

    @POST
    @Path(Paths.RelativePaths.SEARCH)
    public Response searchQuery(@RequestBody MyUserDTORequest dtoRequest) {
        try {
            List<MyUserDTOResponse> responses = userService.searchQuery(dtoRequest);
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(NOT_FOUND, e.getMessage());
        }
    }
}
