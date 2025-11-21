package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.EspecieAnimal;
import br.gov.ms.imasul.siriema.entity.EspecieNomeVulgar;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IEspecieAnimalBO extends IBaseBO<EspecieAnimal> {
	
	List<EspecieNomeVulgar> getEspecieNomeVulgares(EspecieAnimal model) throws SGIException;
		
	EspecieAnimal save(EspecieAnimal model,
		List<EspecieNomeVulgar> especieNomeVulgares) throws SGIException;

	void validateAddEspecieNomesVulgares(EspecieNomeVulgar nomeVulgar,
			List<EspecieNomeVulgar> list) throws SGIException;

	List<EspecieNomeVulgar> autoCompleteByNomeVulgar(String nome) throws SGIException, Exception;
	
	List<EspecieAnimal> findFiltered(Class<EspecieAnimal> clazz,
			Map<String, Object> filters) throws SGIException;

	List<Animal> checkThisNomeVulgarAnimal(EspecieNomeVulgar model)
			throws SGIException;

	List<EspecieNomeVulgar> deleteEspecieNomeVulgares(EspecieAnimal model,
			List<EspecieNomeVulgar> list) throws SGIException;
	
}
			