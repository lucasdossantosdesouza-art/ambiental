
package br.gov.ms.imasul.siriema.webservice;

import br.gov.ms.imasul.siriema.bo.IEtapaBO;
import br.gov.ms.imasul.siriema.entity.Etapa;
import br.gov.ms.imasul.siriema.entity.Transicao;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.lang.StringUtils;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import javax.naming.InitialContext;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import java.io.Serializable;
import java.util.*;

/**
 *
 */
@Path("/etapa")
public class EtapaService implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String BASEDAO_JNDI_PATH = "java:app/siriema-ejb/BaseDAO!br.gov.ms.sgi.crud.dao.IBaseDAO";
	
	public static final String EtapaBO_JNDI_PATH = "java:app/siriema-ejb/EtapaBO!br.gov.ms.imasul.siriema.bo.IEtapaBO";

	private static IBaseDAO dao;
	
	private static IEtapaBO etapaBO;
	
	static{
		try {
			dao = (IBaseDAO) new InitialContext().lookup(BASEDAO_JNDI_PATH);
			etapaBO = (IEtapaBO)  new InitialContext().lookup(EtapaBO_JNDI_PATH);
		} catch (Exception e) {
				e.printStackTrace();
		}
	}
	
	
	@Path("getJsonDePksDasProximasEtapas/{etapaID}")
	@GET
	@Produces("text/plain") 
	public String getJsonDePksDasProximasEtapas(@PathParam("etapaID") int etapaID){
		
		Etapa etapa = dao.findById(Etapa.class, etapaID);
		List<Transicao> transicoes = new ArrayList<Transicao>();
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("etapaAnterior", etapa);
		transicoes.addAll(dao.findAllByFilter(Transicao.class, filters, new DefaultSorting(), new DefaultPaging()));
		JSONObject jsonObject = new JSONObject();
		
		try {
			for(Transicao t: transicoes){
				jsonObject.append("id", t.getProximaEtapa().getId());
			}
		} catch (SGIException e) {
			e.printStackTrace();
			throw new WebApplicationException(Response.status(Status.INTERNAL_SERVER_ERROR).entity("").build());
		} catch (JSONException e) {
			e.printStackTrace();
			throw new WebApplicationException(Response.status(Status.INTERNAL_SERVER_ERROR).entity("").build());
		}
		
		return jsonObject.toString();
	}
	
	@Path("saveConfiguracaoEtapa")
	@POST
	@Consumes("text/plain")
	public void saveConfiguracaoEtapa(@FormParam("etapasConfiguradas") String etapasConfiguradas, @FormParam("etapaIds") String etapaIds){
		try {
			deleteTransicoes(etapaIds);
			JSONArray jsonEtapas = new JSONArray(etapasConfiguradas);
			
			for(int i=0; i < jsonEtapas.length(); i++ ){
				
				if(!jsonEtapas.get(i).equals(null)){
					JSONObject jsonEtapa = jsonEtapas.getJSONObject(i);
					Etapa etapaAnterior = getEtapa(jsonEtapa.getJSONObject("etapa"));
					JSONObject jsonTransicoes = jsonEtapa.getJSONObject("transicoes");
					
					int j = 0;
					while(jsonTransicoes.has(String.valueOf(j))){
						JSONObject jsonTransicao = jsonTransicoes.getJSONObject(String.valueOf(j++));
						Etapa proximaEtapa = getEtapa(jsonTransicao.getJSONObject("proximaEtapa"));
						dao.insert(new Transicao(etapaAnterior, proximaEtapa));
					}
				}
			}
			
		} catch (SGIException e) {
			throw new WebApplicationException(Response.status(Status.INTERNAL_SERVER_ERROR).entity("").build());
		} catch (JSONException e) {
			e.printStackTrace();
			throw new WebApplicationException(Response.status(Status.INTERNAL_SERVER_ERROR).entity("").build());
		}
		
	}
	
	public void deleteTransicoes(String etapaIds){
		try{
			String[] ids = (String[]) (!StringUtils.isEmpty(etapaIds) && etapaIds.contains(",") ? etapaIds.split(",") : Arrays.asList(etapaIds).toArray());
			for(int i=0; i < ids.length;i++){
				if(!ids[i].isEmpty()){
					dao.deleteCollection(dao.findById(Etapa.class, Integer.valueOf(ids[i])), Transicao.class);
				}
			}		
		} catch (SGIException e) {
			e.printStackTrace();
		} 
	}
	
	@Path("deleteEtapa")
	@POST
	@Consumes("text/plain")
	public void deleteEtapa(@FormParam("etapaID") int etapaID){
		try{
			etapaBO.deleteEtapa(dao.findById(Etapa.class, etapaID));
		} catch (SGIException e) {
			e.printStackTrace();
			throw new WebApplicationException(Response.status(Status.INTERNAL_SERVER_ERROR).entity("A etapa não pode ser excluida, pois existem dados associados a ela.").build());
		} 
	}
	
	public Etapa getEtapa(JSONObject json) throws SGIException, NumberFormatException, JSONException{
		Etapa etapa = dao.findById(Etapa.class, Integer.valueOf(json.get("id").toString()));
		etapa.setPosx(getInt(json.get("posx").toString()));
		etapa.setPosy(getInt(json.get("posy").toString()));
		return dao.update(etapa);
	}
	
	public Integer getInt(String value){
		Float number = new Float(value);
		return number.intValue();
	}
}

			