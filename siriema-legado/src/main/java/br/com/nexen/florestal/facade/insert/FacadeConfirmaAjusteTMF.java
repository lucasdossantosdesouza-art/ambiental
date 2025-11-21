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

public class FacadeConfirmaAjusteTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		TMF tmf = (TMF) facadeContext.getRequest().getSession(true).getAttribute("tmf");
		facadeContext.getEntityManager().persist(tmf);
		facadeContext.getEntityManager().flush();

		TMF tmfOriginal = (TMF) facadeContext.getRequest().getSession(true).getAttribute("tmfOriginal");
		tmfOriginal = facadeContext.getEntityManager().merge(tmfOriginal);
		facadeContext.getEntityManager().persist(tmfOriginal);
		facadeContext.getEntityManager().flush();
		
		
		/**
		 * Apaga todos os produtos anteriores
		 */
		String qry = "Delete From ProdutoTMF where tMF.pkTMF = :fkTMF";
		Query query = facadeContext.getEntityManager().createQuery(qry);
		query.setParameter("fkTMF", tmf.getPkTMF());
		query.executeUpdate();
						
		/**
		 * Cria os novos produtos
		 */
		List<ProdutoTMF> produtos = (List<ProdutoTMF>) facadeContext.getRequest().getSession(true)
				.getAttribute("produtos");
		if (produtos != null && !produtos.isEmpty()) {
			for (ListIterator<ProdutoTMF> iter = produtos.listIterator(); iter.hasNext();) {
				ProdutoTMF produtoTMF = iter.next();
				produtoTMF.setTMF(tmf);
				produtoTMF = facadeContext.getEntityManager().merge(produtoTMF);
				facadeContext.getEntityManager().persist(produtoTMF);
			}
		}
		
		/**
		 * Apaga todos os descontos anteriores
		 */
		qry = "Delete From DescontoTMF where tMF.pkTMF = :fkTMF";
		query = facadeContext.getEntityManager().createQuery(qry);
		query.setParameter("fkTMF", tmf.getPkTMF());
		query.executeUpdate();
		
		/**
		 * Cria os novos descontos
		 */
		List<DescontoTMF> descontos = (List<DescontoTMF>) facadeContext.getRequest().getSession(true).getAttribute(
				"descontosTMF");
		if (descontos != null && !descontos.isEmpty()) {
			for (ListIterator<DescontoTMF> iter = descontos.listIterator(); iter.hasNext();) {
				DescontoTMF descontoTMF = iter.next();
				descontoTMF.setTMF(tmf);
				descontoTMF = facadeContext.getEntityManager().merge(descontoTMF);
				facadeContext.getEntityManager().persist(descontoTMF);
			}
		}
		/**
		 * Retirando da Sessão os descontos após Confirmação do Editar Ajuste
		 */
		facadeContext.getRequest().getSession(true).setAttribute("descontosTMF", null);

	}

}
