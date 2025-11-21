package br.com.nexen.florestal.facade.delete;

import javax.persistence.Query;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.SupressaoVegetal;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DeleteSupressaoVegetal extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		SupressaoVegetal supressaoVegetal =
				(SupressaoVegetal) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if ( supressaoVegetal != null && supressaoVegetal.getPkSupressaoVegetal() != null ) {

			/**
			 * Exclui as Essências
			 */
			String qryString =
					"Delete From SupressaoVegetalDestinoMaterial svdm Where svdm.supressaoVegetal.pkSupressaoVegetal = :pkSupressaoVegetal";
			Query query = facadeContext.getEntityManager().createQuery( qryString );
			query.setParameter( "pkSupressaoVegetal", supressaoVegetal.getPkSupressaoVegetal() );
			query.executeUpdate();
		}
	}

}
