package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemNotificacao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;


@Local
public interface IPautaFiscalizacaoItemNotificacaoBO extends IBaseBO<PautaFiscalizacaoItemNotificacao> {

	PautaFiscalizacaoItemNotificacao save(PautaFiscalizacaoItemNotificacao itemNotificacao) throws SGIException;

}