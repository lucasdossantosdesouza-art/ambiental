package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IZonaEcologicaEconomicaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class ZonaEcologicaEconomicaLocalizarMB extends BaseMB<ZonaEcologicaEconomica> {

	private static final long serialVersionUID = 1L;
	
	@Inject
	private ZonaEcologicaEconomicaMB zonaEcologicaEconomicaMB;
	
	@Inject MunicipioBO municipioBO;
	
	@EJB
	private IZonaEcologicaEconomicaBO zonaEcologicaEconomicaBO;
	
	//DualLists
	private List<Municipio> municipioSourceList = new ArrayList<Municipio>();
	private List<Municipio> municipioTargetList = new ArrayList<Municipio>();
	private DualListModel<Municipio> municipioDualList = null;
	
	@SuppressWarnings("unchecked")
	public String viewFilter() {
		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				filters.remove("municipios");
				if(municipioDualList != null && municipioDualList.getTarget().size() > 0){
					filters.put("municipios", municipioDualList.getTarget());
				}
				zonaEcologicaEconomicaMB.setList(zonaEcologicaEconomicaBO.findFiltered((Class<ZonaEcologicaEconomica>)getModelInstance().getClass(), filters));
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}
	
	public void clearFilters() {
		if(filters != null){
			filters.clear();
		}
		if(municipioDualList != null){
			municipioTargetList = new ArrayList<Municipio>();
			municipioDualList = null;
		}
	}
	
	/**
	 * Método para popular a DualList de Municípios
	 */
	private void populateMunicipioDualList() {
		try {
			municipioSourceList = municipioBO.findAllByEstadoUf("MS");
			/*if(this.getModel() != null){
				publicoTargetList = acaoEducacaoBO.getPublicosAcao(this.getModel());
			}*/
			municipioSourceList.removeAll(municipioTargetList);
			municipioDualList = new DualListModel<Municipio>(municipioSourceList, municipioTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Municípios em ZonaEcologicaEconomicaMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Municípios em ZonaEcologicaEconomicaMB");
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
}