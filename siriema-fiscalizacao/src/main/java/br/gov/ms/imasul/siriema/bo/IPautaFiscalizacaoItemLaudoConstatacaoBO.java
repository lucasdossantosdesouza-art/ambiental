package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemLaudoConstatacao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;


@Local
public interface IPautaFiscalizacaoItemLaudoConstatacaoBO extends IBaseBO<PautaFiscalizacaoItemLaudoConstatacao> {

	PautaFiscalizacaoItemLaudoConstatacao save(PautaFiscalizacaoItemLaudoConstatacao itemLaudoConstatacao) throws SGIException;

}