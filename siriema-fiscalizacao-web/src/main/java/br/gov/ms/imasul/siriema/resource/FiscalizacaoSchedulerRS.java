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

import br.gov.ms.imasul.siriema.schedule.AutoInfracaoJob;

@Path("/fiscalizacaoscheduler")
public class FiscalizacaoSchedulerRS implements Serializable {

	private AutoInfracaoJob job;
	private static Logger log = Logger.getLogger(FiscalizacaoSchedulerRS.class);
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final String AUTOINFRACAOJOB_JNDI_PATH = "java:app/siriema-fiscalizacao/AutoInfracaoJob";

	
	public FiscalizacaoSchedulerRS (){
		try {
			job = (AutoInfracaoJob) new InitialContext().lookup(AUTOINFRACAOJOB_JNDI_PATH);
		} catch (NamingException e) {
			log.error("Ocorreu um erro ao buscar o serviço [AutoInfracaoJob]",e);
		} 
	}
	
	@Path("/atualizasituacaopagamento")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runAtualizaSituacaoPagamento(){
		try {
			job.atualizaSituacaoPagamento();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}
}
