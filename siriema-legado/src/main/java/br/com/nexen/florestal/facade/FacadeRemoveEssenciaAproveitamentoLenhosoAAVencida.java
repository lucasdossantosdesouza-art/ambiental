package br.com.nexen.florestal.facade;

import java.util.Collection;

import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoAAVencidaDestinoMaterial;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeRemoveEssenciaAproveitamentoLenhosoAAVencida extends EmptyFacade {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings( "unchecked" )
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer fk = Integer.valueOf( facadeContext.getFields().get( "pkEssencia" ).toString() );

		Collection<AproveitamentoLenhosoAAVencidaDestinoMaterial> col =
				(Collection<AproveitamentoLenhosoAAVencidaDestinoMaterial>) facadeContext.getRequest().getSession().getAttribute( "essencias" );

		if ( col != null ) {
			for ( AproveitamentoLenhosoAAVencidaDestinoMaterial item : col ) {
				if ( item.getEssencia().getPkEssencia().equals( fk ) ) {
					col.remove( item );
					break;
				}
			}
		}
	}

}
