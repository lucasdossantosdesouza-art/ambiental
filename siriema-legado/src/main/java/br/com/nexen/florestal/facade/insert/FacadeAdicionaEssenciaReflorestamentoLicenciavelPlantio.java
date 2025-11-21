package br.com.nexen.florestal.facade.insert;

import java.util.ArrayList;
import java.util.Collection;

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.florestal.model.detalhe.ReflorestamentoLicenciavelPlantio;
import br.com.nexen.florestal.model.detalhe.ReflorestamentoLicenciavelPlantio.SistemaSilvicultural;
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

public class FacadeAdicionaEssenciaReflorestamentoLicenciavelPlantio extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings( "unchecked" )
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		if ( Validator.isEmpty( facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_essencia" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a Espécie." );
		}

		Integer fk =
				Integer.valueOf( facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_essencia" ).toString() );
		Essencia essencia = Essencia.findByPrimaryKey( fk );
		essencia = facadeContext.getEntityManager().merge( essencia );
		Double areaEfetivoPlantio = 0.0;
		Double numeroMudaHectare = 0.0;
		Integer cicloCorte = 0;
		SistemaSilvicultural sistemaSilvicultural = null;
		Integer semente = 0;
		String clone = null;
		if ( !facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_areaEfetivoPlantio" ).equals( "" ) ) {
			areaEfetivoPlantio =
					NumberUtil.convertToDouble( facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_areaEfetivoPlantio" ).toString() );
		}

		if ( !facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_numeroMudaHectare" ).equals( "" ) ) {
			numeroMudaHectare =
					NumberUtil.convertToDouble( facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_numeroMudaHectare" ).toString() );
		}
		if ( !facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_cicloCorte" ).equals( "" ) ) {
			cicloCorte =
					Integer.valueOf( facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_cicloCorte" ).toString() );
		}
		if ( !facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_sistemaSilvicultural" ).equals( "" ) ) {
			Integer sistemaSil =
					Integer.valueOf( facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_sistemaSilvicultural" ).toString() );
			sistemaSilvicultural = SistemaSilvicultural.values()[sistemaSil];
		}
		if ( !facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_semente" ).equals( "" ) ) {
			semente =
					Integer.valueOf( facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_semente" ).toString() );
		}
		if ( !facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_clone" ).equals( "" ) ) {
			clone = facadeContext.getFields().get( "ReflorestamentoLicenciavelPlantio_clone" ).toString();
		}
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Collection<ReflorestamentoLicenciavelPlantio> col =
				(Collection<ReflorestamentoLicenciavelPlantio>) session.get( "essenciasPlantio" );

		if ( col == null ) {
			col = new ArrayList<ReflorestamentoLicenciavelPlantio>( 10 );
			session.put( "essenciasPlantio", col );
		}

		if ( col != null ) {
			boolean existe = false;
			for ( ReflorestamentoLicenciavelPlantio item : col ) {
				if ( item.getEspecieFlorestal().getPkEssencia().equals( fk ) ) {
					FacadeUtil.sendAjaxMessage( facadeContext, "Essa Espécie já foi adicionada." );
					existe = true;

					break;
				}
				if ( areaEfetivoPlantio == 0 ) {
					FacadeUtil.sendAjaxMessage( facadeContext, "Você não digitou a Área de Efetivo Plantio" );
					existe = true;
					break;
				}
			}
			if ( !existe ) {
				ReflorestamentoLicenciavelPlantio obj = new ReflorestamentoLicenciavelPlantio();
				obj.setEspecieFlorestal( essencia );
				obj.setAreaEfetivoPlantio( areaEfetivoPlantio );
				obj.setCicloCorte( cicloCorte );
				obj.setClone( clone );
				obj.setNumeroMudaHectare( numeroMudaHectare );
				obj.setSemente( semente );
				obj.setSistemaSilvicultural( sistemaSilvicultural );
				col.add( obj );
			}
		}

	}
}
