package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;

/**
 *
 */
@Local
public interface IEmpreendimentoCarBO extends IBaseBO<CAR> {

	public CAR findByNumero(String numero) throws SGIException;

}

