package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.ConfiguracaoTMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;

public class FacadeUpdateConfiguracaoTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		ConfiguracaoTMF configuracaoTMF = ConfiguracaoTMF
				.findByPrimaryKey(facadeContext.getRequest().getXOId());
		configuracaoTMF.setValor(NumberUtil.convertToDouble(facadeContext
				.getFields().get("valor").toString()));
		configuracaoTMF.setCoeficienteTMFAtual(NumberUtil
				.convertToDouble(facadeContext.getFields().get(
						"coeficienteTMFAtual").toString()));
		configuracaoTMF = facadeContext.getEntityManager().merge(
				configuracaoTMF);
		facadeContext.getEntityManager().persist(configuracaoTMF);

	}

}
