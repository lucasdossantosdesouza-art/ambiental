package br.com.nexen.florestal.facade.load;

import java.util.List;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.ExploracaoVegetal;
import br.com.nexen.florestal.model.detalhe.ExploracaoVegetalDestinoMaterial;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class LoadExploracaoVegetal extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );

		ExploracaoVegetal exploracaoVegetal =
				(ExploracaoVegetal) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );
		if ( exploracaoVegetal != null && exploracaoVegetal.getPkExploracaoVegetal() != null ) {

			/**
			 * Carrega as Essências
			 */
			List<ExploracaoVegetalDestinoMaterial> essencias =
					ExploracaoVegetalDestinoMaterial.findAllByExploracaoVegetal( exploracaoVegetal );
			session.put( "essencias", essencias );
		}
	}

}
