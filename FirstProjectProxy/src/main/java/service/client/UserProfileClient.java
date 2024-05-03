package service.client;

import dto.request.UserProfileDTORequest;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.resteasy.reactive.ClientWebApplicationException;
import service.interfaces.IUserProfileClient;

@ApplicationScoped
public class UserProfileClient {

    @Inject
    @RestClient
    private IUserProfileClient restClient;

    public Response save(UserProfileDTORequest dtoRequest) {
        try {
            return restClient.save(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response update(UserProfileDTORequest dtoRequest) {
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

    public Response findById(long id) {
        try {
            return restClient.findById(id);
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

    public Response count() {
        try {
            return restClient.count();
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }
}
