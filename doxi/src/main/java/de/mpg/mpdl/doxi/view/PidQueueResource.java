package de.mpg.mpdl.doxi.view;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

import org.glassfish.jersey.server.mvc.Template;

@Path("pidqueue")
public class PidQueueResource {

  @GET
  @Template(name = "/viewPidQueueDB.html.mustache")
  @RolesAllowed("admin")
  public ViewPidQueueDB viewPidQueueDB() {
    return new ViewPidQueueDB();
  }
}
