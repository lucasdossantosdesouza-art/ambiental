package br.gov.ms.imasul.siriema.bo;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.AnaliseClinicaAnimal;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IAnaliseClinicaAnimalBO.class)
@Stateless(name = "AnaliseClinicaAnimalBO")
public class AnaliseClinicaAnimalBO extends BaseBO<AnaliseClinicaAnimal> implements IAnaliseClinicaAnimalBO {
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Audited
	@Override
	public AnaliseClinicaAnimal save(AnaliseClinicaAnimal model) throws SGIException {
		try {
			
			validateSave(model);
			
			model.setTipoManejo(TipoManejoAnimal.ANALISE_CLINICA);
			
			manejoAnimalBO.save(model);
			
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void validateSave(AnaliseClinicaAnimal model) {
		
		if (model.getAnimal() == null) {
			throw new SGIErrorException("É necessário no mínimo um Animal associado.");
		}
		
	}

	
	
}
			