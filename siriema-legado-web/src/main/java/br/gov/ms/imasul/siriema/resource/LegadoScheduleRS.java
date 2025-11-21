package br.gov.ms.imasul.siriema.resource;

import java.io.Serializable;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import br.com.nexen.florestal.util.agendamento.*;

/**
 * Exposição do serviço LegadoScheduler como um recurso REST para execução por
 * parte do agendador padrão do AMBIENTAL.
 * 
 * @author rflorence
 *
 */
@Path("/legadoscheduler")
public class LegadoScheduleRS implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private JobAtualizaUAM atualizaUAM = new JobAtualizaUAM();
	private JobConfirmaPagamentoDAEMS confirmaPagamentoDAEMS = new JobConfirmaPagamentoDAEMS();
	private JobCoeficienteTMF coeficienteTMF = new JobCoeficienteTMF();
	private JobAtualizaUFERMS atualizaUFERMS = new JobAtualizaUFERMS();
	private JobVencimentoBoleto vencimentoBoleto = new JobVencimentoBoleto();
	private JobRetornoBoleto retornoBoleto = new JobRetornoBoleto();

	public LegadoScheduleRS() {
	}

	@Path("coeficientetmf")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runCoeficienteTMF() {
		try {
			coeficienteTMF.execute();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}

	@Path("buscavaloruferms")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runAtualizaUFERMS() {
		try {
			atualizaUFERMS.execute();
			return Response.status(200).build();
		} catch (Exception e) {
			e.printStackTrace();
			return Response.serverError().build();
		}
	}

	@Path("confirmapagamentodaems")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runConfirmaPagamentoDAEMS() {
		try {
			confirmaPagamentoDAEMS.execute();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}

	@Path("atualizauam")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runAtualizaUAM() {
		try {
			atualizaUAM.execute();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}

	@Path("vencimentoboleto")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response runVencimentoBoleto() {
		try {
			vencimentoBoleto.execute();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}

	@Path("importacaoretornoboleto")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response doImportacaoRetornoBoleto() {
		try {
			retornoBoleto.execute();
            return Response.status(200).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
	}
}
