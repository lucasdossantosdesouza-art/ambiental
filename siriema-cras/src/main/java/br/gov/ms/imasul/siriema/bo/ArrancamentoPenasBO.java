package br.gov.ms.imasul.siriema.bo;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.ArrancamentoPenas;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IArrancamentoPenasBO.class)
@Stateless(name = "ArrancamentoPenasBO")
public class ArrancamentoPenasBO extends BaseBO<ArrancamentoPenas> implements IArrancamentoPenasBO {
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Audited
	@Override
	public ArrancamentoPenas save(ArrancamentoPenas model) throws SGIException {
		try {
			
			validateSave(model);
			
			model.setTipoManejo(TipoManejoAnimal.ARRANCAR_PENAS);
			
			manejoAnimalBO.save(model);
			
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void validateSave(ArrancamentoPenas model) {
		
		if (model.getAnimal() == null) {
			throw new SGIErrorException("É necessário no mínimo um Animal associado.");
		}
		
	}

	
	
}
			