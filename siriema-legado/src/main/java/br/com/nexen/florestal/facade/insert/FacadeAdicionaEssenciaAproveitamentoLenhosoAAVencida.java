package br.com.nexen.florestal.facade.insert;

import java.util.ArrayList;
import java.util.Collection;

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoAAVencidaDestinoMaterial;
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

public class FacadeAdicionaEssenciaAproveitamentoLenhosoAAVencida extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings( "unchecked" )
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		if ( Validator.isEmpty( facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia" ) ) ) {
			FacadeUtil.sendAjaxMessage( facadeContext, "Favor informar a Espécie." );
		}

		Integer fk =
				Integer.valueOf( facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia" ).toString() );
		Essencia essencia = Essencia.findByPrimaryKey( fk );
		essencia = facadeContext.getEntityManager().merge( essencia );
		Double serraria = 0.0;
		Double palanquesMouroes = 0.0;
		Double postesLascas = 0.0;
		Double esticadoresFirmes = 0.0;
		Double lenha = 0.0;
		if ( !facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_serraria" ).equals( "" ) ) {
			serraria =
					NumberUtil.convertToDouble( facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_serraria" ).toString() );
		}

		if ( !facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_palanquesMouroes" ).equals( "" ) ) {
			palanquesMouroes =
					NumberUtil.convertToDouble( facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_palanquesMouroes" ).toString() );
		}
		if ( !facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_postesLascas" ).equals( "" ) ) {
			postesLascas =
					NumberUtil.convertToDouble( facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_postesLascas" ).toString() );
		}
		if ( !facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_esticadoresFirmes" ).equals( "" ) ) {
			esticadoresFirmes =
					NumberUtil.convertToDouble( facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_esticadoresFirmes" ).toString() );
		}
		if ( !facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_lenha" ).equals( "" ) ) {
			lenha =
					NumberUtil.convertToDouble( facadeContext.getFields().get( "AproveitamentoLenhosoAAVencidaDestinoMaterial_lenha" ).toString() );
		}
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Collection<AproveitamentoLenhosoAAVencidaDestinoMaterial> col =
				(Collection<AproveitamentoLenhosoAAVencidaDestinoMaterial>) session.get( "essencias" );

		if ( col == null ) {
			col = new ArrayList<AproveitamentoLenhosoAAVencidaDestinoMaterial>( 10 );
			session.put( "essencias", col );
		}

		if ( col != null ) {
			boolean existe = false;
			for ( AproveitamentoLenhosoAAVencidaDestinoMaterial item : col ) {
				if ( item.getEssencia().getPkEssencia().equals( fk ) ) {
					FacadeUtil.sendAjaxMessage( facadeContext, "Essa Espécie já foi adicionada." );
					existe = true;

					break;
				}
				if ( serraria + palanquesMouroes + postesLascas + esticadoresFirmes + lenha == 0 ) {
					FacadeUtil.sendAjaxMessage( facadeContext, "Você não digitou os Volumes dos Materiais" );
					existe = true;
					break;
				}
			}
			if ( !existe ) {
				AproveitamentoLenhosoAAVencidaDestinoMaterial obj =
						new AproveitamentoLenhosoAAVencidaDestinoMaterial();
				obj.setEssencia( essencia );
				obj.setSerraria( serraria );
				obj.setPalanquesMouroes( palanquesMouroes );
				obj.setPostesLascas( postesLascas );
				obj.setEsticadoresFirmes( esticadoresFirmes );
				obj.setLenha( lenha );
				col.add( obj );
			}
		}

	}

}
