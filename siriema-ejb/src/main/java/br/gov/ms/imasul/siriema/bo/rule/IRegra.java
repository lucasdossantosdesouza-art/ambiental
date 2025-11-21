package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.sgi.crud.entity.IBaseEntity;

public interface IRegra<E extends IBaseEntity> {
	
	E execute (E model);

}
