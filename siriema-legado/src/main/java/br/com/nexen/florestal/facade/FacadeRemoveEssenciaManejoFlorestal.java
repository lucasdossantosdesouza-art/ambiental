package br.com.nexen.florestal.facade;

import java.util.Collection;

import br.com.nexen.florestal.model.detalhe.ManejoFlorestalVolumeExploravel;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeRemoveEssenciaManejoFlorestal extends EmptyFacade {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings( "unchecked" )
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer fk = Integer.valueOf( facadeContext.getFields().get( "pkEssencia" ).toString() );

		Collection<ManejoFlorestalVolumeExploravel> col =
				(Collection<ManejoFlorestalVolumeExploravel>) facadeContext.getRequest().getSession().getAttribute( "essencias" );

		if ( col != null ) {
			for ( ManejoFlorestalVolumeExploravel item : col ) {
				if ( item.getEssencia().getPkEssencia().equals( fk ) ) {
					col.remove( item );
					break;
				}
			}
		}
	}

}
