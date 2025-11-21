package br.com.nexen.florestal.facade;

import java.util.Collection;

import br.com.nexen.florestal.model.detalhe.TctImovelBeneficiado;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeRemoveTctImovelBeneficiado extends EmptyFacade {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings( "unchecked" )
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer fk = Integer.valueOf( facadeContext.getFields().get( "pkImovel" ).toString() );

		Collection<TctImovelBeneficiado> col =
				(Collection<TctImovelBeneficiado>) facadeContext.getRequest().getSession().getAttribute( "imoveis" );

		if ( col != null ) {
			for ( TctImovelBeneficiado item : col ) {
				if ( item.getImovel().getPkImovel().equals( fk ) ) {
					col.remove( item );
					break;
				}
			}
		}
	}

}
