
package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ITrocaRecintoAnimalBO;
import br.gov.ms.imasul.siriema.entity.TrocaRecintoAnimal;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class TrocaRecintoAnimalMB extends BaseMB<TrocaRecintoAnimal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	ManejoAnimalMB manejoAnimalMB;
	
	@EJB
	ITrocaRecintoAnimalBO trocaRecintoAnimalBO;
	
	private Integer id = 0;
	
	public void setId(Integer id){
		this.id = id;
		this.model = trocaRecintoAnimalBO.findById(TrocaRecintoAnimal.class, id);
	}

	public Integer getId(){
		return this.id;
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		this.model = getModelInstance();
		return "/cras/trocarecintoanimal/new?faces-redirect=true";
	}

	@Override
	public String save() {
		try {
			if (model.getId() == null) {				
				if (!validacaoUtil.assertRequired(manejoAnimalMB.getAnimalDualList().getTarget(), "Animal - Campo obrigatório.", "animalList").isValid()) 
					return null;
			}
			trocaRecintoAnimalBO.save(model, manejoAnimalMB.getAnimalDualList().getTarget());
			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return "/cras/manejoanimal/default?faces-redirect=true";
	}
	
	public String viewEdit(TrocaRecintoAnimal obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			return "/cras/trocarecintoanimal/edit?faces-redirect=true";
		}
	}
	
	public String viewDetail(TrocaRecintoAnimal obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			return "/cras/trocarecintoanimal/detail?faces-redirect=true";
		}
	}

	@Override
	public String cancel() {
		return "/cras/manejoanimal/default?faces-redirect=true";
	}


}
				