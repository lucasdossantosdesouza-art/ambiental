package br.com.nexen.florestal.facade.insert;

import java.util.Iterator;
import java.util.List;

import br.com.nexen.florestal.model.Apuracao;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeConfirmaApuracao extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		Apuracao apuracao = (Apuracao) facadeContext.getRequest().getSession().getAttribute(
				"apuracao");
		apuracao = facadeContext.getEntityManager().merge(apuracao);
		facadeContext.getEntityManager().persist(apuracao);

		List<TMF> tmfs = (List<TMF>) facadeContext.getRequest().getSession().getAttribute(
				"listatmf");

	
		for (Iterator<TMF> iterator = tmfs.iterator(); iterator.hasNext();) {
			TMF tmf = iterator.next();
			tmf.setApuracao(apuracao);
			tmf.setStatusPagamento(TMF.StatusPagamento.NAO_PAGO);
			tmf = facadeContext.getEntityManager().merge(tmf);
			facadeContext.getEntityManager().persist(tmf);
		}
		

	}

}
