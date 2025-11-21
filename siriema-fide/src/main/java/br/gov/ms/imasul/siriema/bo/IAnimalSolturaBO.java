package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.AnimalSoltura;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.List;

/**
 *
 */
@Local
public interface IAnimalSolturaBO extends IBaseBO<AnimalSoltura> {

	AnimalSoltura save(AnimalSoltura model) throws SGIException;

	List<AnimalSoltura> findAll() throws SGIException;

	List<AnimalSoltura> validateDelete(AnimalSoltura model, List<AnimalSoltura> animaisSolturas) throws SGIErrorException;

	boolean validateSave(AnimalSoltura model);

}
			