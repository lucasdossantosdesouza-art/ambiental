package br.com.nexen.florestal.facade.insert;

import java.util.ArrayList;
import java.util.Collection;

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.florestal.model.detalhe.ManejoFlorestalVolumeExploravel;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

public class FacadeAdicionaEssenciaManejoFlorestal extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings( "unchecked" )
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		if ( Validator.isEmpty( facadeContext.getFields().get( "ManejoFlorestalVolumeExploravel_essencia" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a Espécie." );
		}

		Integer fk =
				Integer.valueOf( facadeContext.getFields().get( "ManejoFlorestalVolumeExploravel_essencia" ).toString() );
		Essencia essencia = Essencia.findByPrimaryKey( fk );
		essencia = facadeContext.getEntityManager().merge( essencia );
		Double volumeExploravel = 0.0;
		if ( !facadeContext.getFields().get( "ManejoFlorestalVolumeExploravel_volumeExploravel" ).equals( "" ) ) {
			volumeExploravel =
					NumberUtil.convertToDouble( facadeContext.getFields().get( "ManejoFlorestalVolumeExploravel_volumeExploravel" ).toString() );
		}
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Collection<ManejoFlorestalVolumeExploravel> col =
				(Collection<ManejoFlorestalVolumeExploravel>) session.get( "essencias" );

		if ( col == null ) {
			col = new ArrayList<ManejoFlorestalVolumeExploravel>( 10 );
			session.put( "essencias", col );
		}

		if ( col != null ) {
			boolean existe = false;
			for ( ManejoFlorestalVolumeExploravel item : col ) {
				if ( item.getEssencia().getPkEssencia().equals( fk ) ) {
					FacadeUtil.sendAjaxMessage( facadeContext, "Essa Espécie já foi adicionada." );
					existe = true;

					break;
				}
				if ( volumeExploravel == 0 ) {
					FacadeUtil.sendAjaxMessage( facadeContext, "Você não digitou os Volumes das Espécies" );
					existe = true;
					break;
				}
			}
			if ( !existe ) {
				ManejoFlorestalVolumeExploravel obj = new ManejoFlorestalVolumeExploravel();
				obj.setEssencia( essencia );
				obj.setVolumeExploravel( volumeExploravel );
				col.add( obj );
			}
		}

	}

}
