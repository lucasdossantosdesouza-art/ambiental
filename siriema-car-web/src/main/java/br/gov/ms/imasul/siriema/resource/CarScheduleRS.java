package br.gov.ms.imasul.siriema.resource;

import br.gov.ms.imasul.siriema.schedule.CARSchedule;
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
 * Exposição do servião CARScheduler como um recurso REST para
 * execução por parte do agendador padrão do AMBIENTAL.
 * @author rflorence
 *
 */
@Path("/carscheduler")
public class CarScheduleRS implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static Logger log = Logger.getLogger(CarScheduleRS.class);
	
	private static final String CARSCHEDULE_JNDI_PATH = "java:app/siriema-car/CARSchedule";
	
	private CARSchedule schedule;
	
	private static String DEFAULT_PATH_STRING = "/api/integracao-sicar/sicar";
	
	public CarScheduleRS(){
		try {
			schedule = (CARSchedule) new InitialContext().lookup(CARSCHEDULE_JNDI_PATH);
		} catch (NamingException e) {
			log.error("Ocorreu um erro ao buscar o servião [CARScheduler]",e);
		}
	}
	
	@Path("atualizarsituacaopagamento")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runAtualizarSituacaoPagamento(){
		try {
			schedule.atualizarSituacaoPagamento();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}
	
	@Path("verificarpendenciavencida")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificarPendenciaVencida(){
		try {
			schedule.verificarPendenciaVencida();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}
	
	@Path("verificaoficiopendenciavencido")
	@GET
	@Produces(MediaType.APPLICATION_JSON) 
	public Response runVerificaOficioPendenciaVencido(){
		try {
			schedule.verificarOficioPendenciaVencido();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}

	@Path("verificarPrazoTituloCotasEMatricula")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificarPrazoTituloCotasEMatricula(){
		try {
			schedule.verificarPrazoTituloCotasEMatricula();
			return Response.status(200).build();
		} catch (Exception e) {
			e.printStackTrace();
			return Response.serverError().build();
		}
	}

	@Path("atualizasituacaopendenciacompensacao")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runAtualizaSituacaoPendenciaCompensacao(){
		try {
			schedule.atualizaSituacaoPendenciaCompensacao();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}

	@Path("enviacarscanceladosicar")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runAtualizaCarsCanceladoSicar(){
		try {
			schedule.atualizaCarsCanceladosSicar();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}
	@Path("verificaprazopendenciadocumentaltcraedoador")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificaPrazoPendenciaDocumentalTcraeDoador(){
		try {
			schedule.verificaPrazoPendenciaDocumentalTcraeDoador();
			return Response.status(200).build();
		} catch (Exception e) {
			e.printStackTrace();
			return Response.serverError().build();
		}
	}

    @Path("verificaprazopendenciadocumentaltcraebeneficiario")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response runVerificaPrazoPendenciaDocumentalTcraeBeneficiario(){
        try {
            schedule.verificaPrazoPendenciaDocumentalTcraeBeneficiario();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }


	@Path("verificarPrazoTermoCompensacaoEMatricula")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificarPrazoTermoCompensacaoEMatricula(){
		try {
			schedule.verificarPrazoTermoCompensacaoEMatricula();
			return Response.status(200).build();
		} catch (Exception e) {
			e.printStackTrace();
			return Response.serverError().build();
		}
	}

	@Path("verificarPrazoTermoCancelamentoTcrae")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificarPrazoTermoCancelamentoTcrae(){
		try {
			schedule.verificarPrazoTermoCancelamentoTcrae();
			return Response.status(200).build();
		} catch (Exception e) {
			e.printStackTrace();
			return Response.serverError().build();
		}
	}

	@Path("verificareativacaocar")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificacaoCarsSuspensos(){
		try {
			schedule.verificaCarsSuspensosAndOficiosPendencia();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}

	@Path("verificacaocarsuspensosamaisdeUmAno")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificacaoCarSuspensosAMaisdeUmAno(){
		try {
			schedule.verificacaoCarSuspensosAMaisdeUmAno();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}

	@Path("verificaprazoaverbacaotermotransferenciacotas")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVerificaPrazoAverbacaoTermoTransferenciaCotas(){
		try {
			schedule.verificaPrazoAverbacaoTermoTransferenciaCotas();
			return Response.status(200).build();
		} catch (Exception e) {
			e.printStackTrace();
			return Response.serverError().build();
		}
	}
}
