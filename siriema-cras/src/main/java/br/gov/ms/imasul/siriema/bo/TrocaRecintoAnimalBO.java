package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.TrocaRecintoAnimal;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(ITrocaRecintoAnimalBO.class)
@Stateless(name = "TrocaRecintoAnimalBO")
public class TrocaRecintoAnimalBO extends BaseBO<TrocaRecintoAnimal> implements ITrocaRecintoAnimalBO {
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Audited
	@Override
	public TrocaRecintoAnimal save(TrocaRecintoAnimal model, List<Animal> animais) throws SGIException {
		try {
			
			model.setTipoManejo(TipoManejoAnimal.TROCA_DE_RECINTO);
			manejoAnimalBO.save(model, animais);
			
			for (Animal a : animais) {
				if (a.getPropriedadesAnimal() != null) {
					a.getPropriedadesAnimal().setRecintoAtual(model.getRecintoDestino());
					dao.update(a.getPropriedadesAnimal());
				}
			}
			
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
}
			