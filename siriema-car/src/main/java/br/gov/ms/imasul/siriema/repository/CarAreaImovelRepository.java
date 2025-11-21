package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.entity.AreaImovel;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CarAreaImovelRepository extends BaseNonEjbBO<AreaImovel> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	public List<AreaImovel> getAreaImoveis(CAR model) throws SGIException {
		try {
			return dao.<AreaImovel>runNamedQuery("AreaImovel.findAllByCAR")
					.setParam("cAR", model)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public Map<ClasseAreaImovel, AreaImovel> getMapFeicoes(CAR model) {
		List<AreaImovel> areas = getAreaImoveis(model);
		Map<ClasseAreaImovel, AreaImovel> map = new HashMap<ClasseAreaImovel, AreaImovel>();

		for (AreaImovel ai : areas) {
			map.put(ai.getClasse(), ai);
		}

		return map;
	}
}
