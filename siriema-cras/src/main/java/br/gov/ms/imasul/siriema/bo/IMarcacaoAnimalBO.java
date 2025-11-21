package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.MarcacaoAnimal;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IMarcacaoAnimalBO extends IBaseBO<MarcacaoAnimal> {

	MarcacaoAnimal save(MarcacaoAnimal model) throws SGIException;
	
}
			