package mr.univ.boutique.web.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.OffsetDateTime;

/** Une règle métier refusée par le domaine (IllegalArgumentException) devient une erreur 400, pas une erreur 500. */
@Provider
public class InvalidRequestMapper implements ExceptionMapper<IllegalArgumentException> {

    @Override
    public Response toResponse(IllegalArgumentException e) {
        ApiError body = new ApiError(400, "INVALID_REQUEST", e.getMessage(), OffsetDateTime.now().toString());
        return Response.status(Response.Status.BAD_REQUEST)
                .type(MediaType.APPLICATION_JSON)
                .entity(body)
                .build();
    }
}
