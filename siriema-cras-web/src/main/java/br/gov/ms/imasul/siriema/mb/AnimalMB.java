package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IAnimalBO;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.ManejoAnimal;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;

/**
 * 
 */
@Named
@ConversationScoped
public class AnimalMB extends BaseMB<Animal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IAnimalBO animalBO;
	
	public List<ManejoAnimal> getListManejoAnimais() {
		if (model != null && model.isPersistent()) {
			return animalBO.getManejoAnimais(model);
		}
		return null;
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(Animal.class, animalBO, filters);
		}
	}

	@Override
	public String save() {
		try {
			animalBO.save(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
}
