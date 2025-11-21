package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.AtividadeProdutoOriginado;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeDelete;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteAtividadeProdutoOriginado extends FacadeDelete {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		AtividadeProdutoOriginado atividadeProdutoOriginado = AtividadeProdutoOriginado
				.findByPrimaryKey(facadeContext.getRequest().getXOId());

		Iterator<AtividadeProdutoOriginado> atividadeProdutoColecao = AtividadeProdutoOriginado.
		findAtividadeProdutoOriginadoByFkAtividadeAndPkAtividadeProdutoOriginado(atividadeProdutoOriginado.getAtividade().getPkAtividade(), 
				atividadeProdutoOriginado.getPkAtividadeProdutoOriginado());
		
		if (atividadeProdutoColecao == null) {
			throw new FacadeInfoException(
					"Exclusão não permitida. A Atividade deve conter pelo menos um Produto Originado.");
		}
	}

}
