
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.AnaliseTecnicaCAR;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;
import javax.ejb.Local;
import javax.validation.ConstraintViolationException;

@Local
public interface IAnaliseTecnicaCarBO extends IBaseBO<AnaliseTecnicaCAR> {

	<E extends IBaseEntity> E saveAndCommit(E model) throws SGIException, ConstraintViolationException;

}
			