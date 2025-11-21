package br.gov.ms.imasul.siriema.resource;

import br.gov.ms.imasul.siriema.schedule.OficioPendenciaLicenciamentoAmbientalSchedule;
import org.apache.log4j.Logger;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.io.Serializable;

@Path("/licenciamentoAmbientalRS")
public class LicenciamentoAmbientalSchedulerRS implements Serializable {

    private static final long serialVersionUID = 1L;
    private static Logger log = Logger.getLogger(LicenciamentoAmbientalSchedulerRS.class);

    OficioPendenciaLicenciamentoAmbientalSchedule schedule;

    private static final String OFICIO_PENDENCIA_LICENCIAMENTO_AMBIENTAL_SCHEDULE_JNDI_PATH = "java:app/siriema-ejb/OficioPendenciaLicenciamentoAmbientalSchedule";

    public LicenciamentoAmbientalSchedulerRS (){
        try {
            schedule = (OficioPendenciaLicenciamentoAmbientalSchedule) new InitialContext().lookup(OFICIO_PENDENCIA_LICENCIAMENTO_AMBIENTAL_SCHEDULE_JNDI_PATH);
        } catch (NamingException e) {
            log.error("Ocorreu um erro ao buscar o serviço [OficioPendenciaLicenciamentoAmbientalSchedule]",e);
        }
    }

    @Path("/verificarOficioPendenciaVencido")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response runVerificarOficioPendenciaVencido(){
        try {
            schedule.verificarOficioPendenciaVencido();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }

}
