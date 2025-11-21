package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.CTEDocumento;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeReceberDocumento extends FacadeUpdate{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void afterExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException,
			FacadeWarnException {
		
		CTEDocumento documento = (CTEDocumento)facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);
		documento.setStatus(CTEDocumento.APROVADO);
		documento = facadeContext.getEntityManager().merge(documento);
		facadeContext.getEntityManager().persist(documento);
	}

}
