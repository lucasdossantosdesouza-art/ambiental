package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.sgi.crud.entity.IBaseEntity;

public interface IValidation<E extends IBaseEntity> {

    String execute(E model);
}
