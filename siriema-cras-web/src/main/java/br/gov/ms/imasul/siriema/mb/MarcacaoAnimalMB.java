
package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IMarcacaoAnimalBO;
import br.gov.ms.imasul.siriema.entity.MarcacaoAnimal;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class MarcacaoAnimalMB extends BaseMB<MarcacaoAnimal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	ManejoAnimalMB manejoAnimalMB;
	
	@EJB
	IMarcacaoAnimalBO marcacaoAnimalBO;
	
	private Integer id = 0;
	
	public void setId(Integer id){
		this.id = id;
		this.model = marcacaoAnimalBO.findById(MarcacaoAnimal.class, id);
	}

	public Integer getId(){
		return this.id;
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		this.model = getModelInstance();
		return "/cras/marcacaoanimal/new?faces-redirect=true";
	}

	@Override
	public String save() {
		try {
			if (model.getId() == null) {
				model.setAnimal(manejoAnimalMB.getSelectedAnimal());
				if (!validacaoUtil.assertRequired(model.getAnimal(), "Animal - Campo obrigatório.", "animalList").isValid()) 
					return null;
			}
			marcacaoAnimalBO.save(model);
			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return "/cras/manejoanimal/default?faces-redirect=true";
	}
	
	public String viewEdit(MarcacaoAnimal obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			return "/cras/marcacaoanimal/edit?faces-redirect=true";
		}
	}
	
	public String viewDetail(MarcacaoAnimal obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			return "/cras/marcacaoanimal/detail?faces-redirect=true";
		}
	}

	@Override
	public String cancel() {
		return "/cras/manejoanimal/default?faces-redirect=true";
	}


}
				