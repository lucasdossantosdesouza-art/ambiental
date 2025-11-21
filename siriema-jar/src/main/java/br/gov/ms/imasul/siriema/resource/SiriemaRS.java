package br.gov.ms.imasul.siriema.resource;

import com.google.common.base.Throwables;
import org.apache.log4j.Logger;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/siriemars")
public class SiriemaRS {

    private static Logger logger = Logger.getLogger(SiriemaRS.class);

    @Path("status")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response statusService(){
        try {
            return Response.status(200).build();
        } catch (Exception e) {
            logger.error(Throwables.getStackTraceAsString(e));
            return Response.status(500).build();
        }
    }

}
