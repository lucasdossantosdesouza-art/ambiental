/**
 * 
 */
package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.model.TipoProcessoDocumento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para inclusão do documento na sessão
 * 
 * @author Daniel Pires Martins
 * @since 13/07/2011
 */
public class InserirDocumentoTipoProcessoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = -5334012867862758067L;

	/**
	 * Método para validar as informações dos dados cartorários
	 * 
	 * @param request
	 * @throws ServletException
	 */
	@SuppressWarnings( "unchecked" )
	private void isValid( HttpServletRequest request ) throws ServletException {
		SessionCollectionUtil session = new SessionCollectionUtil( request.getSession() );
		try {
			Validator.assertRequired( request.getParameter( "fkDocumento" ), "Documento obrigatório!" );

			if ( session.get( "listTipoProcessoDocumento" ) != null ) {
				List<TipoProcessoDocumento> listTipoProcessoDocumento = (List<TipoProcessoDocumento>) session.get( "listTipoProcessoDocumento" );
				if ( listTipoProcessoDocumento.size() > 0 ) {
					for ( TipoProcessoDocumento tipoProcessoDocumento : listTipoProcessoDocumento ) {
						if ( tipoProcessoDocumento.getDocumento().getPkDocumento().equals( Integer.valueOf( request.getParameter( "fkDocumento" ).toString() ) ) ) {
							throw new ServletException( "Documento já cadastrado." );
						}
					}
				}
			}

		} catch ( FacadeInfoException e ) {
			throw new ServletException( e.getMessage() );
		}
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * net.sourceforge.ajaxtags.servlets.BaseAjaxXmlAction#getXmlContent(javax
	 * .servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@SuppressWarnings( "unchecked" )
	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {
		SessionCollectionUtil session = new SessionCollectionUtil( request.getSession() );
		List<TipoProcessoDocumento> listTipoProcessoDocumento;

		try {
			// Valida as informações do documento
			this.isValid( request );

			// Teste se já existe uma lista de documentos na sessão para apenas incluir mais 1
			if ( session.get( "listTipoProcessoDocumento" ) != null ) {
				listTipoProcessoDocumento = (List<TipoProcessoDocumento>) session.get( "listTipoProcessoDocumento" );
			} else {
				listTipoProcessoDocumento = new ArrayList<TipoProcessoDocumento>();
			}

			Documento documento = Documento.findByPrimaryKey( Integer.valueOf( request.getParameter( "fkDocumento" ).toString() ) );

			TipoProcessoDocumento tipoProcessoDocumento = new TipoProcessoDocumento();
			tipoProcessoDocumento.setDocumento( documento );
			tipoProcessoDocumento.setTipoProcesso( null );

			// Adiciona um novo cartório na sessão
			listTipoProcessoDocumento.add( tipoProcessoDocumento );

			// Inclui a lista de cartórios na sessão para mostrar na página
			session.put( "listTipoProcessoDocumento", listTipoProcessoDocumento );

			return "";

		} catch ( ServletException e ) {
			return e.getMessage();
		}
	}
}