
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.domain.DominioUnidadeConservacao;
import br.gov.ms.imasul.siriema.domain.GrupoUnidadeConservacao;
import br.gov.ms.imasul.siriema.entity.UnidadeConservacao;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "UnidadeConservacaoBO")
@Local(IUnidadeConservacaoBO.class)
public class UnidadeConservacaoBO extends BaseBO<UnidadeConservacao> implements IUnidadeConservacaoBO {

	@Override
	public List<UnidadeConservacao> getListByDominioAndGrupo(
			DominioUnidadeConservacao dominio, GrupoUnidadeConservacao grupo)
			throws SGIException {
		try {
			return dao.<UnidadeConservacao> runNamedQuery("UnidadeConservacao.findAllByDominioAndGrupo")
						.setParam("dominio", dominio)
						.setParam("grupo", grupo)
						.getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
}
			