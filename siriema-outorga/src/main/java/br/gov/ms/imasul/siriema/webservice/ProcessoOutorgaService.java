package br.gov.ms.imasul.siriema.webservice;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import javax.naming.InitialContext;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import br.gov.ms.imasul.siriema.bo.IDeclaracaoUsoBO;
import br.gov.ms.imasul.siriema.bo.IProcessoOutorgaBO;
import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Path("/outorga")
public class ProcessoOutorgaService implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String BASEDAO_JNDI_PATH = "java:app/siriema-ejb/BaseDAO!br.gov.ms.sgi.crud.dao.IBaseDAO";
	public static final String PROCESSOOUTORGABO_JNDI_PATH = "java:app/siriema-outorga/ProcessoOutorgaBO!br.gov.ms.imasul.siriema.bo.IProcessoOutorgaBO";
	public static final String DECLARACAOUSOBO_JNDI_PATH = "java:app/siriema-ceurh/DeclaracaoUsoBO!br.gov.ms.imasul.siriema.bo.IDeclaracaoUsoBO";

	private static IBaseDAO dao;
	private static IProcessoOutorgaBO processoOutorgaBO;
	private static IDeclaracaoUsoBO declaracaoUsoBO;
	
	static {
		try {
			dao = (IBaseDAO) new InitialContext().lookup(BASEDAO_JNDI_PATH);
			processoOutorgaBO = (IProcessoOutorgaBO)  new InitialContext().lookup(PROCESSOOUTORGABO_JNDI_PATH);
			declaracaoUsoBO = (IDeclaracaoUsoBO)  new InitialContext().lookup(DECLARACAOUSOBO_JNDI_PATH);
		} catch (Exception e) {
				e.printStackTrace();
		}
	}
	
	@Path("getJsonDURHsProcessosConcluidos/{processoOutorgaID}")
	@GET
	@Produces("text/plain") 
	public String getJsonDURHsProcessosConcluidos(@PathParam("processoOutorgaID") int processoOutorgaID){
		String result;
		Outorga outorga = dao.findById(Outorga.class, processoOutorgaID);
		List<DeclaracaoUso> list = processoOutorgaBO.findAllDeclaracaoUsoBySituacaoAprovado();
		
		try {
			result = getToStringArrayJsonFromList(list, outorga);
		} catch (SGIException e) {
			e.printStackTrace();
			throw new WebApplicationException(Response.status(Status.INTERNAL_SERVER_ERROR).entity("").build());
		}
		
		return result;
	}
	
	@Path("getJsonDURHsInsignificantes/{processoOutorgaID}")
	@GET
	@Produces("text/plain") 
	public String getJsonDURHsInsignificantes(@PathParam("processoOutorgaID") int processoOutorgaID){
		String result;

		Outorga outorga = dao.findById(Outorga.class, processoOutorgaID);

		Set<SituacaoDeclaracaoUso> listSituacoes = 
				EnumSet.of(SituacaoDeclaracaoUso.ENVIADA, SituacaoDeclaracaoUso.VALIDADA, SituacaoDeclaracaoUso.PENDENTE);
		
		List<DeclaracaoUso> listDeclaracoesProcessoAprovado = processoOutorgaBO.findAllDeclaracaoUsoBySituacaoAprovado();
		List<DeclaracaoUso> listDURHsAnalise = processoOutorgaBO.getDeclaracoesUsoByProcessoOutorga(outorga);
		List<TipoPontoInterferencia> pontosVisiveis = getTiposPontoInterferenciaByDeclaracoesUso(listDURHsAnalise);
		List<CorpoDagua> subBaciasVisiveis = getSubBaciasByDeclaracoesUso(listDURHsAnalise);
		List<DeclaracaoUso> list = declaracaoUsoBO.findAllDURHsInsignificantes(listSituacoes, pontosVisiveis, subBaciasVisiveis);
		
		
		try {
			list.removeAll(listDeclaracoesProcessoAprovado);
			result = getToStringArrayJsonFromList(list, outorga);
		} catch (SGIException e) {
			e.printStackTrace();
			throw new WebApplicationException(Response.status(Status.INTERNAL_SERVER_ERROR).entity("").build());
		}
		
		return result;
	}
	
	@Path("getJsonDURHsSujeitasAOutorgaAndUsamAgua/{processoOutorgaID}")
	@GET
	@Produces("text/plain") 
	public String getJsonDURHsSujeitasAOutorgaAndUsamAgua(@PathParam("processoOutorgaID") int processoOutorgaID){
		String result;
		Outorga outorga = dao.findById(Outorga.class, processoOutorgaID);
		List<DeclaracaoUso> listDeclaracoesProcessoAprovado = processoOutorgaBO.findAllDeclaracaoUsoBySituacaoAprovado();
		List<DeclaracaoUso> listDURHsAnalise = processoOutorgaBO.getDeclaracoesUsoByProcessoOutorga(outorga);
		List<TipoPontoInterferencia> pontosVisiveis = getTiposPontoInterferenciaByDeclaracoesUso(listDURHsAnalise);
		List<CorpoDagua> subBaciasVisiveis = getSubBaciasByDeclaracoesUso(listDURHsAnalise);
		
		List<DeclaracaoUso> list = declaracaoUsoBO.findAllSujeitaAOutorgaAndUsaAgua(pontosVisiveis, subBaciasVisiveis);
		
		try {
			for(DeclaracaoUso durh : listDURHsAnalise) {
				if(!list.contains(durh)){
					list.add(durh);
				}
			}
			
			list.removeAll(listDeclaracoesProcessoAprovado);
			
			result = getToStringArrayJsonFromList(list, outorga);
		} catch (SGIException e) {
			e.printStackTrace();
			throw new WebApplicationException(Response.status(Status.INTERNAL_SERVER_ERROR).entity("").build());
		}
		
		return result;
	}
	
	private String getToStringArrayJsonFromList(List<DeclaracaoUso> list, Outorga outorga) {
		JSONArray jsonArray = new JSONArray();
		JSONObject jsonObject = new JSONObject();
		List<DeclaracaoUso> listDURHsAnalise = processoOutorgaBO.getDeclaracoesUsoByProcessoOutorga(outorga);
		
		try {			
			for(DeclaracaoUso d : list) {

				jsonObject.put("numero", d.getNumero());
				jsonObject.put("tipoPonto", d.getTipoPontoInterferencia().getValor());
				
				if(listDURHsAnalise.contains(d)){
					jsonObject.put("Analisando", 1);
				} else {
					jsonObject.put("Analisando", 0);
				}
				
				jsonArray.put(jsonObject);
				jsonObject = new JSONObject();
			}
		} catch (JSONException e) {
			e.printStackTrace();
			throw new WebApplicationException(Response.status(Status.INTERNAL_SERVER_ERROR).entity("").build());
		}
		
		return jsonArray.toString();
	}
	
	private List<CorpoDagua> getSubBaciasByDeclaracoesUso(List<DeclaracaoUso> declaracoes) {
		List<CorpoDagua> subBacias = new ArrayList<CorpoDagua>();
		
		for(DeclaracaoUso durh : declaracoes) {
			subBacias.add(durh.getPontoInterferencia().getSubBacia());
		}
		
		return subBacias;
	}
	
	private List<TipoPontoInterferencia> getTiposPontoInterferenciaByDeclaracoesUso(List<DeclaracaoUso> declaracoes) {
		List<TipoPontoInterferencia> tipos = new ArrayList<TipoPontoInterferencia>();
		
		for(DeclaracaoUso durh : declaracoes) {
			switch (durh.getTipoPontoInterferencia()) {
			case BARRAMENTO:
				if (!tipos.contains(TipoPontoInterferencia.CAPTACAOSUPERFICIAL)) {
					tipos.add(TipoPontoInterferencia.CAPTACAOSUPERFICIAL);
				}
				
				if (!tipos.contains(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)) {
					tipos.add(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES);
				}

				break;
			case CAPTACAOSUBTERRANEA:
				if (!tipos.contains(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
					tipos.add(TipoPontoInterferencia.CAPTACAOSUBTERRANEA);
				}
				
				break;	
			case CAPTACAOSUPERFICIAL:
				if (!tipos.contains(TipoPontoInterferencia.CAPTACAOSUPERFICIAL)) {
					tipos.add(TipoPontoInterferencia.CAPTACAOSUPERFICIAL);
				}
				
				if (!tipos.contains(TipoPontoInterferencia.BARRAMENTO)) {
					tipos.add(TipoPontoInterferencia.BARRAMENTO);
				}
				
				if (!tipos.contains(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)) {
					tipos.add(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES);
				}
				
				if (!tipos.contains(TipoPontoInterferencia.OUTROSUSOS)) {
					tipos.add(TipoPontoInterferencia.OUTROSUSOS);
				}
				
				break;	
			case LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES:
				if (!tipos.contains(TipoPontoInterferencia.CAPTACAOSUPERFICIAL)) {
					tipos.add(TipoPontoInterferencia.CAPTACAOSUPERFICIAL);
				}
				
				if (!tipos.contains(TipoPontoInterferencia.BARRAMENTO)) {
					tipos.add(TipoPontoInterferencia.BARRAMENTO);
				}
				
				break;	
			default:
				
				break;
			}
		}
		
		return tipos;
	}
}
