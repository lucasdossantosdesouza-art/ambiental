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
import br.com.nexen.florestal.model.Etapa;

/**
 * Classe para consulta de etapa pelo processo.
 * 
 * @author Daniel Pires Martins
 * @since 03/08/2011
 * 
 */
public class PesquisarEtapaByProcessoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = 1104780812022248229L;

	/*
	 * (non-Javadoc)
	 * @see
	 * net.sourceforge.ajaxtags.servlets.BaseAjaxXmlAction#getXmlContent(javax.servlet.http.HttpServletRequest
	 * , javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {
		StringBuffer select = new StringBuffer();
		String idCampo = request.getParameter( "idCampo" ).toString();
		String textoSelect = request.getParameter( "textoSelect" ).toString();
		Integer pkProcesso = Integer.valueOf( request.getParameter( "pkProcesso" ).toString() );

		List<Etapa> listEtapa = Etapa.findProximaEtapaByProcesso( pkProcesso );

		if ( listEtapa != null && listEtapa.size() > 0 ) {
			if ( listEtapa.size() > 1 ) {
				select.append( "<select name='" + idCampo + "' id='" + idCampo + "'>" );
				select.append( "<option value='' checked='checked'>" + textoSelect + "</option>" );
				for ( Etapa etapa : listEtapa ) {
					select.append( "<option value='" + etapa.getPkEtapa() + "'>" );
					select.append( etapa.getNome() );
					select.append( "</option>" );
				}
				select.append( "</select>" );
			} else {
				Etapa etapa = listEtapa.get( 0 );
				select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo + "' value='"
						+ etapa.getPkEtapa() + "'>" );
				select.append( etapa.getNome() );
			}
		} else {
			select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo
					+ "' value=''>Nenhum registro encontrado." );
		}
		return select.toString();
	}
}