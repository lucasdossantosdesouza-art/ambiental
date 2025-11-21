package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemAutoInfracao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;


@Local
public interface IPautaFiscalizacaoItemAutoInfracaoBO extends IBaseBO<PautaFiscalizacaoItemAutoInfracao> {

	PautaFiscalizacaoItemAutoInfracao save(PautaFiscalizacaoItemAutoInfracao itemAutoInfracao) throws SGIException;

}