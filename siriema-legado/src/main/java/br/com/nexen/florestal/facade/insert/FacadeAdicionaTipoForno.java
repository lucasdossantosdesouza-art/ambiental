package br.com.nexen.florestal.facade.insert;

import java.util.ArrayList;
import java.util.Collection;

import br.com.nexen.florestal.model.detalhe.CarvoariaTipoForno;
import br.com.nexen.florestal.model.detalhe.TipoForno;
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

public class FacadeAdicionaTipoForno extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings( "unchecked" )
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		if ( Validator.isEmpty( facadeContext.getFields().get( "CarvoariaTipoForno_tipoForno" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar o tipo de forno." );
		}
		if ( Validator.isEmpty( facadeContext.getFields().get( "CarvoariaTipoForno_qtdeForno" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a quantidade de fornos desse tipo de forno." );
		}
		if ( Validator.isEmpty( facadeContext.getFields().get( "CarvoariaTipoForno_areaForno" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a área do forno desse tipo de forno." );
		}
		if ( Validator.isEmpty( facadeContext.getFields().get( "CarvoariaTipoForno_areaFornos" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a área total ocupada pelos fornos desse tipo de forno." );
		}
		if ( Validator.isEmpty( facadeContext.getFields().get( "CarvoariaTipoForno_producaoForno" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a produção dos fornos desse tipo de forno." );
		}
		if ( Validator.isEmpty( facadeContext.getFields().get( "CarvoariaTipoForno_qtdeFornada" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a quantidade de fornadas desse tipo de forno." );
		}
		if ( Validator.isEmpty( facadeContext.getFields().get( "CarvoariaTipoForno_capacidadeMes" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a capacidade de produção mensal desse tipo de forno." );
		}
		if ( Validator.isEmpty( facadeContext.getFields().get( "CarvoariaTipoForno_capacidadeAno" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a capacidade de produção anual desse tipo de forno." );
		}

		Integer fk =
				Integer.valueOf( facadeContext.getFields().get( "CarvoariaTipoForno_tipoForno" ).toString() );
		TipoForno tipoForno = TipoForno.findByPrimaryKey( fk );
		tipoForno = facadeContext.getEntityManager().merge( tipoForno );

		Integer qtdeForno =
				Integer.valueOf( facadeContext.getFields().get( "CarvoariaTipoForno_qtdeForno" ).toString() );
		Double areaFornos =
				NumberUtil.convertToDouble( facadeContext.getFields().get( "CarvoariaTipoForno_areaFornos" ).toString() );
		Double producaoForno =
				NumberUtil.convertToDouble( facadeContext.getFields().get( "CarvoariaTipoForno_producaoForno" ).toString() );
		Double qtdeFornada =
				NumberUtil.convertToDouble( facadeContext.getFields().get( "CarvoariaTipoForno_qtdeFornada" ).toString() );
		Double capacidadeMes =
				NumberUtil.convertToDouble( facadeContext.getFields().get( "CarvoariaTipoForno_capacidadeMes" ).toString() );
		Double capacidadeAno =
				NumberUtil.convertToDouble( facadeContext.getFields().get( "CarvoariaTipoForno_capacidadeAno" ).toString() );

		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Collection<CarvoariaTipoForno> col = (Collection<CarvoariaTipoForno>) session.get( "tipoFornos" );

		if ( col == null ) {
			col = new ArrayList<CarvoariaTipoForno>( 10 );
			session.put( "tipoFornos", col );
		}

		if ( col != null ) {
			boolean existe = false;
			for ( CarvoariaTipoForno item : col ) {
				if ( item.getTipoForno().getPkTipoForno().equals( fk ) ) {
					FacadeUtil.sendAjaxMessage( facadeContext, "Esse tipo de forno já foi adicionado." );
					existe = true;

					break;
				}
			}
			if ( !existe ) {
				CarvoariaTipoForno obj = new CarvoariaTipoForno();
				obj.setTipoForno( tipoForno );
				obj.setQtdeForno( qtdeForno );
				obj.setAreaFornos( areaFornos );
				obj.setProducaoForno( producaoForno );
				obj.setQtdeFornada( qtdeFornada );
				obj.setCapacidadeMes( capacidadeMes );
				obj.setCapacidadeAno( capacidadeAno );
				col.add( obj );
			}
		}

	}

}
