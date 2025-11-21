package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.OutroTipoManejo;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IOutroTipoManejoBO extends IBaseBO<OutroTipoManejo> {

	OutroTipoManejo save(OutroTipoManejo model) throws SGIException;

	OutroTipoManejo save(OutroTipoManejo model, List<Animal> animais)
			throws SGIException;
	
}
			