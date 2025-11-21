package br.com.nexen.florestal.facade;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeAlteraStatusCTEsIrregulares extends EmptyFacade{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
//		Iterator<Cte> iCTEs = Cte.getCTEsIrregulares();
//		while (iCTEs.hasNext()) {
//			Cte cte = (Cte) iCTEs.next();
//			try {
//				if (cte.isRegular()) {
//					cte.setStatus(Cte.ATIVO);
//					facadeContext.getEntityManager().persist(cte);
//				}
//			} catch (Exception e) {
//				XContext.logger.error("ERROR = [" + e.getMessage() + "]");
//			}
//		}
	}

}
