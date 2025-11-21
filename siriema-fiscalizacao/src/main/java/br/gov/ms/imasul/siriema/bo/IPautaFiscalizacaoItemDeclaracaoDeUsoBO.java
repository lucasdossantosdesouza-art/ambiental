package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemDeclaracaoUso;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;


@Local
public interface IPautaFiscalizacaoItemDeclaracaoDeUsoBO extends IBaseBO<PautaFiscalizacaoItemDeclaracaoUso> {

	PautaFiscalizacaoItemDeclaracaoUso save(PautaFiscalizacaoItemDeclaracaoUso itemCAR) throws SGIException;

}