package controller;

import controller.utils.Paths;
import controller.utils.ResponseFactory;
import entity.dto.request.UserProfileDTORequest;
import entity.dto.response.UserProfileDTOResponse;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import service.interfaces.IUserProfileService;

import java.util.List;

import static controller.utils.ResponseFactory.ResponseType.*;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.USERPROFILE)
public class UserProfileController {

    @Inject
    IUserProfileService profileService;

    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody UserProfileDTORequest dtoRequest) {

        String message;

        try {
            profileService.save(dtoRequest);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Profilo salvato correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody UserProfileDTORequest dtoRequest) {

        String message;

        try {
            profileService.update(dtoRequest);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Profilo salvato correttamente: " + dtoRequest;
        return ResponseFactory.getResponse(OK, message);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteById(@QueryParam("id") long id) {
        String message;

        if (!profileService.delete(id)) {
            message = "Errore nella rimozione del profilo";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Profilo rimosso correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response findById(@QueryParam("id") long id) {
        try {
            UserProfileDTOResponse response = profileService.find(id);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll(@QueryParam("id") long id) {
        try {
            List<UserProfileDTOResponse> responses = profileService.findAll();
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    public Response exists(@QueryParam("id") long id) {
        String message;

        if (!profileService.exists(id)) {
            message = "L'utente non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "L'utente esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        String message = "Numero di utenti: " + profileService.count();
        return ResponseFactory.getResponse(OK, message);
    }
}
