package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.DessedentacaoAnimal;
import br.gov.ms.imasul.siriema.entity.DessedentacaoAnimalTipoEspecie;
import br.gov.ms.imasul.siriema.entity.TipoEspecie;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDessedentacaoAnimalBO extends IBaseBO<DessedentacaoAnimal> {

	List<DessedentacaoAnimalTipoEspecie> getTipoEspecies(DessedentacaoAnimal model) throws SGIException;

	public List<TipoEspecie> getTipoEspecieByDessedentacaoAnimal(
			DessedentacaoAnimal model) throws SGIException;

	public List<TipoEspecie> getTipoEspecie(DessedentacaoAnimal model)
			throws SGIException;

	public void removeTipoEspecieByDessedentacaoAnimal(DessedentacaoAnimal model, DessedentacaoAnimalTipoEspecie object);
	
	public void addTipoEspecieByDessedentacaoAnimal(DessedentacaoAnimal model, DessedentacaoAnimalTipoEspecie object);
}