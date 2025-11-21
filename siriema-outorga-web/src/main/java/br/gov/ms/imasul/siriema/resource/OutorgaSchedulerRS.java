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

import br.gov.ms.imasul.siriema.schedule.OutorgaSchedule;

@Path("/outorgascheduler")
public class OutorgaSchedulerRS  implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static Logger log = Logger.getLogger(OutorgaSchedulerRS.class);
	
	
	private OutorgaSchedule schedule;
	
	private static final String OUTORGASCHEDULE_JNDI_PATH = "java:app/siriema-outorga/OutorgaSchedule";

	public OutorgaSchedulerRS (){
		try {
			schedule = (OutorgaSchedule) new InitialContext().lookup(OUTORGASCHEDULE_JNDI_PATH);
		} catch (NamingException e) {
			log.error("Ocorreu um erro ao buscar o serviço [OutorgaSchedule]",e);
		} 
	}

	@Path("/verificaoutorgaboletopago")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificaOutorgaBoletoPago(){
		try {
			schedule.verificaOutorgaBoletoPago();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}
	
	@Path("/verificaoutorgasempagamento")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificaOutorgaSemPagamento(){
		try {
			schedule.verificaOutorgaSemPagamento();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}
	
	@Path("/verificaroficiopendenciavencido")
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

    @Path("/verificaOutorgasAndPortariasVencidas")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response runVerificaPortarias(){
        try {
            schedule.initVerificadorOutorga();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }

	@Path("/verificaOutorgasDentroPrazoRenovacao")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificaOutorgasDentroPrazoRenovacao(){
		try {
			schedule.verificaPrazoVencimentoProcessoOutorga();
			return Response.status(200).build();
		} catch (Exception e) {
			e.printStackTrace();
			return Response.serverError().build();
		}
	}

	@Path("/verificaOutorgasforadoprazopendenciadocumental")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificaOutorgasForaDoPrazoPendenciaDocumental(){
		try {
			schedule.verificaOutorgasForaDoPrazoPendenciaDocumental();
			return Response.status(200).build();
		} catch (Exception e) {
			e.printStackTrace();
			return Response.serverError().build();
		}
	}
}
