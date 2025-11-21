package br.com.nexen.florestal.facade;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeDelete;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

/**
 * Facade que exclui o tipo de processo e todos os seus relacionamentos
 * 
 * @author Ronaldo
 * 
 */
public class FacadeDeleteTipoProcesso extends FacadeDelete {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		EntityManager em = facadeContext.getEntityManager();
		XRequest request = facadeContext.getRequest();

		/**
		 * Exclui as relacoes entre esse tipo de processo e outros
		 */
		String qry = "Delete From RelacaoTipoProcesso Where tipoProcesso.pkTipoProcesso = :pkTipoProcesso "
				+ "Or tipoProcessoAssociado.pkTipoProcesso = :pkTipoProcesso";
		Query query = em.createQuery(qry);
		query.setParameter("pkTipoProcesso", request.getXOId());
		query.executeUpdate();
		
		/**
		 * Exclui as referencias legais desse tipo de processo
		 */
		qry = "Delete From TipoProcessoReferenciaLegal Where tipoProcesso.pkTipoProcesso = :pkTipoProcesso";
		query = em.createQuery(qry);
		query.setParameter("pkTipoProcesso", request.getXOId());
		query.executeUpdate();
		
		/**
		 * Exclui os tipos de empreendimento desse tipo de processo
		 */
		qry = "Delete From TipoProcessoTipoEmpreendimento Where tipoProcesso.pkTipoProcesso = :pkTipoProcesso";
		query = em.createQuery(qry);
		query.setParameter("pkTipoProcesso", request.getXOId());
		query.executeUpdate();
		
	}

}
