package service.client;

import dto.forms.RoleConnectForm;
import dto.request.RoleDTORequest;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.resteasy.reactive.ClientWebApplicationException;
import service.interfaces.IRoleClient;

@ApplicationScoped
public class RoleClient {

    @Inject
    @RestClient
    private IRoleClient restClient;

    public Response save(RoleDTORequest dtoRequest) {
        try {
            return restClient.save(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response update(RoleDTORequest dtoRequest) {
        try {
            return restClient.update(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response deleteById(long id) {
        try {
            return restClient.deleteById(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response deleteByName (String name) {
        try {
            return restClient.deleteByName(name);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response findById(long id) {
        try {
            return restClient.findById(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response findByName(String name) {
        try {
            return restClient.findByName(name);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response findAll() {
        try {
            return restClient.findAll();
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response exists(long id) {
        try {
            return restClient.exists(id);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response exists(String name) {
        try {
            return restClient.exists(name);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response connect(RoleConnectForm connectForm) {
        try {
            return restClient.connect(connectForm);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response remove(RoleConnectForm connectForm) {
        try {
            return restClient.remove(connectForm);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response count() {
        try {
            return restClient.count();
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }
}
