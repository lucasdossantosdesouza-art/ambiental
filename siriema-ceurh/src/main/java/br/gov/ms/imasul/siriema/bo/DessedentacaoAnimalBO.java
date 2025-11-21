package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.DessedentacaoAnimal;
import br.gov.ms.imasul.siriema.entity.DessedentacaoAnimalTipoEspecie;
import br.gov.ms.imasul.siriema.entity.TipoEspecie;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IDessedentacaoAnimalBO.class)
@Stateless(name = "DessedentacaoAnimalBO")
public class DessedentacaoAnimalBO extends BaseBO<DessedentacaoAnimal> implements IDessedentacaoAnimalBO {

	/**
	 *
	 */
	@Override
	public List<DessedentacaoAnimalTipoEspecie> getTipoEspecies(DessedentacaoAnimal model) throws SGIException {
		try {
			return dao.<DessedentacaoAnimalTipoEspecie> runNamedQuery("DessedentacaoAnimalTipoEspecie.findAllByDessedentacaoAnimal")
						.setParam("dessedentacaoAnimal", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public void removeTipoEspecieByDessedentacaoAnimal(DessedentacaoAnimal model, DessedentacaoAnimalTipoEspecie object){
		object = dao.update(object);
		dao.delete(object);
	}
	
	@Override
	public void addTipoEspecieByDessedentacaoAnimal(DessedentacaoAnimal model, DessedentacaoAnimalTipoEspecie object){
		object.setDessedentacaoAnimal(model);
		dao.insert(object);
	}

	@Override
	public List<TipoEspecie> getTipoEspecieByDessedentacaoAnimal(DessedentacaoAnimal model) throws SGIException{
		try {
			return dao.<TipoEspecie> runNamedQuery("DessedentacaoAnimalTipoEspecie.findAllTipoEspecieByDessedentacaoAnimal")
					.setParam("dessedentacaoAnimal", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<TipoEspecie> getTipoEspecie(DessedentacaoAnimal model)throws SGIException{
		try {
			List<TipoEspecie> tipoEspecies = new ArrayList<TipoEspecie>();
			for (TipoEspecie tipoEspecie : getTipoEspecieByDessedentacaoAnimal(model)) {
				tipoEspecies.add(tipoEspecie);
			}

			return tipoEspecies;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
		
	}
}