package br.gov.ms.imasul.siriema.resource;

import java.io.Serializable;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.schedule.AutorizacaoAmbientalPescaSchedule;
@Path("/pescascheduler")
public class PescaSchedulerRS implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static Logger log = Logger.getLogger(PescaSchedulerRS.class);

	private AutorizacaoAmbientalPescaSchedule job;
	
	private static final String AUTORAMBIENTALPESC_JNDI_PATH = "java:app/siriema-secpesca/AutorizacaoAmbientalPescaSchedule";
	

	public PescaSchedulerRS (){
		try {
			job = (AutorizacaoAmbientalPescaSchedule) new InitialContext().lookup(AUTORAMBIENTALPESC_JNDI_PATH);
		} catch (NamingException e) {
			log.error("Ocorreu um erro ao buscar o serviço [AutoInfracaoJob]",e);
		} 
	}

	@Path("/processaboletospagos")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runProcessaBoletosPagos(){
		try {
			job.processaBoletosPagos();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}

	@Path("/processavencimentovalidade")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runProcessaVencimentoValidade(){
		try {
			job.processaVencimentoValidade();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}
}
