
package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IDestinacaoAnimalBO;
import br.gov.ms.imasul.siriema.domain.TipoDestinacaoAnimal;
import br.gov.ms.imasul.siriema.entity.DestinacaoAnimal;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class DestinacaoAnimalMB extends BaseMB<DestinacaoAnimal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	ManejoAnimalMB manejoAnimalMB;
	
	@EJB
	IDestinacaoAnimalBO destinacaoAnimalBO;
	
	@Inject
	SearchPessoaMB searchPessoaMB;
	
	@Inject
	ImovelMB imovelMB;
	
	private Integer id = 0;
	
	public void setId(Integer id){
		this.id = id;
		this.model = destinacaoAnimalBO.findById(DestinacaoAnimal.class, id);
	}

	public Integer getId(){
		return this.id;
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		this.model = getModelInstance();
		return "/cras/destinacaoanimal/new?faces-redirect=true";
	}

	@Override
	public String save() {
		try {
			if (model.getId() == null) {
				if (!validacaoUtil.assertRequired(manejoAnimalMB.getAnimalDualList().getTarget(), "Animal - Campo obrigatório.", "animalList").isValid()) 
					return null;
			}
			
			if (model.getTipoDestinacao().equals(TipoDestinacaoAnimal.SOLTURA)) {
				
				model.setImovelSoltura(null);
				model.setPessoaResponsavel(null);
				if (model.getImovelSoltura() == null && model.getLocalDestinacao() == null) {
					facesUtil.addErrorMessage(null, "É necessário informar o Imóvel de soltura ou o Local de Destinação.");
					return null;
				}
			} else if (model.getTipoDestinacao().equals(TipoDestinacaoAnimal.FUGA) ||
						model.getTipoDestinacao().equals(TipoDestinacaoAnimal.OUTRO)) {
				model.setImovelSoltura(null);
				model.setLocalDestinacao(null);
				model.setPessoaResponsavel(null);
				// :)
			} else {
				model.setPessoaResponsavel(searchPessoaMB.getAutoCompleteSelected());
				model.setImovelSoltura(null);
				model.setLocalDestinacao(null);
			}
			
			destinacaoAnimalBO.save(model, manejoAnimalMB.getAnimalDualList().getTarget());
			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return "/cras/manejoanimal/default?faces-redirect=true";
	}
	
	public String viewEdit(DestinacaoAnimal obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			searchPessoaMB.setAutoCompleteSelected(model.getPessoaResponsavel());
			imovelMB.setImovelSelected(model.getImovelSoltura());
			return "/cras/destinacaoanimal/edit?faces-redirect=true";
		}
	}
	
	public String viewDetail(DestinacaoAnimal obj) {
		model = obj;
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			return "/cras/destinacaoanimal/detail?faces-redirect=true";
		}
	}

	@Override
	public String cancel() {
		return "/cras/manejoanimal/default?faces-redirect=true";
	}


}
				