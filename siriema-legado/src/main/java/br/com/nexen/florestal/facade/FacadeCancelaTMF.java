package br.com.nexen.florestal.facade;

import java.util.Iterator;
import java.util.List;

import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeCancelaTMF extends EmptyFacade {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		Integer pkTMF = new Integer(facadeContext.getFields().get("pkTMF").toString());
		/**
		 * Recuperando o objeto TMF a ser excluido
		 */
		TMF tmf = TMF.findByPrimaryKey(pkTMF);
		tmf.setStatusImpressao(TMF.StatusImpressao.CANCELADA);
		/**
		 * Recuperando os produtos associados a TMF
		 */
		List<DescontoTMF> iDescontoTMF = DescontoTMF.findByTMF(pkTMF);
		for (Iterator<DescontoTMF> iterator = iDescontoTMF.iterator(); iterator.hasNext();) {
			/**
			 * Removendo os descontos associados a TMF
			 */
			DescontoTMF descontoTMF = iterator.next();
			descontoTMF = facadeContext.getEntityManager().merge(descontoTMF);
			facadeContext.getEntityManager().remove(descontoTMF);
		}
		tmf = facadeContext.getEntityManager().merge(tmf);
		facadeContext.getEntityManager().persist(tmf);
	}
}
