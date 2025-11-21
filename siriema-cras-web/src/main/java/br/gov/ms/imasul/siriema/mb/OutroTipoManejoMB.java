
package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IOutroTipoManejoBO;
import br.gov.ms.imasul.siriema.entity.OutroTipoManejo;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class OutroTipoManejoMB extends BaseMB<OutroTipoManejo> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	ManejoAnimalMB manejoAnimalMB;
	
	@EJB
	IOutroTipoManejoBO outroTipoManejoBO;
	
	private Integer id = 0;
	
	public void setId(Integer id){
		this.id = id;
		this.model = outroTipoManejoBO.findById(OutroTipoManejo.class, id);
	}

	public Integer getId(){
		return this.id;
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		this.model = getModelInstance();
		return "/cras/outrotipomanejo/new?faces-redirect=true";
	}

	@Override
	public String save() {
		try {
			if (model.getId() == null) {				
				if (!validacaoUtil.assertRequired(manejoAnimalMB.getAnimalDualList().getTarget(), "Animal - Campo obrigatório.", "animalList").isValid()) 
					return null;
			}
			outroTipoManejoBO.save(model, manejoAnimalMB.getAnimalDualList().getTarget());
			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return "/cras/manejoanimal/default?faces-redirect=true";
	}
	
	public String viewEdit(OutroTipoManejo obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			return "/cras/outrotipomanejo/edit?faces-redirect=true";
		}
	}
	
	public String viewDetail(OutroTipoManejo obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			return "/cras/outrotipomanejo/detail?faces-redirect=true";
		}
	}

	@Override
	public String cancel() {
		return "/cras/manejoanimal/default?faces-redirect=true";
	}


}
				