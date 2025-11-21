package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemProcessoLicenca;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;


@Local
public interface IPautaFiscalizacaoItemLicencaBO extends IBaseBO<PautaFiscalizacaoItemProcessoLicenca> {

	PautaFiscalizacaoItemProcessoLicenca save(PautaFiscalizacaoItemProcessoLicenca itemLicenca) throws SGIException;

}