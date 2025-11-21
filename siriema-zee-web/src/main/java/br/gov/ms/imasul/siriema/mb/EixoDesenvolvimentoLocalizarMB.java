
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IAproximacaoBO;
import br.gov.ms.imasul.siriema.bo.IArcoExpansaoBO;
import br.gov.ms.imasul.siriema.bo.IEixoDesenvolvimentoBO;
import br.gov.ms.imasul.siriema.bo.IPotencialCorredorBiodiversidadeBO;
import br.gov.ms.imasul.siriema.bo.IZonaEcologicaEconomicaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ArcoExpansao;
import br.gov.ms.imasul.siriema.entity.EixoDesenvolvimento;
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
public class EixoDesenvolvimentoLocalizarMB extends BaseMB<EixoDesenvolvimento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
				
	/**
	 * Atributos para manipular a DualList de PotencialCorredorBiodiversidade
	 */
	@EJB private IPotencialCorredorBiodiversidadeBO potencialCorredorBiodiversidadeBO;
	private DualListModel<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeDualList;
	private List<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeSourceList = new ArrayList<PotencialCorredorBiodiversidade>();
	private List<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeTargetList = new ArrayList<PotencialCorredorBiodiversidade>();
			
	/**
	 * Atributos para manipular a DualList de ArcoExpansao
	 */
	@EJB private IArcoExpansaoBO arcoExpansaoBO;
	private DualListModel<ArcoExpansao> arcoExpansaoDualList;
	private List<ArcoExpansao> arcoExpansaoSourceList = new ArrayList<ArcoExpansao>();
	private List<ArcoExpansao> arcoExpansaoTargetList = new ArrayList<ArcoExpansao>();
			
	@EJB
	private IEixoDesenvolvimentoBO eixoDesenvolvimentoBO;
	
	/**
	 * Atributos para manipular a DualList de ZonaEcologicaEconomica
	 */
	@EJB 
	private IZonaEcologicaEconomicaBO zonaEcologicaEconomicaBO;
	
	private DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList;
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaSourceList = new ArrayList<ZonaEcologicaEconomica>();
	private List<ZonaEcologicaEconomica> zonaEcologicaEconomicaTargetList = new ArrayList<ZonaEcologicaEconomica>();
	
	private Aproximacao selectedAproximacao;
	
	
	/**
	 * Atributos para manipular a DualList de Municipio
	 */
	@Inject MunicipioBO municipioBO;
	private DualListModel<Municipio> municipioDualList;
	private List<Municipio> municipioSourceList = new ArrayList<Municipio>();
	private List<Municipio> municipioTargetList = new ArrayList<Municipio>();
	
	
	@EJB
	private IAproximacaoBO aproximacaoBO;

	@Inject
	private EixoDesenvolvimentoMB eixoDesenvolvimentoMB;
	
	/**
	 * Método para popular a DualList de PotencialCorredorBiodiversidade
	 */
	private void populatePotencialCorredorBiodiversidadeDualList() {
		try {
			if (selectedAproximacao == null)
				potencialCorredorBiodiversidadeSourceList = potencialCorredorBiodiversidadeBO.findAll(PotencialCorredorBiodiversidade.class, "nome");
			else
				potencialCorredorBiodiversidadeSourceList = potencialCorredorBiodiversidadeBO.findAllByAproximacao(selectedAproximacao);
			potencialCorredorBiodiversidadeSourceList.removeAll(potencialCorredorBiodiversidadeTargetList);
			setPotencialCorredorBiodiversidadeDualList(new DualListModel<PotencialCorredorBiodiversidade>(potencialCorredorBiodiversidadeSourceList, potencialCorredorBiodiversidadeTargetList));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de PotencialCorredorBiodiversidade em eixoDesenvolvimentoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de PotencialCorredorBiodiversidade em eixoDesenvolvimentoMB");
		}
	}
			
	/**
	 * Método para popular a DualList de ArcoExpansao
	 */
	private void populateArcoExpansaoDualList() {
		try {
			if (selectedAproximacao == null)
				arcoExpansaoSourceList = arcoExpansaoBO.findAll(ArcoExpansao.class, "nome");
			else
				arcoExpansaoSourceList = arcoExpansaoBO.findAllByAproximacao(selectedAproximacao);
			arcoExpansaoSourceList.removeAll(arcoExpansaoTargetList);
			setArcoExpansaoDualList(new DualListModel<ArcoExpansao>(arcoExpansaoSourceList, arcoExpansaoTargetList));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de ArcoExpansao em eixoDesenvolvimentoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de ArcoExpansao em eixoDesenvolvimentoMB");
		}
	}
	
	/**
	 * Método para popular a DualList de ZonaEcologicaEconomica
	 */
	private void populateZonaEcologicaEconomicaDualList() {
		try {
			if (selectedAproximacao == null)
				zonaEcologicaEconomicaSourceList = zonaEcologicaEconomicaBO.findAll(ZonaEcologicaEconomica.class, "nome");
			else
				zonaEcologicaEconomicaSourceList = zonaEcologicaEconomicaBO.findAllByAproximacao(selectedAproximacao);
			zonaEcologicaEconomicaSourceList.removeAll(zonaEcologicaEconomicaTargetList);
			zonaEcologicaEconomicaDualList = new DualListModel<ZonaEcologicaEconomica>(zonaEcologicaEconomicaSourceList, zonaEcologicaEconomicaTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de ZonaEcologicaEconomica em potencialCorredorBiodiversidadeMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de ZonaEcologicaEconomica em potencialCorredorBiodiversidadeMB");
		}
	}
			
	/**
	 * Método para popular a DualList de Municipio
	 */
	private void populateMunicipioDualList() {
		try {
			municipioSourceList = municipioBO.findAllByEstadoUf("MS");
			municipioSourceList.removeAll(municipioTargetList);
			municipioDualList = new DualListModel<Municipio>(municipioSourceList, municipioTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Municipio em potencialCorredorBiodiversidadeMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Municipio em potencialCorredorBiodiversidadeMB");
		}
	}

	/**
	 * @return
	 */
	public DualListModel<ZonaEcologicaEconomica> getZonaEcologicaEconomicaDualList() {
		if (zonaEcologicaEconomicaDualList == null) {
			populateZonaEcologicaEconomicaDualList();
		}
		return zonaEcologicaEconomicaDualList;
	}

	/**
	 * @param zonaEcologicaEconomicaDualList
	 */
	public void setZonaEcologicaEconomicaDualList(
			DualListModel<ZonaEcologicaEconomica> zonaEcologicaEconomicaDualList) {
		this.zonaEcologicaEconomicaDualList = zonaEcologicaEconomicaDualList;
	}

	/**
	 * @return
	 */
	public DualListModel<Municipio> getMunicipioDualList() {
		if (municipioDualList == null) {
			populateMunicipioDualList();
		}
		return municipioDualList;
	}

	/**
	 * @param municipioDualList
	 */
	public void setMunicipioDualList(DualListModel<Municipio> municipioDualList) {
		this.municipioDualList = municipioDualList;
	}
	
	/**
	 * 
	 */
	public void changeAproximacao() {
		if (filters.get("aproximacao") != null && filters.get("aproximacao") != "")
			selectedAproximacao = (Aproximacao) filters.get("aproximacao");
		else
			selectedAproximacao = null;
		populateZonaEcologicaEconomicaDualList();
		populatePotencialCorredorBiodiversidadeDualList();
		populateArcoExpansaoDualList();		
	}

	/**
	 * @return
	 */
	public DualListModel<ArcoExpansao> getArcoExpansaoDualList() {
		if (arcoExpansaoDualList == null) {
			populateArcoExpansaoDualList();
		}
		return arcoExpansaoDualList;
	}

	/**
	 * @param arcoExpansaoDualList
	 */
	public void setArcoExpansaoDualList(DualListModel<ArcoExpansao> arcoExpansaoDualList) {
		this.arcoExpansaoDualList = arcoExpansaoDualList;
	}

	/**
	 * @return
	 */
	public DualListModel<PotencialCorredorBiodiversidade> getPotencialCorredorBiodiversidadeDualList() {
		if (potencialCorredorBiodiversidadeDualList == null) {
			populatePotencialCorredorBiodiversidadeDualList();
		}
		return potencialCorredorBiodiversidadeDualList;
	}

	/**
	 * @param potencialCorredorBiodiversidadeDualList
	 */
	public void setPotencialCorredorBiodiversidadeDualList(
			DualListModel<PotencialCorredorBiodiversidade> potencialCorredorBiodiversidadeDualList) {
		this.potencialCorredorBiodiversidadeDualList = potencialCorredorBiodiversidadeDualList;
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
		if(potencialCorredorBiodiversidadeDualList != null){
			potencialCorredorBiodiversidadeTargetList = new ArrayList<PotencialCorredorBiodiversidade>();
			potencialCorredorBiodiversidadeDualList = null;
		}
		if(arcoExpansaoDualList != null){
			arcoExpansaoTargetList = new ArrayList<ArcoExpansao>();
			arcoExpansaoDualList = null;
		}
	}
	
	public String search() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				
				filters.remove("municipios");
				filters.remove("zonas");
				filters.remove("potenciais");
				filters.remove("arcos");
				
				if(municipioDualList != null && municipioDualList.getTarget().size() > 0){
					filters.put("municipios", municipioDualList.getTarget());
				}
				
				if(zonaEcologicaEconomicaDualList != null && zonaEcologicaEconomicaDualList.getTarget().size() > 0){
					filters.put("zonas", zonaEcologicaEconomicaDualList.getTarget());
				}
				
				if(potencialCorredorBiodiversidadeDualList != null && potencialCorredorBiodiversidadeDualList.getTarget().size() > 0){
					filters.put("potenciais", potencialCorredorBiodiversidadeDualList.getTarget());
				}
				
				if(arcoExpansaoDualList != null && arcoExpansaoDualList.getTarget().size() > 0){
					filters.put("arcos", arcoExpansaoDualList.getTarget());
				}
				
				eixoDesenvolvimentoMB.setList(eixoDesenvolvimentoBO.findFiltered(model, filters));
				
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

}
				