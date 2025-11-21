package br.gov.ms.imasul.siriema.bo;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.ReadmissaoAnimal;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IReadmissaoAnimalBO.class)
@Stateless(name = "ReadmissaoAnimalBO")
public class ReadmissaoAnimalBO extends BaseBO<ReadmissaoAnimal> implements IReadmissaoAnimalBO {
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Audited
	@Override
	public ReadmissaoAnimal save(ReadmissaoAnimal model) throws SGIException {
		try {
			if (model.getAnimal().getPropriedadesAnimal() != null) {
				model.getAnimal().getPropriedadesAnimal().setPresenteCRAS(true);
				dao.update(model.getAnimal().getPropriedadesAnimal());
			}
			model.setTipoManejo(TipoManejoAnimal.READMISSAO);
			manejoAnimalBO.save(model);
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
}
			