package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.AnaliseClinicaAnimal;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAnaliseClinicaAnimalBO extends IBaseBO<AnaliseClinicaAnimal> {

	public AnaliseClinicaAnimal save(AnaliseClinicaAnimal model) throws SGIException;
	
}
			