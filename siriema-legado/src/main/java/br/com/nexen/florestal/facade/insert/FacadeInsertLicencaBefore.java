/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * Classe de gerenciamento da Licença para manutenção do número da licença
 * 
 * @author Daniel Pires Martins
 * @since 18/03/2011
 */
public class FacadeInsertLicencaBefore extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException,
			FacadeWarnException, FacadeInfoException {
//		String numero = Sequence.getSequence("Licenca_"+facadeContext.getRequest().getParameter("pkTipoProcesso").trim(), "numero", facadeContext.getEntityManager()).getNextValueWithoutYear(facadeContext.getEntityManager());
		
		if (facadeContext.getRequest().getSession().getAttribute("pkProcesso") == null) {
			facadeContext.getRequest().getHttpRequest().setAttribute("pkProcesso",facadeContext.getRequest().getHttpRequest().getParameter("pkProcesso"));
		}
		
//		facadeContext.getRequest().getHttpRequest().setAttribute("novoNumeroLicenca", numero);
	}
}