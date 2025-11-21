
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IPotencialCorredorBiodiversidadeBO;
import br.gov.ms.imasul.siriema.bo.IZonaEcologicaEconomicaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class PotencialCorredorBiodiversidadeLocalizarMB extends BaseMB<PotencialCorredorBiodiversidade> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private PotencialCorredorBiodiversidadeMB potencialCorredorBiodiversidadeMB;
	
	@EJB
	private IPotencialCorredorBiodiversidadeBO potencialCorredorBiodiversidadeBO;
	
	@Inject MunicipioBO municipioBO;
	
	//DualLists
	private List<Municipio> municipioSourceList = new ArrayList<Municipio>();
	private List<Municipio> municipioTargetList = new ArrayList<Municipio>();
	private DualListModel<Municipio> municipioDualList = null;
	
	
	/**
	 * Atributos para manipular a DualList de ZonaEcologicaEconomica
	 */
	@EJB 
	private IZonaEcologicaEconomicaBO zonaEcologicaEconomicaBO;
	
	private DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList;
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaSourceList = new ArrayList<ZonaEcologicaEconomica>();
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaTargetList = new ArrayList<ZonaEcologicaEconomica>();
	
	private Aproximacao selectedAproximacao;	
	
	public String search() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				
				filters.remove("municipios");
				filters.remove("zonas");
				
				
				if(municipioDualList != null && municipioDualList.getTarget().size() > 0){
					filters.put("municipios", municipioDualList.getTarget());
				}
				
				if(zonaEcologicaEconomicaDualList != null && zonaEcologicaEconomicaDualList.getTarget().size() > 0){
					filters.put("zonas", zonaEcologicaEconomicaDualList.getTarget());
				}
				
				list = potencialCorredorBiodiversidadeBO.findFiltered(model, filters);
				potencialCorredorBiodiversidadeMB.setList(list);
				
				if(FacesUtil.getFacesContext().getMessageList().size() != 0)
					return null;
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}
	
	public void clearFilters() {
		selectedAproximacao = null;
		
		if(filters != null){
			filters.clear();
		}
		if(municipioDualList != null){
			municipioTargetList = new ArrayList<Municipio>();
			municipioDualList = null;
		}		
		if(zonaEcologicaEconomicaDualList != null){
			zonaEcologicaEconomicaTargetList = new ArrayList<ZonaEcologicaEconomica>();
			zonaEcologicaEconomicaDualList = null;
		}
	}
	
	/**
	 * Método para popular a DualList de Municípios
	 */
	private void populateMunicipioDualList() {
		try {
			municipioSourceList = municipioBO.findAllByEstadoUf("MS");
			municipioSourceList.removeAll(municipioTargetList);
			municipioDualList = new DualListModel<Municipio>(municipioSourceList, municipioTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Municípios em ZonaEcologicaEconomicaMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Municípios em ZonaEcologicaEconomicaMB");
		}
	}
	
	/**
	 * Método para popular a DualList de ZonaEcologicaEconomica
	 */
	private void populateZonaEcologicaEconomicaDualList() {
		try {
			if (selectedAproximacao!= null)
				zonaEcologicaEconomicaSourceList = zonaEcologicaEconomicaBO.findAllByAproximacao(selectedAproximacao);
			else
				zonaEcologicaEconomicaSourceList = zonaEcologicaEconomicaBO.findAll(ZonaEcologicaEconomica.class, "nome");
			zonaEcologicaEconomicaSourceList.removeAll(zonaEcologicaEconomicaTargetList);
			zonaEcologicaEconomicaDualList = new DualListModel<ZonaEcologicaEconomica>(zonaEcologicaEconomicaSourceList, zonaEcologicaEconomicaTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de ZonaEcologicaEconomica em potencialCorredorBiodiversidadeMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de ZonaEcologicaEconomica em potencialCorredorBiodiversidadeMB");
		}
	}

	
	/*
	 * GETTERS E SETTERS
	 */
	
	/**
	 * @return the municipioDualList
	 */
	public DualListModel<Municipio> getMunicipioDualList() {
		if(municipioDualList == null){
			populateMunicipioDualList();
		}
		return municipioDualList;
	}

	/**
	 * @param municipioDualList the municipioDualList to set
	 */
	public void setMunicipioDualList(DualListModel<Municipio> municipioDualList) {
		this.municipioDualList = municipioDualList;
	}

	public DualListModel<ZonaEcologicaEconomica> getZonaEcologicaEconomicaDualList() {
		if (zonaEcologicaEconomicaDualList == null) {
			populateZonaEcologicaEconomicaDualList();
		}
		return zonaEcologicaEconomicaDualList;
	}

	public void setZonaEcologicaEconomicaDualList(
			DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList) {
		this.zonaEcologicaEconomicaDualList = zonaEcologicaEconomicaDualList;
	}
	
	public void changeAproximacao() {
		if (filters.get("aproximacao") != null)
			selectedAproximacao = (Aproximacao) filters.get("aproximacao");
		else
			selectedAproximacao = null;
		zonaEcologicaEconomicaTargetList.clear();
		populateZonaEcologicaEconomicaDualList();		
	}
}
				