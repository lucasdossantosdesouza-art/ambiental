package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadePreHistoricoCTE extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		/**
		 * Conecta ao IBAMA e atualiza os dados do CTE
		 */
		try {
			Cte cte = Cte.findByPrimaryKey(facadeContext.getRequest().getXOId());
//			Pessoa pessoa = cte.getPessoa();
//			String numeroCpfCnpj = pessoa.getNumeroIdentificacao();

			// XWebServiceIBAMAUtil.atualizaDados(numeroCpfCnpj,
			// facadeContext.getEntityManager());
			facadeContext.getRequest().getHttpRequest().setAttribute("conectouIBAMA", true);
			facadeContext.getRequest().getHttpRequest().setAttribute("cte", cte);

		} catch (Exception ex) {
			facadeContext.getRequest().getHttpRequest().setAttribute("conectouIBAMA", false);
		}

	}

}
