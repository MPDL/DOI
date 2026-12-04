package de.mpg.mpdl.doxi.rest.exceptionMapper;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import de.mpg.mpdl.doxi.exception.DoiAlreadyExistsException;

@Provider
public class DoiAlreadyExistsMapper implements ExceptionMapper<DoiAlreadyExistsException> {
  @Override
  public Response toResponse(DoiAlreadyExistsException exception) {
    return Response.status(Status.CONFLICT).type(MediaType.TEXT_PLAIN_TYPE)
        .entity(exception.getMessage()).build();
  }
}
