package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.UnidadeConservacao;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeleteUnidadeConservacao extends EmptyFacade{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		Integer pkUC = facadeContext.getRequest().getXOId();
		UnidadeConservacao uc = UnidadeConservacao.findByPrimaryKey(pkUC);
		uc.setActive(UnidadeConservacao.NAO);
		facadeContext.getEntityManager().persist(uc);
	}

}
