package br.com.nexen.florestal.facade.insert;

import java.io.IOException;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.methods.GetMethod;

import br.com.nexen.florestal.model.DAEMS;
import br.com.nexen.florestal.model.DAEMSTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.florestal.util.DAEMSUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

/**
 * Facade responsável por recuperar o numero do documento da DAEMS a partir do
 * documento HTML montado pela SEFAZ e seta-lo na TMF.
 * 
 * @author abrito
 * @version 1.0
 */
public class FacadeGerarDAEMSTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute( XFacadeContext facadeContext ) throws FacadeInfoException, FacadeErrorException, FacadeException {

		Integer pkTMF = new Integer( facadeContext.getFields().get( "pkTMF" ).toString() );
		TMF tmf = TMF.findByPrimaryKey( pkTMF );
		// Recuperando os parametro a serem passados para a pagina da DAEMS
		String daemsURL = "";
		if ( facadeContext.getRequest().getSession( true ).getAttribute( "SEFAZ.DAEMS" ) != null ) {
			daemsURL =
					DAEMSUtil.getURL( (DAEMS) facadeContext.getRequest().getSession( true ).getAttribute( "SEFAZ.DAEMS" ));
		} else {
			daemsURL = DAEMSUtil.getURL(tmf, "SEFAZ.DAEMS.URL");
		}
		final GetMethod get = new GetMethod( daemsURL );
		get.setFollowRedirects( true );
		get.setRequestHeader( "encoding", "ISO-8859-1" );
		String html = "";
		try {
			final HttpClient client = new HttpClient();
			// Executando metodo com a pagina de geracao da DAEMS
			final int status = client.executeMethod( get );
			if ( status == HttpStatus.SC_OK ) {

				DAEMSTMF daemstmf = new DAEMSTMF();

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
					daemstmf.setTmf( tmf );
					daemstmf.setNumeroDAEMS( removeMascara( numeroDocumento ) );

					// Salvando a DAEMSTMF com o numero do documento DAEMS e a
					// fkTMF
					facadeContext.getEntityManager().persist( daemstmf );

					// Recuperando o caminho completo para mapear o caminho das
					// imagens
					// String caminhoCompleto = XContext.VariableModule
					// .getVariableByName("SEFAZ.DAEMS.URL").substring(0,
					// 27);
					// Pattern pattern = Pattern.compile("src=\"../..");
					// Matcher matcher = pattern.matcher(html);

					// Setando o caminho completo para acesso as figuras da
					// DAEMS
					// html = matcher.replaceAll("src=\"" + caminhoCompleto);

					// A String eh passada pela sessao para o JSP
					facadeContext.getRequest().getSession( true ).setAttribute( "DAEMSURL", daemsURL );

					// Chamando a pagina de retorno onde a DAEMS sera carregada
					facadeContext.getRequest().setXDestiny( "externo/DAEMS/DAEMS.jsp" );
				} else {
					facadeContext.getRequest().setXDestiny( "externo/DAEMS/ServicoIndisponivel.jsp" );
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
			tmf.setStatusPagamento( TMF.StatusPagamento.NAO_PAGO );
			facadeContext.getEntityManager().persist( tmf );
		} catch ( Exception e ) {
			XContext.logger.debug( "Falha na geração do boleto e serviço da SEFAZ pode estar fora do ar!" );
			throw new FacadeInfoException( "Não foi possível gerar boleto. Contactar o administrador do sistema!" );
		}

	}

	private String removeMascara( String documento ) {
		String numeroDocumento = documento.replace( ".", "" );
		numeroDocumento = numeroDocumento.replace( "-", "" );
		return numeroDocumento;
	}
}
