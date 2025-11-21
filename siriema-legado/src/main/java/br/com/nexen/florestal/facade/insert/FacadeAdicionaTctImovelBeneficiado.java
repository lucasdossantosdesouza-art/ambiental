package br.com.nexen.florestal.facade.insert;

import java.util.ArrayList;
import java.util.Collection;

import br.com.nexen.florestal.model.Bacia;
import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.detalhe.TctImovelBeneficiado;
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

public class FacadeAdicionaTctImovelBeneficiado extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings( "unchecked" )
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		if ( Validator.isEmpty( facadeContext.getFields().get( "TctImovelBeneficiado_imovel" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar o Imóvel." );
		}

		Integer fk =
				Integer.valueOf( facadeContext.getFields().get( "TctImovelBeneficiado_imovel" ).toString() );
		Imovel imovel = Imovel.findByPrimaryKey( fk );
		imovel = facadeContext.getEntityManager().merge( imovel );

		if ( Validator.isEmpty( facadeContext.getFields().get( "TctImovelBeneficiado_bacia" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a Bacia do Imóvel Beneficiado." );
		}

		Integer fkBacia =
				Integer.valueOf( facadeContext.getFields().get( "TctImovelBeneficiado_bacia" ).toString() );
		Bacia bacia = Bacia.findByPrimaryKey( fkBacia );
		bacia = facadeContext.getEntityManager().merge( bacia );

		Double cotas = 0.0;
		String microbaciaImovel =
				facadeContext.getFields().get( "TctImovelBeneficiado_microbaciaImovel" ).toString();
		if ( !facadeContext.getFields().get( "TctImovelBeneficiado_cotas" ).equals( "" ) ) {
			cotas =
					NumberUtil.convertToDouble( facadeContext.getFields().get( "TctImovelBeneficiado_cotas" ).toString() );
		}

		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Collection<TctImovelBeneficiado> col = (Collection<TctImovelBeneficiado>) session.get( "imoveis" );

		if ( col == null ) {
			col = new ArrayList<TctImovelBeneficiado>( 10 );
			session.put( "imoveis", col );
		}

		if ( col != null ) {
			boolean existe = false;
			for ( TctImovelBeneficiado item : col ) {
				if ( item.getImovel().getPkImovel().equals( fk ) ) {
					FacadeUtil.sendAjaxMessage( facadeContext, "Esse Imóvel já foi adicionado." );
					existe = true;

					break;
				}
			}
			if ( !existe ) {
				TctImovelBeneficiado obj = new TctImovelBeneficiado();
				obj.setImovel( imovel );
				obj.setCotas( cotas );
				obj.setBacia( bacia );
				obj.setMicrobaciaImovel( microbaciaImovel );
				col.add( obj );
			}
		}

	}

}
