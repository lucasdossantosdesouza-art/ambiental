package br.com.nexen.florestal.facade.delete;

import javax.persistence.Query;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.Tct;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DeleteTct extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Tct tct = (Tct) facadeContext.getAttribute( ProcessoBO.PERSISTED_MODEL );

		if ( tct != null && tct.getPkTct() != null ) {

			/**
			 * Exclui os Imóveis
			 */
			String qryString = "Delete From TctImovelBeneficiado tib Where tib.tct.pkTct = :pkTct";
			Query query = facadeContext.getEntityManager().createQuery( qryString );
			query.setParameter( "pkTct", tct.getPkTct() );
			query.executeUpdate();
		}
	}

}
