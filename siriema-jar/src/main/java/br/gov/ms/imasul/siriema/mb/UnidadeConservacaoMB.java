package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IUnidadeConservacaoBO;
import br.gov.ms.imasul.siriema.domain.DominioUnidadeConservacao;
import br.gov.ms.imasul.siriema.domain.GrupoUnidadeConservacao;
import br.gov.ms.imasul.siriema.entity.UnidadeConservacao;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 *
 */
@Named
@ConversationScoped
public class UnidadeConservacaoMB extends BaseMB<UnidadeConservacao> {
	
	@EJB IUnidadeConservacaoBO unidadeConservacaoBO;

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	public List<UnidadeConservacao> getListByDominioAndGrupo() {
		try {
			if (list == null) {
				list = unidadeConservacaoBO.getListByDominioAndGrupo(DominioUnidadeConservacao.PUBLICO, GrupoUnidadeConservacao.PROTECAO_INTEGRAL);
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;
	}
}