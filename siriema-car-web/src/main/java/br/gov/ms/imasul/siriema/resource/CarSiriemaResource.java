package br.gov.ms.imasul.siriema.resource;

import br.gov.ms.imasul.siriema.service.CarSiriemaService;
import org.apache.log4j.Logger;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.io.Serializable;

@Path("/car")
public class CarSiriemaResource implements Serializable {

    private static final long serialVersionUID = 1L;

    private static Logger log = Logger.getLogger(CarSiriemaResource.class);

    private CarSiriemaService carSiriemaService;
    private static final String CAR_SIRIEMA_RESOURCE_JNDI_PATH = "java:app/siriema-car/CarSiriemaService";

    public CarSiriemaResource(){
        try {
            carSiriemaService = (CarSiriemaService) new InitialContext().lookup(CAR_SIRIEMA_RESOURCE_JNDI_PATH);
        } catch (NamingException e) {
            log.error("Ocorreu um erro ao buscar o serviço [CarSiriemaResource]",e);
        }
    }

    @Path("atualizarcarconflito/{idcar}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response runAtualizarCARConflitoPerimetro(@PathParam("idcar") Integer idcar) {
        try {
            log.info("RECEBEU REQUISIÇÃO PARA ATUALIZAÇÃO DE CONFLITO DE PERIMETRO -> ID CAR:" + idcar);
            if(idcar != null) {
                carSiriemaService.atualizarCARConflitoPerimetro(idcar);
                return Response.status(200).build();
            }
            return Response.status(400).build();
        } catch (Exception e) {
            log.error("Ocorreu um erro ao atualizar car de id:" + idcar + " conflito de perimetro ->", e.getCause());
            return Response.serverError().build();
        }
    }
}
