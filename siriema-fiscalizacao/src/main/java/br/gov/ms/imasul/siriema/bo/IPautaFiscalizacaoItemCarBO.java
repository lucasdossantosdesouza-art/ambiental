package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemCAR;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;


@Local
public interface IPautaFiscalizacaoItemCarBO extends IBaseBO<PautaFiscalizacaoItemCAR> {

	PautaFiscalizacaoItemCAR save(PautaFiscalizacaoItemCAR itemCAR) throws SGIException;

}