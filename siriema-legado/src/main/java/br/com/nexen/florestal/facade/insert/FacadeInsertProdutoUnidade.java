package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.ProdutoUnidade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertProdutoUnidade extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		/**
		 * Verifica se a unidade ja esta associada ao produto
		 */
		Integer fkUnidade = Integer.valueOf(facadeContext.getFields().get("unidade.pkUnidade").toString());
		Integer fkProduto = Integer.valueOf(facadeContext.getFields().get("produto.pkProduto").toString());
			
		ProdutoUnidade produtoUnidade = ProdutoUnidade.findByProdutoUnidade(fkProduto, fkUnidade);
		if (produtoUnidade != null) {
			throw new FacadeInfoException(
					"Essa unidade já está associada a esse produto.");
		}
	}
}
