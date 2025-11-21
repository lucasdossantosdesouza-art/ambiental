package br.com.nexen.florestal.facade.insert;

import java.util.Collection;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.SupressaoVegetalFaixaServidao;
import br.com.nexen.florestal.model.detalhe.SupressaoVegetalFaixaServidaoDestinoMaterial;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadePersistSupressaoVegetalFaixaServidao extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SupressaoVegetalFaixaServidao supressaoVegetal =
				(SupressaoVegetalFaixaServidao) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if(supressaoVegetal.getLicenca()==null){
			/**
			 * Persiste a Essencia
			 */
			persisteEssencia( facadeContext, supressaoVegetal );
		}

	}

	@SuppressWarnings( "unchecked" )
	private void persisteEssencia( XFacadeContext facadeContext, SupressaoVegetalFaixaServidao supressaoVegetal ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Collection<SupressaoVegetalFaixaServidaoDestinoMaterial> supressaoVegetalDestinosMateriais =
				(Collection<SupressaoVegetalFaixaServidaoDestinoMaterial>) session.get( "essenciasFaixaServidao" );
		// if ( supressaoVegetalDestinosMateriais.isEmpty() ) {
		// throw new FacadeInfoException( "Nenhuma Espécie Cadastrada, favor verifique!" );
		// }

		if ( supressaoVegetalDestinosMateriais != null ) {
			for ( SupressaoVegetalFaixaServidaoDestinoMaterial supressaoVegetalDestinoMaterial : supressaoVegetalDestinosMateriais ) {
				supressaoVegetalDestinoMaterial.setSupressaoVegetalFaixaServidao( supressaoVegetal );
				facadeContext.getEntityManager().persist( supressaoVegetalDestinoMaterial );
			}
		}

	}

}
