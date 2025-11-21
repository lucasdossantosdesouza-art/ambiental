package br.com.nexen.florestal.facade;

import java.util.List;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeDeletePessoaProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		Integer indice = null;
		String aux = "";
		if (facadeContext.getRequest().getParameter("indice") != null) {
			aux = facadeContext.getRequest().getParameter("indice").substring(3,
					facadeContext.getRequest().getParameter("indice").length());
			indice = new Integer(aux.toString());
		}
		if (indice != null) {
			if (facadeContext.getRequest().getSession(true).getAttribute("pessoas") != null) {
				List<?> pessoas = (List<?>) facadeContext.getRequest().getSession(true).getAttribute(
						"pessoas");
				pessoas.remove(indice - 1);
				facadeContext.getRequest().getSession(true).setAttribute("pessoas", pessoas);
			}
		}

	}

}
