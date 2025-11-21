package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Hidreletrica;
import br.gov.ms.imasul.siriema.entity.PrevisaoGeracaoHidreletrica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IHidreletricaBO extends IBaseBO<Hidreletrica> {

	List<PrevisaoGeracaoHidreletrica> getMesesAnos(Hidreletrica model) throws SGIException;

	Hidreletrica save(Hidreletrica model, List<PrevisaoGeracaoHidreletrica> list) throws SGIException;
}