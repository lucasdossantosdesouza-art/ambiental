package br.com.nexen.florestal.facade.delete;

import javax.persistence.Query;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.ManejoFlorestal;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DeleteManejoFlorestal extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		ManejoFlorestal manejoFlorestal =
				(ManejoFlorestal) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if ( manejoFlorestal != null && manejoFlorestal.getPkManejoFlorestal() != null ) {

			/**
			 * Exclui as Essências
			 */
			String qryString =
					"Delete From ManejoFlorestalVolumeExploravel mfve Where mfve.manejoFlorestal.pkManejoFlorestal = :pkManejoFlorestal";
			Query query = facadeContext.getEntityManager().createQuery( qryString );
			query.setParameter( "pkManejoFlorestal", manejoFlorestal.getPkManejoFlorestal() );
			query.executeUpdate();
		}
	}

}
