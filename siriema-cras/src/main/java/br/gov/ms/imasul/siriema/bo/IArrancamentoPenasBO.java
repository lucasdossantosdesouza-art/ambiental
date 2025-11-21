package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.ArrancamentoPenas;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IArrancamentoPenasBO extends IBaseBO<ArrancamentoPenas> {

	ArrancamentoPenas save(ArrancamentoPenas model) throws SGIException;
	
}
			