package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Produto;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeHabilitarProduto extends EmptyFacade {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException,
			FacadeWarnException {
		
		Produto produto = Produto.findByPrimaryKey(facadeContext.getRequest().getXOId());
		produto.setStatus(produto.getStatusContrario());
		produto = facadeContext.getEntityManager().merge(produto);
		facadeContext.getEntityManager().persist(produto);
	}

}
