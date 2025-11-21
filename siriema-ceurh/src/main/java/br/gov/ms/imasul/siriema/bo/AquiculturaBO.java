package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Aquicultura;
import br.gov.ms.imasul.siriema.entity.AquiculturaCultura;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IAquiculturaBO.class)
@Stateless(name = "AquiculturaBO")
public class AquiculturaBO extends BaseBO<Aquicultura> implements IAquiculturaBO {

	/**
	 *
	 */
	@Override
	public List<AquiculturaCultura> getCulturas(Aquicultura model) throws SGIException {
		try {
			return dao.<AquiculturaCultura> runNamedQuery("AquiculturaCultura.findAllByAquicultura")
						.setParam("aquicultura", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public void deleteCulturas(Aquicultura model) throws SGIException {
		try {
			dao.deleteCollection(model, AquiculturaCultura.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
		model.getCulturas().clear();
	}

	/**
	 *
	 */
	@Override
	public void insertCulturas(Aquicultura model, List<AquiculturaCultura> list) throws SGIException {
		for (AquiculturaCultura item : list) {
			item.setAquicultura(model);
			item.setId(null); // Utilizado para reinserção de objetos removidos pelo delete mas mantidos na lista
			dao.insert(item);
		}
		if (list.isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

}