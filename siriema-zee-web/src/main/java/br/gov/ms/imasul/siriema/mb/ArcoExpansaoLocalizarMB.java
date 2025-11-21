package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IArcoExpansaoBO;
import br.gov.ms.imasul.siriema.bo.IPotencialCorredorBiodiversidadeBO;
import br.gov.ms.imasul.siriema.bo.IRamoAtividadeBO;
import br.gov.ms.imasul.siriema.bo.IZonaEcologicaEconomicaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ArcoExpansao;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
import br.gov.ms.imasul.siriema.entity.RamoAtividade;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class ArcoExpansaoLocalizarMB extends BaseMB<ArcoExpansao> {

	private static final long serialVersionUID = 1L;
	
	@Inject
	private ArcoExpansaoMB arcoExpansaoMB;
	
	@Inject MunicipioBO municipioBO;
	
	@EJB
	private IArcoExpansaoBO arcoExpansaoBO;

	@EJB IRamoAtividadeBO ramoAtividadeBO;
	
	@EJB
	private IZonaEcologicaEconomicaBO zonaEcologicaEconomicaBO;
	@EJB
	private IPotencialCorredorBiodiversidadeBO potencialCorredorBiodiversidadeBO;
	
	//DualLists
	private List<Municipio> municipioSourceList = new ArrayList<Municipio>();
	private List<Municipio> municipioTargetList = new ArrayList<Municipio>();
	private DualListModel<Municipio> municipioDualList = null;
	
	private List<RamoAtividade> atividadeSourceList = new ArrayList<RamoAtividade>();
	private List<RamoAtividade> atividadeTargetList = new ArrayList<RamoAtividade>();
	private DualListModel<RamoAtividade> atividadeDualList = null;
	
	private DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList = null;
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaSourceList = new ArrayList<ZonaEcologicaEconomica>();
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaTargetList = new ArrayList<ZonaEcologicaEconomica>();
	
	private DualListModel<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeDualList = null;
	private List<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeSourceList = new ArrayList<PotencialCorredorBiodiversidade>();
	private List<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeTargetList = new ArrayList<PotencialCorredorBiodiversidade>();
	
	private Aproximacao selectedAproximacao;
	
	@SuppressWarnings("unchecked")
	public String viewFilter() {
		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				filters.remove("atividadeEconomica");
				filters.remove("municipios");
				filters.remove("zonaEcologicaEconomica");
				filters.remove("potencialCorredorBiodiversidade");
				if(atividadeDualList != null && atividadeDualList.getTarget().size() > 0){
					filters.put("atividadeEconomica", atividadeDualList.getTarget());
				}
				if(municipioDualList != null && municipioDualList.getTarget().size() > 0){
					filters.put("municipios", municipioDualList.getTarget());
				}
				if(zonaEcologicaEconomicaDualList != null && zonaEcologicaEconomicaDualList.getTarget().size() > 0){
					filters.put("zonaEcologicaEconomica", zonaEcologicaEconomicaDualList.getTarget());
				}
				if(potencialCorredorBiodiversidadeDualList != null && potencialCorredorBiodiversidadeDualList.getTarget().size() > 0){
					filters.put("potencialCorredorBiodiversidade", potencialCorredorBiodiversidadeDualList.getTarget());
				}
				arcoExpansaoMB.setList(arcoExpansaoBO.findFiltered((Class<ArcoExpansao>)getModelInstance().getClass(), filters));
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}
	
	public void changeAproximacao() {
		if (filters.get("aproximacao") != null)
			selectedAproximacao = (Aproximacao) filters.get("aproximacao");
		else
			selectedAproximacao = null;
		zonaEcologicaEconomicaTargetList.clear();
		potencialCorredorBiodiversidadeTargetList.clear();
		populateZEEDualList();
		populatePotencialCorredorBiodiversidadeDualList();
	}
	
	public void clearFilters() {
		selectedAproximacao = null;
		if(filters != null){
			filters.clear();
		}
		if(atividadeDualList != null){
			atividadeTargetList = new ArrayList<RamoAtividade>();
			atividadeDualList = null;
		}
		if(municipioDualList != null){
			municipioTargetList = new ArrayList<Municipio>();
			municipioDualList = null;
		}
		if(zonaEcologicaEconomicaDualList != null){
			zonaEcologicaEconomicaTargetList = new ArrayList<ZonaEcologicaEconomica>();
			zonaEcologicaEconomicaDualList = null;
		}
		if(potencialCorredorBiodiversidadeDualList != null){
			potencialCorredorBiodiversidadeTargetList = new ArrayList<PotencialCorredorBiodiversidade>();
			potencialCorredorBiodiversidadeDualList = null;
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
			log.error("Erro ao carregar DualList de Municípios em ArcoExpansaoLocalizarMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Municípios em ArcoExpansaoLocalizarMB");
		}
	}
	
	/**
	 * Método para popular a DualList de Atividades
	 */
	private void populateAtividadeDualList() {
		try {
			atividadeSourceList = ramoAtividadeBO.getAllLeaves();
			atividadeSourceList.removeAll(atividadeTargetList);
			atividadeDualList = new DualListModel<RamoAtividade>(atividadeSourceList, atividadeTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Atividades em ArcoExpansaoLocalizarMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Atividades em ArcoExpansaoLocalizarMB");
		}
	}
	
	/**
	 * Método para popular a DualList de Zonas Ecológicas Econômicas
	 */
	private void populateZEEDualList() {
		try {
			if(selectedAproximacao == null){
				zonaEcologicaEconomicaSourceList = zonaEcologicaEconomicaBO.findAll(ZonaEcologicaEconomica.class, "nome");
			}else{
				zonaEcologicaEconomicaSourceList = zonaEcologicaEconomicaBO.findAllByAproximacao(selectedAproximacao);
			}
			zonaEcologicaEconomicaSourceList.removeAll(zonaEcologicaEconomicaTargetList);
			zonaEcologicaEconomicaDualList = new DualListModel<ZonaEcologicaEconomica>(zonaEcologicaEconomicaSourceList, zonaEcologicaEconomicaTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Zonas Ecológicas Econômicas em ArcoExpansaoLocalizarMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Zonas Ecológicas Econômicas em ArcoExpansaoLocalizarMB");
		}
	}
	
	/**
	 * Método para popular a DualList de Potencial Corredor de Biodiversidade
	 */
	private void populatePotencialCorredorBiodiversidadeDualList() {
		try {
			if(selectedAproximacao == null){
				potencialCorredorBiodiversidadeSourceList = potencialCorredorBiodiversidadeBO.findAll(PotencialCorredorBiodiversidade.class,"nome");
			}else{
				potencialCorredorBiodiversidadeSourceList = potencialCorredorBiodiversidadeBO.findAllByAproximacao(selectedAproximacao);
			}
			potencialCorredorBiodiversidadeSourceList.removeAll(potencialCorredorBiodiversidadeTargetList);
			potencialCorredorBiodiversidadeDualList = new DualListModel<PotencialCorredorBiodiversidade>(potencialCorredorBiodiversidadeSourceList, potencialCorredorBiodiversidadeTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de PotencialCorredorBiodiversidade em ArcoExpansaoLocalizarMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de PotencialCorredorBiodiversidade em ArcoExpansaoLocalizarMB");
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

	/**
	 * @return the atividadeDualList
	 */
	public DualListModel<RamoAtividade> getAtividadeDualList() {
		if(atividadeDualList == null){
			populateAtividadeDualList();
		}
		return atividadeDualList;
	}

	/**
	 * @param atividadeDualList the atividadeDualList to set
	 */
	public void setAtividadeDualList(DualListModel<RamoAtividade> atividadeDualList) {
		this.atividadeDualList = atividadeDualList;
	}

	/**
	 * @return the zonaEcologicaEconomicaDualList
	 */
	public DualListModel<ZonaEcologicaEconomica> getZonaEcologicaEconomicaDualList() {
		if(zonaEcologicaEconomicaDualList == null){
			populateZEEDualList();
		}
		return zonaEcologicaEconomicaDualList;
	}

	/**
	 * @param zonaEcologicaEconomicaDualList the zonaEcologicaEconomicaDualList to set
	 */
	public void setZonaEcologicaEconomicaDualList(DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList) {
		this.zonaEcologicaEconomicaDualList = zonaEcologicaEconomicaDualList;
	}

	/**
	 * @return the potencialCorredorBiodiversidadeDualList
	 */
	public DualListModel<PotencialCorredorBiodiversidade> getPotencialCorredorBiodiversidadeDualList() {
		if(potencialCorredorBiodiversidadeDualList == null){
			populatePotencialCorredorBiodiversidadeDualList();
		}
		return potencialCorredorBiodiversidadeDualList;
	}

	/**
	 * @param potencialCorredorBiodiversidadeDualList the potencialCorredorBiodiversidadeDualList to set
	 */
	public void setPotencialCorredorBiodiversidadeDualList(
			DualListModel<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeDualList) {
		this.potencialCorredorBiodiversidadeDualList = potencialCorredorBiodiversidadeDualList;
	}

	/**
	 * @return the selectedAproximacao
	 */
	public Aproximacao getSelectedAproximacao() {
		return selectedAproximacao;
	}

	/**
	 * @param selectedAproximacao the selectedAproximacao to set
	 */
	public void setSelectedAproximacao(Aproximacao selectedAproximacao) {
		this.selectedAproximacao = selectedAproximacao;
	}
}