package br.com.nexen.florestal.facade.insert;

import java.util.Collection;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.SupressaoVegetal;
import br.com.nexen.florestal.model.detalhe.SupressaoVegetalDestinoMaterial;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadePersistSupressaoVegetal extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SupressaoVegetal supressaoVegetal =
				(SupressaoVegetal) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if(supressaoVegetal.getLicenca()==null){
			/**
			 * Persiste a Essencia
			 */
			persisteEssencia( facadeContext, supressaoVegetal );
		}

	}

	@SuppressWarnings( "unchecked" )
	private void persisteEssencia( XFacadeContext facadeContext, SupressaoVegetal supressaoVegetal ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Collection<SupressaoVegetalDestinoMaterial> supressaoVegetalDestinosMateriais =
				(Collection<SupressaoVegetalDestinoMaterial>) session.get( "essencias" );
		// if ( supressaoVegetalDestinosMateriais.isEmpty() ) {
		// throw new FacadeInfoException( "Nenhuma Espécie Cadastrada, favor verifique!" );
		// }

		if ( supressaoVegetalDestinosMateriais != null ) {
			for ( SupressaoVegetalDestinoMaterial supressaoVegetalDestinoMaterial : supressaoVegetalDestinosMateriais ) {
				supressaoVegetalDestinoMaterial.setSupressaoVegetal( supressaoVegetal );
				facadeContext.getEntityManager().persist( supressaoVegetalDestinoMaterial );
			}
		}

	}

}
