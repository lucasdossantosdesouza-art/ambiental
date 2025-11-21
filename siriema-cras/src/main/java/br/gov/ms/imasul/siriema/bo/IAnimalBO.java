package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.ManejoAnimal;
import br.gov.ms.imasul.siriema.entity.PropriedadesAnimal;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAnimalBO extends IBaseBO<Animal> {
	
	List<ManejoAnimal> getManejoAnimais(Animal model) throws SGIException;
		
	Animal save(Animal model,
		List<ManejoAnimal> manejoAnimais,
		List<PropriedadesAnimal> propriedadesAnimais) throws SGIException;	

	List<Animal> findFilteredManejo(Map<String, Object> filters);
	
	List<Animal> findFilteredAnimalSemAdmissao(Map<String, Object> filters);
	
}
			