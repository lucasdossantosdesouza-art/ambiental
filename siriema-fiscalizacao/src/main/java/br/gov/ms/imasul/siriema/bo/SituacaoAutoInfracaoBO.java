
package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.SituacaoAutoInfracao;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(ISituacaoAutoInfracaoBO.class)
@Stateless(name = "SituacaoAutoInfracaoBO")
public class SituacaoAutoInfracaoBO extends BaseBO<SituacaoAutoInfracao> implements ISituacaoAutoInfracaoBO {

	/*
	 * 
	 */
	@Override
	public SituacaoAutoInfracao findByCodigo(String codigo) throws SGIException {
		return dao.<SituacaoAutoInfracao>runNamedQuery("SituacaoAutoInfracao.findByCodigo").setParam("codigo", codigo).getSingleResult();
	}

}
	