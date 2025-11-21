package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeHabilitarDescontoTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException,
			FacadeWarnException {

		TipoDescontoTMF tipoDescontoTMF = TipoDescontoTMF
				.findByPrimaryKey(facadeContext.getRequest().getXOId());
		tipoDescontoTMF.setHabilitado(tipoDescontoTMF.getStatusContrario());
		tipoDescontoTMF = facadeContext.getEntityManager().merge(tipoDescontoTMF);
		facadeContext.getEntityManager().persist(tipoDescontoTMF);
	}
}
