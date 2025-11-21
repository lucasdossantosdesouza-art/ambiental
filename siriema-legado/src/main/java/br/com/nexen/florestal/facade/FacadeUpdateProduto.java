package br.com.nexen.florestal.facade;

import java.util.List;

import br.com.nexen.florestal.model.Produto;
import br.com.nexen.florestal.model.ProdutoUnidade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeUpdateProduto extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		Produto produto = Produto.findByPrimaryKey(facadeContext.getRequest().getXOId());
		List<ProdutoUnidade> produtoUnidade = ProdutoUnidade.findAllProdutoUnidadeByProduto(produto);
		if (produtoUnidade==null || produtoUnidade.isEmpty()) {
			throw new FacadeInfoException(
					"Informe pelo menos uma unidade para o produto.");
		}
	}

	public void afterExecute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		Produto produto = (Produto) facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);
		facadeContext.getEntityManager().persist(produto);
	}
}
