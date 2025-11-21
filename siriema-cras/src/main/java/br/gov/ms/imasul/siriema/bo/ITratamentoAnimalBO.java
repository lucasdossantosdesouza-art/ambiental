package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.TratamentoAnimal;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ITratamentoAnimalBO extends IBaseBO<TratamentoAnimal> {

	TratamentoAnimal save(TratamentoAnimal model) throws SGIException;

	TratamentoAnimal save(TratamentoAnimal model, List<Animal> animais)
			throws SGIException;
	
}
			