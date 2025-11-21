package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;
import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.validation.ConstraintViolationException;

@Default
@Stateless(name = "AnaliseTecnicaOutorgaBO")
@Local(IAnaliseTecnicaOutorgaBO.class)
public class AnaliseTecnicaOutorgaBO extends BaseBO<AnaliseTecnicaOutorga> implements IAnaliseTecnicaOutorgaBO {

    @EJB
    IAnaliseTecnicaOutorgaBO interfaceAnaliseTecnicaOutorgaBO;


    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    @Override
    public <E extends IBaseEntity> E saveAndCommit(E model) throws SGIException, ConstraintViolationException {
        return (E) super.save((AnaliseTecnicaOutorga) model);
    }

}