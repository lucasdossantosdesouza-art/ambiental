package br.com.nexen.florestal.facade.load;

import java.util.List;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.Tct;
import br.com.nexen.florestal.model.detalhe.TctImovelBeneficiado;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class LoadTct extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );

		Tct tct = (Tct) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );
		if ( tct != null && tct.getPkTct() != null ) {

			/**
			 * Carrega os Imóveis
			 */
			List<TctImovelBeneficiado> imoveis = TctImovelBeneficiado.findAllByTct( tct );
			session.put( "imoveis", imoveis );
		}
	}

}
