package service.client;

import dto.request.MyUserDTORequest;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.resteasy.reactive.ClientWebApplicationException;
import service.interfaces.IMyUserClient;

@ApplicationScoped
public class MyUserClient {

    @Inject
    @RestClient
    private IMyUserClient restClient;

    public Response save(MyUserDTORequest dtoRequest) {
        try {
            return restClient.save(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response update(MyUserDTORequest dtoRequest) {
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

    public Response deleteByEmail(String email) {
        try {
            return restClient.deleteByEmail(email);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response deleteByUsername(String username) {
        try {
            return restClient.deleteByUsername(username);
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

    public Response findByEmail(String email) {
        try {
            return restClient.findByEmail(email);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response findByUsername(String username) {
        try {
            return restClient.findByUsername(username);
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

    public Response existsEmail(String email) {
        try {
            return restClient.existsEmail(email);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response existsUsername(String username) {
        try {
            return restClient.existsUsername(username);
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

    public Response searchQuery(MyUserDTORequest dtoRequest) {
        try {
            return restClient.searchQuery(dtoRequest);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }

    public Response checkPassword(String email, String password) {
        try {
            return restClient.checkPassword(email, password);
        } catch (ClientWebApplicationException e) {
            return e.getResponse();
        }
    }
}
