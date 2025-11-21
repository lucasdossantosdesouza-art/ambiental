package br.gov.ms.imasul.siriema.resource;

import br.gov.ms.imasul.siriema.schedule.DAEMSSchedule;
import org.apache.log4j.Logger;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.io.Serializable;

/**
 * Exposição do serviço DAEMSSchedule como um recurso REST para
 * execução por parte do agendador padrão do AMBIENTAL.
 *
 */
@Path("/daemsscheduler")
public class DAEMSScheduleRS implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    private static Logger log = Logger.getLogger(DAEMSSchedule.class);

    private static final String CARSCHEDULE_JNDI_PATH = "java:app/siriema-car/CARSchedule";

    private DAEMSSchedule schedule;

    public DAEMSScheduleRS() {
        try {
            schedule = (DAEMSSchedule) new InitialContext().lookup(CARSCHEDULE_JNDI_PATH);
        } catch (NamingException e) {
            log.error("Ocorreu um erro ao buscar o serviço [DAEMSSchedule]",e);
        }
    }

    @Path("atualizasdaemstfrm")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response runAtualizaDAEMSTFRM(){
        try {
            schedule.atualizaDAEMSTFRM();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }
}
