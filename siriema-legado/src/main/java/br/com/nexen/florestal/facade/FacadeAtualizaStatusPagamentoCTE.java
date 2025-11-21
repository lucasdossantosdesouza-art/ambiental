package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.PagamentoCTE;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

/**
 * Este Facade é responsável por fazer a verificação dos pagamentos do CTE com
 * status "PENDENTE" que já ultrapassaram a data de vencimento e alterar o seu
 * status para "ATRASADO" e altera o status do CTE associado para "IRREGULAR".
 * 
 * @author Arilson Brito
 * 
 */
public class FacadeAtualizaStatusPagamentoCTE extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		try {
			/**
			 * Recupera os Pagamentos do CTE que tenha data de vencimento menor
			 * que a data atual e altera o status para "ATRASADO" e altera o
			 * status do CTE associado para "IRREGULAR"
			 */
			Iterator<PagamentoCTE> iPagamentosCTE = PagamentoCTE.getPagamentosCTEVencidos();
			while (iPagamentosCTE.hasNext()) {
				PagamentoCTE pagamentoCTE = (PagamentoCTE) iPagamentosCTE
						.next();
				Cte cte = pagamentoCTE.getCte();
				pagamentoCTE.setStatus(PagamentoCTE.ATRASADO);
				cte.setStatus(Cte.IRREGULAR);
				facadeContext.getEntityManager().persist(pagamentoCTE);
				facadeContext.getEntityManager().persist(cte);
			}
		} catch (Exception e) {
			XContext.logger.error("ERROR = [" + e.getMessage() + "]");
		}
	}
}
