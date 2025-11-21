package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.TipoManejoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.OutroTipoManejo;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IOutroTipoManejoBO.class)
@Stateless(name = "OutroTipoManejoBO")
public class OutroTipoManejoBO extends BaseBO<OutroTipoManejo> implements IOutroTipoManejoBO {
	
	@EJB
	IManejoAnimalBO manejoAnimalBO;
	
	@Audited
	@Override
	public OutroTipoManejo save(OutroTipoManejo model, List<Animal> animais) throws SGIException {
		try {
			model.setTipoManejo(TipoManejoAnimal.OUTRO);
			manejoAnimalBO.save(model, animais);
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
}
			