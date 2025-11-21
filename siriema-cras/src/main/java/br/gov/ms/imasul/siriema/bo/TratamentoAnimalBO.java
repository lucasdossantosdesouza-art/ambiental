package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.TratamentoAnimal;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(ITratamentoAnimalBO.class)
@Stateless(name = "TratamentoAnimalBO")
public class TratamentoAnimalBO extends BaseBO<TratamentoAnimal> implements ITratamentoAnimalBO {
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Audited
	@Override
	public TratamentoAnimal save(TratamentoAnimal model, List<Animal> animais) throws SGIException {
		try {
			model.setTipoManejo(TipoManejoAnimal.TRATAMENTO);
			manejoAnimalBO.save(model, animais);
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
}
			