package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.SituacaoAutoInfracao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ISituacaoAutoInfracaoBO extends IBaseBO<SituacaoAutoInfracao> {

	SituacaoAutoInfracao findByCodigo(String codigo) throws SGIException;

}
