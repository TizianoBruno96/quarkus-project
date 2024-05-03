package controller;

import controller.utils.Paths;
import controller.utils.ResponseFactory;
import entity.dto.request.RoleDTORequest;
import entity.dto.response.RoleDTOResponse;
import entity.forms.RoleConnectForm;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import service.interfaces.IRoleService;

import java.util.List;

import static controller.utils.ResponseFactory.ResponseType.*;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path(Paths.AbsolutePaths.ROLE)
public class RoleController {

    @Inject
    IRoleService roleService;

    @POST
    @Path(Paths.RelativePaths.SAVE)
    public Response save(@RequestBody RoleDTORequest dtoRequest) {

        String message;

        try {
            roleService.save(dtoRequest);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Ruolo salvato correttamente: " + dtoRequest.getName();
        return ResponseFactory.getResponse(OK, message);
    }

    @PUT
    @Path(Paths.RelativePaths.UPDATE)
    public Response update(@RequestBody RoleDTORequest dtoRequest) {

        String message;

        try {
            roleService.update(dtoRequest);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Ruolo salvato correttamente: " + dtoRequest.getName();
        return ResponseFactory.getResponse(OK, message);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETEID)
    public Response deleteById(@QueryParam("id") long id) {
        String message;

        if (!roleService.delete(id)) {
            message = "Errore nella rimozione del ruolo";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Ruolo rimosso correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    @DELETE
    @Path(Paths.RelativePaths.DELETENAME)
    public Response deleteByName(@QueryParam("name") String name) {
        String message;

        if (!roleService.delete(name)) {
            message = "Errore nella rimozione del ruolo";
            return ResponseFactory.getResponse(BAD_REQUEST, message);
        }

        message = "Ruolo rimosso correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.FINDID)
    public Response findById(@QueryParam("id") long id) {
        try {
            RoleDTOResponse response = roleService.find(id);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    @GET
    @Path(Paths.RelativePaths.FINDNAME)
    public Response findByName(@QueryParam("name") String name) {
        try {
            RoleDTOResponse response = roleService.find(name);
            return ResponseFactory.getResponse(OK, response);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    @GET
    @Path(Paths.RelativePaths.FIND)
    public Response findAll() {
        try {
            List<RoleDTOResponse> responses = roleService.findAll();
            return ResponseFactory.getResponse(OK, responses);
        } catch (NotFoundException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSID)
    public Response exists(@QueryParam("id") long id) {
        String message;

        if (!roleService.exists(id)) {
            message = "Il ruolo non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "Il ruolo esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.EXISTSNAME)
    public Response existsbyName(@QueryParam("name") String name) {
        String message;

        if (!roleService.exists(name)) {
            message = "Il ruolo non esiste";
            return ResponseFactory.getResponse(NOT_FOUND, message);
        }

        message = "Il ruolo esiste";
        return ResponseFactory.getResponse(OK, message);
    }

    @PUT
    @Path(Paths.RelativePaths.CONNECT)
    public Response connect(@RequestBody RoleConnectForm connectForm) {
        String message;

        try {
            roleService.connect(connectForm);
        } catch (RuntimeException e) {
            return ResponseFactory.getResponse(BAD_REQUEST, e.getMessage());
        }

        message = "Auto connesse correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    @PUT
    @Path(Paths.RelativePaths.REMOVE)
    public Response remove(@RequestBody RoleConnectForm connectForm) {
        String message;

        roleService.remove(connectForm);
        message = "Drivers rimossi correttamente";
        return ResponseFactory.getResponse(OK, message);
    }

    @GET
    @Path(Paths.RelativePaths.COUNT)
    public Response count() {
        String message = "Numero di ruoli: " + roleService.count();
        return ResponseFactory.getResponse(OK, message);
    }
}
