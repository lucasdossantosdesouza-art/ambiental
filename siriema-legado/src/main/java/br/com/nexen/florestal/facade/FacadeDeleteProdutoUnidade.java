package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.ProdutoUnidade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeDelete;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteProdutoUnidade extends FacadeDelete {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		ProdutoUnidade produtoUnidade = ProdutoUnidade.findByPrimaryKey(facadeContext.getRequest().getXOId());

		/** 
		 * Garante que exista pelo menos uma unidade associada a cada produto  
		 */
		Integer fkProduto = Integer.valueOf(produtoUnidade.getProduto().getPkProduto());
		Integer pkProdutoUnidade = Integer.valueOf(produtoUnidade.getPkProdutoUnidade());
		Iterator<ProdutoUnidade> iProdutoUnidade = ProdutoUnidade.findProdutoUnidadeByFkProdutoAndPkProdutoUnidade(
				fkProduto, pkProdutoUnidade);
		
		if (!iProdutoUnidade.hasNext()) {
			throw new FacadeInfoException(
					"Exclusão não permitida. O Produto deve conter pelo menos uma Unidade.");
		}

	}
}
