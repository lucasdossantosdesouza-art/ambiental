
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IPoloLigacaoBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PoloLigacao;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class PoloLigacaoLocalizarMB extends BaseMB<PoloLigacao> {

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
	
	@Inject
	private PoloLigacaoMB poloLigacaoMB;
	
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
	
	public DualListModel<Municipio> getMunicipioDualList() {
		if (municipioDualList == null) {
			populateMunicipioDualList();
		}
		return municipioDualList;
	}

	public void setMunicipioDualList(DualListModel<Municipio> municipioDualList) {
		this.municipioDualList = municipioDualList;
	}
	
	public String search() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				
				filters.remove("municipios");
				
				if(municipioDualList != null && municipioDualList.getTarget().size() > 0){
					filters.put("municipios", municipioDualList.getTarget());
				}
				
				
				list = poloLigacaoBO.findFiltered(model, filters);
				poloLigacaoMB.setList(list);
				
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
		if(filters != null){
			filters.clear();
		}
		if(municipioDualList != null){
			municipioTargetList = new ArrayList<Municipio>();
			municipioDualList = null;
		}		
		
	}

}
				