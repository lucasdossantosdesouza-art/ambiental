package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.Fluxo;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertFluxo extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException {
		facadeContext.getFields().put("valido", Fluxo.NAO);
		facadeContext.getFields().put("ativo", Fluxo.SIM);
	}

}
