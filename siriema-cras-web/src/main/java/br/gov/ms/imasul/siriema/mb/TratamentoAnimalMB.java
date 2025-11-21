
package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ITratamentoAnimalBO;
import br.gov.ms.imasul.siriema.entity.TratamentoAnimal;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class TratamentoAnimalMB extends BaseMB<TratamentoAnimal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	ManejoAnimalMB manejoAnimalMB;
	
	@EJB
	ITratamentoAnimalBO tratamentoAnimalBO;
	
	private Integer id = 0;
	
	public void setId(Integer id){
		this.id = id;
		this.model = tratamentoAnimalBO.findById(TratamentoAnimal.class, id);
	}

	public Integer getId(){
		return this.id;
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		this.model = getModelInstance();
		return "/cras/tratamentoanimal/new?faces-redirect=true";
	}

	@Override
	public String save() {
		try {
			if (model.getId() == null) {				
				if (!validacaoUtil.assertRequired(manejoAnimalMB.getAnimalDualList().getTarget(), "Animal - Campo obrigatório.", "animalList").isValid()) 
					return null;
			}
			tratamentoAnimalBO.save(model, manejoAnimalMB.getAnimalDualList().getTarget());
			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return "/cras/manejoanimal/default?faces-redirect=true";
	}
	
	public String viewEdit(TratamentoAnimal obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			return "/cras/tratamentoanimal/edit?faces-redirect=true";
		}
	}
	
	public String viewDetail(TratamentoAnimal obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			return "/cras/tratamentoanimal/detail?faces-redirect=true";
		}
	}

	@Override
	public String cancel() {
		return "/cras/manejoanimal/default?faces-redirect=true";
	}


}
				