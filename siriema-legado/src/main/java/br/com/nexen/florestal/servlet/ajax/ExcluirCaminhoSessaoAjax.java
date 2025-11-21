/**
 * 
 */
package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.util.SessionCollectionUtil;

/**
 * Classe para excluir o caminho da sessão
 * 
 * Parâmetro: indice
 * 
 * @author Daniel Pires Martins
 * @since 15/08/2011
 * 
 */
public class ExcluirCaminhoSessaoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = 5646940895365502374L;
	private static final Logger logger = Logger.getLogger( ExcluirCaminhoSessaoAjax.class );

	/*
	 * (non-Javadoc)
	 * @see
	 * net.sourceforge.ajaxtags.servlets.BaseAjaxXmlAction#getXmlContent(javax.servlet.http.HttpServletRequest
	 * , javax.servlet.http.HttpServletResponse)
	 */
	@SuppressWarnings( "unchecked" )
	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {
		SessionCollectionUtil session = new SessionCollectionUtil( request.getSession() );
		List<Caminho> listCaminho = null;

		Integer indice = Integer.valueOf( request.getParameter( "indice" ).toString() );

		if ( session.get( "listCaminho" ) != null ) {
			listCaminho = (List<Caminho>) session.get( "listCaminho" );
			listCaminho.remove( indice.intValue() );

			logger.info( "REMOÇÃO POR ÍNDICE - indice: " + indice );
		}

		session.put( "listCaminho", listCaminho );
		return "";
	}
}