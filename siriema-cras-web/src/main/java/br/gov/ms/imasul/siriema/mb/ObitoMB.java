package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IManejoAnimalBO;
import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.Obito;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class ObitoMB extends BaseMB<Obito> {
	
	private static final long serialVersionUID = 1L;


	@Inject
	ManejoAnimalMB manejoAnimalMB;
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	private Integer id = 0;
	
	public void setId(Integer id){
		this.id = id;
		this.model = bo.findById(Obito.class, id);
	}

	public Integer getId(){
		return this.id;
	}
	
	@Override
	public String save(){
		try {
			model.setTipoManejo(TipoManejoAnimal.OBITO);
			manejoAnimalBO.save(model, manejoAnimalMB.getListAnimais());
			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			log.error(null, e);
		}
		return "/cras/manejoanimal/default?faces-redirect=true";
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		this.model = getModelInstance();
		return "/cras/obito/new?faces-redirect=true";
	}
	
	public String viewDetail(Obito obj){
		model = obj;
		
		if(model == null || !model.isPersistent()){
			
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação");
			return viewDefault();
		}else{
			beginConversation();
			return "/cras/obito/detail?faces-redirect=true";
		}
		
	}
	
	@Override
	public String cancel() {
		return "/cras/manejoanimal/default?faces-redirect=true";
	}
	
	


}
