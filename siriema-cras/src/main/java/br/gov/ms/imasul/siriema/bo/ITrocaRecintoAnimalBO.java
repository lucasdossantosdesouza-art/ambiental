package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.TrocaRecintoAnimal;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ITrocaRecintoAnimalBO extends IBaseBO<TrocaRecintoAnimal> {

	TrocaRecintoAnimal save(TrocaRecintoAnimal model) throws SGIException;

	TrocaRecintoAnimal save(TrocaRecintoAnimal model, List<Animal> animais)
			throws SGIException;
	
}
			