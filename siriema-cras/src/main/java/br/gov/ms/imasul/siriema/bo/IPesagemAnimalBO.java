package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.PesagemAnimal;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IPesagemAnimalBO extends IBaseBO<PesagemAnimal> {

	PesagemAnimal save(PesagemAnimal model) throws SGIException;
	
}
			