package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.DocumentoReposicao;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DocumentoReposicaoBloquear extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {

		facadeContext.getFields().put("status",
				DocumentoReposicao.Status.Bloqueado.ordinal());

		facadeContext.getRequest().setXDestiny("core/CloseWindow.jsp");
	}
}