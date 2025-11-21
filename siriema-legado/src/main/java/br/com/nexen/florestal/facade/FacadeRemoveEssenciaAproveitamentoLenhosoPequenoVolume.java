package br.com.nexen.florestal.facade;

import java.util.Collection;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoPequenoVolumeQtdeExploravel;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeRemoveEssenciaAproveitamentoLenhosoPequenoVolume extends EmptyFacade {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private static Logger logger = Logger.getLogger(FacadeRemoveEssenciaAproveitamentoLenhosoPequenoVolume.class);
	
	@SuppressWarnings( "unchecked" )
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer fk = Integer.valueOf( facadeContext.getFields().get( "pkEssencia" ).toString() );
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> col =
				(Collection<AproveitamentoLenhosoPequenoVolumeQtdeExploravel>) session.get( "essencias" );
		
		if ( col != null ) {
			for ( AproveitamentoLenhosoPequenoVolumeQtdeExploravel item : col ) {
				if ( item.getEssencia().getPkEssencia().equals( fk ) ) {
					col.remove( item );
					break;
				}
			}
		}
	}

}
