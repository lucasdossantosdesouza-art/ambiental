package br.gov.ms.imasul.siriema.bo;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.MarcacaoAnimal;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IMarcacaoAnimalBO.class)
@Stateless(name = "MarcacaoAnimalBO")
public class MarcacaoAnimalBO extends BaseBO<MarcacaoAnimal> implements IMarcacaoAnimalBO {
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Audited
	@Override
	public MarcacaoAnimal save(MarcacaoAnimal model) throws SGIException {
		try {
			
			if (model.getAnimal().getPropriedadesAnimal() != null) {
				model.getAnimal().getPropriedadesAnimal().setNumeroMarcacao(model.getNumeroMarcacao());
				dao.update(model.getAnimal().getPropriedadesAnimal());
			}	
			
			model.setTipoManejo(TipoManejoAnimal.MARCACAO);
			manejoAnimalBO.save(model);
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
}
			