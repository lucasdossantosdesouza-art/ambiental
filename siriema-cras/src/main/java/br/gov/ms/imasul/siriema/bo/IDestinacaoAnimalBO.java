package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.DestinacaoAnimal;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDestinacaoAnimalBO extends IBaseBO<DestinacaoAnimal> {

	DestinacaoAnimal save(DestinacaoAnimal model) throws SGIException;

	DestinacaoAnimal save(DestinacaoAnimal model, List<Animal> animais)
			throws SGIException;
	
}
			