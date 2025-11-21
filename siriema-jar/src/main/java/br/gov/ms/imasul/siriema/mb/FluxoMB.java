
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IEtapaBO;
import br.gov.ms.imasul.siriema.entity.Etapa;
import br.gov.ms.imasul.siriema.entity.Fluxo;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class FluxoMB extends BaseMB<Fluxo> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IEtapaBO etapaBO;
	
	private Integer pkFluxo = null;
	
	private List<Etapa> listEtapas = new ArrayList<Etapa>();
	
	public void initialize(){
		model = super.getModel();
		
		if(pkFluxo != null && !model.isPersistent()){
			this.model = bo.findById(Fluxo.class, pkFluxo);
		}
		
		this.listEtapas.clear();
	}
	
	/***********************************************GETTERS E SETTERS***********************************************************/
	
	public List<Etapa> getListEtapas() {
		return etapaBO.findEtapasByFluxos(Arrays.asList(model));
	}

	public Integer getPkFluxo() {
		return pkFluxo;
	}
	
	public void setPkFluxo(Integer pkFluxo) {
		this.pkFluxo = pkFluxo;
	}
	
}
				