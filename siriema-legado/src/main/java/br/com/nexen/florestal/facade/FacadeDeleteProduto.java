package br.com.nexen.florestal.facade;

import java.util.Iterator;

import javax.persistence.Query;

import br.com.nexen.florestal.model.Produto;
import br.com.nexen.florestal.model.ProdutoUnidade;
import br.com.nexen.florestal.util.ColecaoUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeDelete;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteProduto extends FacadeDelete {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		Produto produto = Produto.findByPrimaryKey(facadeContext.getRequest().getXOId());

		/**
		 * Não permite a exclusão de produtos que possuam unidades associadas,
		 * estando essas unidades associadas a imóveis. 
		 * Caso contrário, exclui as unidades.
		 */
		String qry = "select pu from ProdutoUnidade pu where pu.produto.pkProduto =:pkProduto";
		Query query = facadeContext.getEntityManager().createQuery(qry);
		query.setParameter("pkProduto",produto.getPkProduto());
		Iterator<?> produtoUnidadeColecao = ColecaoUtil.getIterator(query.getResultList());
		
		while (produtoUnidadeColecao.hasNext()) {
			ProdutoUnidade produtoUnidade = (ProdutoUnidade) produtoUnidadeColecao.next();
			facadeContext.getEntityManager().remove(produtoUnidade);
		}
	}

}
