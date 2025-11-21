package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.Atividade;
import br.com.nexen.florestal.model.PessoaAtividade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeDelete;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteAtividade extends FacadeDelete {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		Atividade atividade = Atividade.findByPrimaryKey(facadeContext.getRequest().getXOId());

		/**
		 * Não permite a exclusão de uma atividade pai
		 */
		Iterator<Atividade> atividadeColecao = atividade.getSub();
		
		if (atividadeColecao != null && atividadeColecao.hasNext()) {
			throw new FacadeWarnException(
					"Este item não pode ser excluído, pois existem dados associados a ele.");
		}

		/**
		 * Não permite a exclusão de atividades que estejam associadas a pessoas
		 */
		Iterator<PessoaAtividade> pessoaAtividadeColecao = PessoaAtividade.findPessoaAtividadeByAtividade(atividade.getPkAtividade());
		
		if (pessoaAtividadeColecao != null && pessoaAtividadeColecao.hasNext()) {
			throw new FacadeWarnException(
					"Este item não pode ser excluído, pois existem dados associados a ele.");
		}

	}
}
