package br.com.nexen.florestal.facade.insert;

import java.util.List;
import java.util.ListIterator;

import javax.persistence.Query;

import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeConfirmaTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		TMF tmf = (TMF) facadeContext.getRequest().getSession(true).getAttribute("tmf");
		tmf = facadeContext.getEntityManager().merge(tmf);
		facadeContext.getEntityManager().persist(tmf);
		facadeContext.getEntityManager().flush();
		
		/**
		 * Apaga todos os produtos anteriores
		 */
		String qryProdutos = "Delete From ProdutoTMF Where tMF.pkTMF = :pkTMF";
		Query queryProdutos = facadeContext.getEntityManager().createQuery(qryProdutos);
		queryProdutos.setParameter("pkTMF", tmf.getPkTMF());
		queryProdutos.executeUpdate();
		
		/**
		 * Cria os novos produtos
		 */
		List<?> produtos = (List<?>) facadeContext.getRequest().getSession(true).getAttribute("produtos");
		if (produtos != null && !produtos.isEmpty()) {
			for (ListIterator<?> iter = produtos.listIterator(); iter.hasNext();) {
				ProdutoTMF produtoTMF = (ProdutoTMF) iter.next();
				produtoTMF.setTMF(tmf);
				produtoTMF = facadeContext.getEntityManager().merge(produtoTMF);
				facadeContext.getEntityManager().persist(produtoTMF);
			}
		}
		
		/**
		 * Apaga todos os descontos anteriores
		 */
		String qryDescontos = "Delete From DescontoTMF Where tMF.pkTMF = :pkTMF";
		Query queryDescontos = facadeContext.getEntityManager().createQuery(qryDescontos);
		queryDescontos.setParameter("pkTMF", tmf.getPkTMF());
		queryDescontos.executeUpdate();
		
		/**
		 * Cria os novos descontos
		 */
		List<?> descontos = (List<?>) facadeContext.getRequest().getSession(true).getAttribute("descontosTMF");
		if (descontos != null && !descontos.isEmpty()) {
			for (ListIterator<?> iter = descontos.listIterator(); iter.hasNext();) {
				DescontoTMF descontoTMF = (DescontoTMF)iter.next();
				descontoTMF.setTMF(tmf);
//				descontoTMF = facadeContext.getEntityManager().merge(descontoTMF);
				facadeContext.getEntityManager().persist(descontoTMF);
			}
		}

		/**
		 * Retirando da Sessão os descontos após Confirmação 
		 */
		facadeContext.getRequest().getSession(true).removeAttribute("descontosTMF");

	}

}
