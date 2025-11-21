/**
 * 
 */
package br.com.nexen.florestal.facade;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * Classe para limpar a sessão com a lista de dados cartorários
 * 
 * @author Daniel Pires Martins
 * @since 24/03/2011
 */
public class FacadeLimparSessaoCartorioImovel extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException,
			FacadeWarnException, FacadeInfoException {
		facadeContext.getRequest().getHttpRequest().getSession()
				.removeAttribute("listCartorioImovel");
	}
}