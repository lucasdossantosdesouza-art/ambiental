package br.com.nexen.florestal.facade.insert;

import java.io.IOException;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Apuracao;
import br.com.nexen.florestal.model.DAEMSApuracao;
import br.com.nexen.florestal.util.DAEMSUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * Facade responsável por recuperar o numero do documento da DAEMS a partir do
 * documento HTML montado pela SEFAZ e seta-lo na TMF.
 * 
 * @author abrito
 * @version 1.0
 */
public class FacadeGerarDAEMSApuracao extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger( FacadeGerarDAEMSApuracao.class );

	public void execute( XFacadeContext facadeContext ) throws FacadeInfoException, FacadeErrorException, FacadeException {

		Integer pkApuracao = facadeContext.getRequest().getXOId();

		Apuracao apuracao = Apuracao.findByPrimaryKey( pkApuracao );
		// Recuperando os parametro a serem passados para a pagina da DAEMS
		String daemsURL = "";
		daemsURL = DAEMSUtil.getURL( apuracao );
		final GetMethod get = new GetMethod( daemsURL );
		get.setFollowRedirects( true );
		get.setRequestHeader( "encoding", "ISO-8859-1" );
		String html = "";
		try {
			final HttpClient client = new HttpClient();
			// Executando metodo com a pagina de geracao da DAEMS
			final int status = client.executeMethod( get );
			if ( status == HttpStatus.SC_OK ) {

				DAEMSApuracao daems = new DAEMSApuracao();

				// Obtendo o HTML da pagina
				html = get.getResponseBodyAsString();
				String[] string = html.split( "[\n]" );
				if ( string.length > 30 ) {
					String tagDocumento = string[301].trim();
					int i = tagDocumento.indexOf( "&nbsp" );

					// Recuperando o numero do documento para ser relacionado
					// com a
					// TMF atraves do objeto DAEMSTMF
					String numeroDocumento = tagDocumento.substring( 0, i );
					numeroDocumento =
							numeroDocumento.substring( numeroDocumento.length() - 14, numeroDocumento.length() );
					daems.setApuracao( apuracao );
					daems.setNumeroDAEMS( removeMascara( numeroDocumento ) );

					// Salvando a DAEMSTMF com o numero do documento DAEMS e a
					// fkTMF
					facadeContext.getEntityManager().persist( daems );

					// A String eh passada pela sessao para o JSP
					facadeContext.getRequest().getSession( true ).setAttribute( "DAEMSURL", daemsURL );

					// Chamando a pagina de retorno onde a DAEMS sera carregada
					facadeContext.getRequest().setXDestiny( "externo/DAEMSApuracao/DAEMS.jsp" );
				} else {
					throw new FacadeInfoException( "Não foi possível gerar boleto. Contactar o administrador do sistema!" );
				}

			} else if ( status == HttpStatus.SC_REQUEST_TIMEOUT ) {
				throw new IOException( "Tempo limite para recuperação das informações foi ultrapassado." );
			} else if ( status == HttpStatus.SC_NOT_FOUND ) {
				throw new FacadeInfoException( "O endereço [" + daemsURL + "] não foi encontrado." );
			} else if ( status == HttpStatus.SC_BAD_REQUEST ) {
				throw new FacadeInfoException( "A URL [" + daemsURL
						+ "] está com problema na formatação. Status " + status + " - "
						+ HttpStatus.getStatusText( status ) );
			} else if ( status == HttpStatus.SC_INTERNAL_SERVER_ERROR ) {
				throw new FacadeInfoException( "A página [" + daemsURL
						+ "] está com algum erro de codificação. Status " + status + " - "
						+ HttpStatus.getStatusText( status ) );
			} else {
				throw new FacadeInfoException( "Não foi possível processar conteudo da página [" + daemsURL
						+ "]. Status " + status + " - " + HttpStatus.getStatusText( status ) );
			}
			apuracao.setStatusPagamento( Apuracao.StatusPagamento.NAO_PAGO );
			apuracao = facadeContext.getEntityManager().merge( apuracao );
			facadeContext.getEntityManager().persist( apuracao );
		} catch ( Exception e ) {
			logger.debug( "Falha na geração do boleto e serviço da SEFAZ pode estar fora do ar!", e );
			throw new FacadeInfoException( "Não foi possível gerar boleto. Contactar o administrador do sistema!" );
		}

	}

	private String removeMascara( String documento ) {
		String numeroDocumento = documento.replace( ".", "" );
		numeroDocumento = numeroDocumento.replace( "-", "" );
		return numeroDocumento;
	}
}
