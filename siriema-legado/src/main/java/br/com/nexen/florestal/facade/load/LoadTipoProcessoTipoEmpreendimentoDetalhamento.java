/**
 * 
 */
package br.com.nexen.florestal.facade.load;

import java.util.ArrayList;
import java.util.List;

import br.com.nexen.florestal.model.BlocoDetalhamento;
import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimento;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimentoCondicionanteGeral;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimentoDocumento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para carregar as informações do tipo de processo
 * 
 * @author Daniel Pires Martins
 * @since 15/07/2011
 */
public class LoadTipoProcessoTipoEmpreendimentoDetalhamento extends EmptyFacade {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Validator.assertRequired( facadeContext.getFields().get( "indiceTipoEmpreendimento" ), "Favor selecionar um item para essa operação." );
		
		
	}

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext.getRequest().getSession() );
//		session.cleanAll();
		session = new SessionCollectionUtil( facadeContext.getRequest().getSession() );
		List<TipoProcessoTipoEmpreendimento> tiposEmpreendimento =
				(List<TipoProcessoTipoEmpreendimento>) facadeContext.getRequest().getSession( true ).getAttribute( "tiposEmpreendimento" );
		Integer indice = null;
		String aux = "";
		aux =
				facadeContext.getFields().get( "indiceTipoEmpreendimento" ).toString().substring( 3, facadeContext.getFields().get( "indiceTipoEmpreendimento" ).toString().length() );
		indice = new Integer( aux.toString() );

		TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento = tiposEmpreendimento.get( indice - 1 );
		facadeContext.getRequest().getHttpRequest().setAttribute( "tipoProcessoTipoEmpreendimento", tipoProcessoTipoEmpreendimento );
		facadeContext.getRequest().getHttpRequest().setAttribute( "indiceTipoProcessoTipoEmpreendimento", indice );
		
		/**
		 * CARREGAR A LISTA DE DOCUMENTOS PARA EXIBIR O FORMULÁRIO PREENCHIDO
		 */
		session.clean("listDocumentoTipoEmpreendimento");
		List<TipoProcessoTipoEmpreendimentoDocumento> listTipoProcessoTipoEmpreendimentoDocumento =
				TipoProcessoTipoEmpreendimentoDocumento.findAllByTipoProcessoTipoEmpreendimento( tipoProcessoTipoEmpreendimento.getTipoProcesso(), tipoProcessoTipoEmpreendimento.getTipoEmpreendimento() );
		List<Documento> documentos = new ArrayList<Documento>();
		for ( TipoProcessoTipoEmpreendimentoDocumento tipoProcessoTipoEmpreendimentoDocumento : listTipoProcessoTipoEmpreendimentoDocumento ) {
			documentos.add( tipoProcessoTipoEmpreendimentoDocumento.getDocumento() );
		}

		if ( !listTipoProcessoTipoEmpreendimentoDocumento.isEmpty() ) {
			session.put( "listDocumentoTipoEmpreendimento", documentos );
		}
		/**
		 * CARREGAR A LISTA DE CONDICIONANTES GERAIS PARA EXIBIR O FORMULÁRIO PREENCHIDO
		 */
		session.clean("listTipoProcessoTipoEmpreendimentoCondicionanteGeral");
		List<TipoProcessoTipoEmpreendimentoCondicionanteGeral> listTipoProcessoTipoEmpreendimentoCondicionanteGeral =
				TipoProcessoTipoEmpreendimentoCondicionanteGeral.findByTipoProcessoTipoEmpreendimento( tipoProcessoTipoEmpreendimento.getTipoProcesso(), tipoProcessoTipoEmpreendimento.getTipoEmpreendimento() );
		session.put( "listTipoProcessoTipoEmpreendimentoCondicionanteGeral", listTipoProcessoTipoEmpreendimentoCondicionanteGeral );

		/**
		 * CARREGAR A LISTA DE BLOCO DE DETALHAMENTO PARA EXIBIR O FORMULÁRIO PREENCHIDO
		 */
//		session.clean("listBlocoDetalhamento");
		List<BlocoDetalhamento> listBlocoDetalhamento =
				BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso( tipoProcessoTipoEmpreendimento.getTipoProcesso(), tipoProcessoTipoEmpreendimento.getTipoEmpreendimento() );
		session.put( "listBlocoDetalhamento", listBlocoDetalhamento );

		facadeContext.getRequest().getHttpRequest().setAttribute("indiceTipoEmpreendimento", indice);

	}
}