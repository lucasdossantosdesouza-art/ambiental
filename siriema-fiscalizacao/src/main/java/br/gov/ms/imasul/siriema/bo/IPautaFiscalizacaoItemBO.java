package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItem;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;

@Local
public interface IPautaFiscalizacaoItemBO extends IBaseBO<PautaFiscalizacaoItem> {

	PautaFiscalizacaoItem save(PautaFiscalizacaoItem item) throws SGIException;

	void delete(PautaFiscalizacaoItem item) throws SGIException;

}