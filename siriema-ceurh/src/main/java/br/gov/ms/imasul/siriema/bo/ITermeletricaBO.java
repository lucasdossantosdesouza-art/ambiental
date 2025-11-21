package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.PrevisaoGeracaoTermeletrica;
import br.gov.ms.imasul.siriema.entity.Termeletrica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ITermeletricaBO extends IBaseBO<Termeletrica> {

	List<PrevisaoGeracaoTermeletrica> getMesesAnos(Termeletrica model) throws SGIException;

	Termeletrica save(Termeletrica model, List<PrevisaoGeracaoTermeletrica> list) throws SGIException;
}