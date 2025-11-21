/**
 * 
 */
package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.florestal.model.TipoProcessoDocumento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.jpa.JPAUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para excluir o documento do banco ou da sessão
 * 
 * @author Daniel Pires Martins
 * @since 15/07/2011
 */
public class ExcluirDocumentoTipoProcessoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = 7829603874579432248L;
	private static final Logger logger = Logger.getLogger( ExcluirDocumentoTipoProcessoAjax.class );

	private TipoProcesso tipoProcesso = null;

	/**
	 * Validação da tentativa de exclusão do documento
	 * 
	 * @param request
	 * @param response
	 * @throws FacadeInfoException
	 */
	private void isValid( HttpServletRequest request, HttpServletResponse response ) throws FacadeInfoException {
		Validator.assertRequiredAtLeast( "Código do tipo de processo/documento obrigatório!", request.getParameter( "pkTipoProcessoDocumento" ), request.getParameter( "indiceDocumento" ) );

		if ( request.getParameter( "pkTipoProcessoDocumento" ) != null && !request.getParameter( "pkTipoProcessoDocumento" ).equals( "" ) ) {
			TipoProcessoDocumento tipoProcessoDocumento = TipoProcessoDocumento.findByPrimaryKey( Integer.valueOf( request.getParameter( "pkTipoProcessoDocumento" ) ) );
			List<TipoProcessoDocumento> listTipoProcessoDocumento = TipoProcessoDocumento.findByTipoProcesso( tipoProcessoDocumento.getTipoProcesso().getPkTipoProcesso() );
			if ( listTipoProcessoDocumento != null && listTipoProcessoDocumento.size() > 0 ) {
				if ( listTipoProcessoDocumento.size() == 1 ) {
					throw new FacadeInfoException( "É necessário pelo menos 1 documento." );
				}
				this.tipoProcesso = tipoProcessoDocumento.getTipoProcesso();
			}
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

		try {
			this.isValid( request, response );

			// Verifica se o parâmetro passado eh o código do documento para remover
			// do banco
			if ( request.getParameter( "pkTipoProcessoDocumento" ) != null && !request.getParameter( "pkTipoProcessoDocumento" ).equals( "" ) ) {

				Integer pkTipoProcessoDocumento = Integer.valueOf( request.getParameter( "pkTipoProcessoDocumento" ) );
				TipoProcessoDocumento tipoProcessoDocumento = TipoProcessoDocumento.findByPrimaryKey( pkTipoProcessoDocumento );

				EntityManager entityManager = JPAUtil.createEntityManager();
				entityManager.getTransaction().begin();
				try {
					entityManager.remove( entityManager.merge( tipoProcessoDocumento ) );
					entityManager.getTransaction().commit();
					logger.info( "REMOÇÃO POR OBJETO - pkTipoProcessoDocumento: " + pkTipoProcessoDocumento );
					this.atualizarSessaoTipoProcessoDocumento( request, response );
				} catch ( Exception e ) {
					entityManager.getTransaction().rollback();
					throw new ServletException( e );
				}
				// Verifica se o parâmetro passado eh o índice do cartório para
				// remover apenas da sessão
			} else {
				if ( session.get( "listTipoProcessoDocumento" ) != null ) {
					Integer indiceDocumento = Integer.valueOf( request.getParameter( "indiceDocumento" ) );
					List<TipoProcessoDocumento> listTipoProcessoDocumento = (List<TipoProcessoDocumento>) session.get( "listTipoProcessoDocumento" );
					listTipoProcessoDocumento.remove( indiceDocumento.intValue() );
					request.getSession().setAttribute( "listTipoProcessoDocumento", listTipoProcessoDocumento );
					logger.info( "REMOÇÃO POR ÍNDICE - indice: " + indiceDocumento );
				}
			}

			return "";

		} catch ( FacadeInfoException e ) {
			return e.getMessage();
		}
	}

	/**
	 * Método para atualizar a lista de documentos na sessão
	 * 
	 * @param request
	 * @param response
	 * @throws ServletException
	 */
	private void atualizarSessaoTipoProcessoDocumento( HttpServletRequest request, HttpServletResponse response ) throws ServletException {
		SessionCollectionUtil session = new SessionCollectionUtil( request.getSession() );

		session.put( "listTipoProcessoDocumento", TipoProcessoDocumento.findByTipoProcesso( this.tipoProcesso.getPkTipoProcesso() ) );
	}
}