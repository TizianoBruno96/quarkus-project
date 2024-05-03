package org.acme.controller.utils;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Utility class for generating standardized JAX-RS responses based on different response types.
 */
public class ResponseFactory {

    /**
     * Get a JAX-RS response based on the specified response type.
     *
     * @param response The type of response to generate.
     * @param args     Additional arguments to customize the response.
     * @return JAX-RS Response object.
     */
    public static Response getResponse(ResponseType response, Object... args) {
        return switch (response) {
            case BAD_REQUEST: {
                if (args.length > 0 && args[0] instanceof String message) {
                    yield badParameters(message);
                } else yield badParametersDefault();
            }

            case OK: {
                if (args.length > 0 && args[0] instanceof String message) {
                    yield ok(message);
                } else if (args.length > 0) yield ok(args[0]);
                yield defaultResponse();
            }

            case CUSTOM:
                yield custom(args);

            case NOT_FOUND: {
                if (args.length > 0 && args[0] instanceof String message) {
                    yield notFound(message);
                } else if (args.length > 0) yield notFound(args[0]);

                yield defaultResponse();
            }
        };
    }

    private static Response badParametersDefault() {
        Response.Status status = Response.Status.BAD_REQUEST;
        String message = "Inserisci i parametri corretti";

        return Response.status(status)
                .entity(message)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }

    private static Response badParameters(String message) {
        Response.Status status = Response.Status.BAD_REQUEST;

        return Response.status(status)
                .entity(message)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }

    private static Response ok(String message) {
        return Response.ok(message)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }

    private static Response ok(Object object) {
        return Response.ok(object).build();
    }

    private static Response custom(Object... args) {
        if (args.length == 0) {
            return defaultResponse();
        }

        Response.Status status = Response.Status.BAD_REQUEST;
        MediaType type = MediaType.APPLICATION_JSON_TYPE;
        Object entity = "Errore di creazione della risposta";

        for (Object arg : args) {
            if (arg instanceof Response.Status status1) {
                status = status1;
            } else if (arg instanceof MediaType type1) {
                type = type1;
            } else entity = arg;
        }

        return Response.status(status)
                .entity(entity)
                .type(type)
                .build();
    }

    private static Response defaultResponse() {
        Response.Status status = Response.Status.BAD_REQUEST;
        String message = "Errore di creazione della risposta";

        return Response.status(status)
                .entity(message)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }

    private static Response notFound(String arg) {
        Response.Status status = Response.Status.NOT_FOUND;

        return Response.status(status)
                .entity(arg)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }

    private static Response notFound(Object arg) {
        Response.Status status = Response.Status.NOT_FOUND;

        return Response.status(status)
                .entity(arg)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }

    /**
     * Enum representing different response types.
     */
    public enum ResponseType {BAD_REQUEST, OK, CUSTOM, NOT_FOUND}
}