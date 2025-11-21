package br.gov.ms.imasul.siriema.bo;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.PesagemAnimal;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IPesagemAnimalBO.class)
@Stateless(name = "PesagemAnimalBO")
public class PesagemAnimalBO extends BaseBO<PesagemAnimal> implements IPesagemAnimalBO {
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Audited
	@Override
	public PesagemAnimal save(PesagemAnimal model) throws SGIException {
		try {
			
			validateSave(model);
			
			model.setTipoManejo(TipoManejoAnimal.PESAGEM);
			
			manejoAnimalBO.save(model);
			
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void validateSave(PesagemAnimal model) {
		
		if (model.getAnimal() == null) {
			throw new SGIErrorException("É necessário no mínimo um Animal associado.");
		}
		
	}

	
	
}
			