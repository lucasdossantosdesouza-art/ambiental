package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.DestinacaoAnimal;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IDestinacaoAnimalBO.class)
@Stateless(name = "DestinacaoAnimalBO")
public class DestinacaoAnimalBO extends BaseBO<DestinacaoAnimal> implements IDestinacaoAnimalBO {
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Audited
	@Override
	public DestinacaoAnimal save(DestinacaoAnimal model, List<Animal> animais) throws SGIException {
		try {
						
			model.setTipoManejo(TipoManejoAnimal.DESTINACAO);
			
			manejoAnimalBO.save(model, animais);
			
			for (Animal a : animais) {
				if (a.getPropriedadesAnimal() != null) {
					a.getPropriedadesAnimal().setPresenteCRAS(false);
					a.getPropriedadesAnimal().setRecintoAtual(null);
					dao.update(a.getPropriedadesAnimal());
				}	
			}
			
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
	
}
			