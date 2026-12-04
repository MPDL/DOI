package de.mpg.mpdl.doxi.rest.exceptionMapper;

import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotAuthorizedException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ForbiddenMapper implements ExceptionMapper<ForbiddenException> {
  @Override
  public Response toResponse(ForbiddenException exception) {
    return Response.status(Status.UNAUTHORIZED).entity(exception.getMessage())
        .header("WWW-Authenticate", "Basic realm=\"Please provide username and password\"").build();
  }
}
