package de.mpg.mpdl.doxi.view;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

import org.glassfish.jersey.server.mvc.Template;

@Path("pidcache")
public class PidCacheResource {

  @GET
  @Template(name = "/viewPidCacheDB.html.mustache")
  @RolesAllowed("admin")
  public ViewPidCacheDB viewPidCacheDB() {
    return new ViewPidCacheDB();
  }
}
