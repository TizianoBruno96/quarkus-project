package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

/**
 * JAX-RS Resource Class for Greetings.
 */
@Path("/hello")
public class GreetingResource {

    /**
     * Get greeting from Tiziano Bruno.
     *
     * @return Greeting message.
     */
    @GET
    @Path("/tiziano")
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello world from the restful program created by Tiziano Bruno";
    }

    /**
     * Get greeting from Glauco Russo.
     *
     * @return Greeting message.
     */
    @GET
    @Path("/glauco")
    @Produces(MediaType.TEXT_PLAIN)
    public String glauco() {
        return "Hello world from the restful program created by Glauco Russo";
    }

    /**
     * Get custom greeting based on the provided name.
     *
     * @param name The name for a custom greeting.
     * @return Custom greeting message.
     */
    @GET
    @Path("/any")
    @Produces(MediaType.TEXT_PLAIN)
    public String tutti(@QueryParam("name") String name) {
        return "Hello world from the restful program created by " + name;
    }

    //TODO spacchettare il servizio in un microservizio per ogni tabella
}