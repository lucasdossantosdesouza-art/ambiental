
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IAproximacaoBO;
import br.gov.ms.imasul.siriema.bo.IPoloLigacaoBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PoloLigacao;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class PoloLigacaoMB extends BaseMB<PoloLigacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Atributos para manipular a DualList de Municipio
	 */
	@Inject MunicipioBO municipioBO;
	private DualListModel<Municipio> municipioDualList;
	private List<Municipio> municipioSourceList = new ArrayList<Municipio>();
	private List<Municipio> municipioTargetList = new ArrayList<Municipio>();
	
	@EJB
	private IPoloLigacaoBO poloLigacaoBO;
	
	@EJB
	private IAproximacaoBO aproximacaoBO;
	
	/**
	 * Método para popular a DualList de Municipio
	 */
	private void populateMunicipioDualList() {
		try {
			municipioSourceList = municipioBO.findAllByEstadoUf("MS");
			if(this.getModel() != null){
				municipioTargetList = poloLigacaoBO.getMunicipios(this.getModel());
			}
			municipioSourceList.removeAll(municipioTargetList);
			municipioDualList = new DualListModel<Municipio>(municipioSourceList, municipioTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Municipio em potencialCorredorBiodiversidadeMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Municipio em potencialCorredorBiodiversidadeMB");
		}
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		
		//Pega a primeira aproximação
		List<Aproximacao> aproximacoes = aproximacaoBO.findAll(Aproximacao.class, "numero");
		//Caso não existam aproximações, não deixa criar Pólo de Ligação
		if(aproximacoes == null || aproximacoes.size() < 1){
			this.facesUtil.addInfoMessage(null, "Impossível criar Pólo de Ligação sem nenhuma Aproximação cadastrada.");
			return viewDefault(true);
		}
		
		return super.viewNew();
	}
	
	public String save() {
		try {
			poloLigacaoBO.saveAll(model, municipioDualList.getTarget());
			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	@Override
	public List<PoloLigacao> getList() {
		try {
			if (list == null) {
				list = poloLigacaoBO.findAll();				
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;
	}
	
	
	public DualListModel<Municipio> getMunicipioDualList() {
		if (municipioDualList == null) {
			populateMunicipioDualList();
		}
		return municipioDualList;
	}

	public void setMunicipioDualList(DualListModel<Municipio> municipioDualList) {
		this.municipioDualList = municipioDualList;
	}

}
				