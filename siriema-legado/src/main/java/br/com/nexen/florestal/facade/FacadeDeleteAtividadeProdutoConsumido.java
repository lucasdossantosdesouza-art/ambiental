package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.AtividadeProdutoConsumido;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeDelete;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteAtividadeProdutoConsumido extends FacadeDelete {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		AtividadeProdutoConsumido atividadeProdutoConsumido = AtividadeProdutoConsumido.findByPrimaryKey(facadeContext.getRequest().getXOId());

		Iterator<AtividadeProdutoConsumido> atividadeProdutoColecao = AtividadeProdutoConsumido.findAtividadeProdutoConsumidoByAtividadeAndAtividadeProdutoConsumido(
				atividadeProdutoConsumido.getAtividade().getPkAtividade(), atividadeProdutoConsumido.getPkAtividadeProdutoConsumido());
		
		if (atividadeProdutoColecao == null) {
			throw new FacadeInfoException(
					"Exclusão não permitida. A Atividade deve conter pelo menos um Produto Consumido.");
		}
	}
}
