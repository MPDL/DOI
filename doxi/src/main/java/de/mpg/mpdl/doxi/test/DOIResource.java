package de.mpg.mpdl.doxi.test;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

import de.mpg.mpdl.doxi.exception.DoxiException;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@Path("")
@OpenAPIDefinition(
		info = @Info(
					title="Test Rest API"
				),
		servers = @Server(
					url = "/doxi"
				)
)
public class DOIResource {
	
	@Operation(summary = "Test")
	@Path("")
	@GET
	@Produces(MediaType.TEXT_PLAIN)
	public Response getTestResponse() throws DoxiException {
		
		return Response.status(Status.OK).entity("Hello World").build();
	}

	
}
