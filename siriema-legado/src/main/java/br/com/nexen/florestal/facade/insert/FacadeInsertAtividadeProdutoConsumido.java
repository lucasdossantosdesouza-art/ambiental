package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.AtividadeProdutoConsumido;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertAtividadeProdutoConsumido extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		/**
		 * Verifica se o produto ja esta associado a atividade
		 */

		Integer fkAtividade = (Integer) facadeContext.getFields().get(
				"fkAtividade");
		Integer fkProduto = (Integer) facadeContext.getFields()
				.get("fkProduto");
		AtividadeProdutoConsumido atividadeProdutoConsumido = (AtividadeProdutoConsumido) AtividadeProdutoConsumido
				.findByAtividadeProdutoConsumido(fkAtividade, fkProduto);

		if (atividadeProdutoConsumido != null) {
			throw new FacadeInfoException(
					"Esse produto já foi associado a essa atividade.");
		}

	}
}
