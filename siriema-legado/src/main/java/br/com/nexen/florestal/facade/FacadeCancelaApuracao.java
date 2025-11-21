package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Apuracao;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeCancelaApuracao extends EmptyFacade {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		Integer pkApuracao = new Integer(facadeContext.getFields().get("pkApuracao").toString());
		/**
		 * Recuperando o objeto TMF a ser excluido
		 */
		Apuracao apuracao = Apuracao.findByPrimaryKey(pkApuracao);
		apuracao.setStatusImpressao(Apuracao.CANCELADO);
		apuracao = facadeContext.getEntityManager().merge(apuracao);
		facadeContext.getEntityManager().persist(apuracao);
	}
}
