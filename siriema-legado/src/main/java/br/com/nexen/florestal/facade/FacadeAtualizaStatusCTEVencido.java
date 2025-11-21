package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

/**
 * Este Facade é responsável por fazer a verificação dos CTEs com status
 * "ATIVOS" que já ultrapassaram a data de validade e alterar o seu status para
 * "IRREGULAR".
 * 
 * @author Arilson Brito
 * 
 */

public class FacadeAtualizaStatusCTEVencido extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		try {
			/**
			 * Recupera os CTEs que tenha data de validade menos que a data
			 * atual e altera o status para "IRREGULAR"
			 */
			Iterator<Cte> iCTEsVencidos = Cte.getCTEsVencidos();
			while (iCTEsVencidos.hasNext()) {
				Cte cte = (Cte) iCTEsVencidos.next();
				cte.setStatus(Cte.IRREGULAR);
				facadeContext.getEntityManager().persist(cte);
			}
		} catch (Exception e) {
			XContext.logger.error("ERROR = [" + e.getMessage() + "]");
		}
	}
}
