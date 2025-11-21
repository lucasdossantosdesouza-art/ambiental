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
import br.com.nexen.florestal.model.Processo;

/**
 * Classe para pesquisar o processo e gerar um Dropdown
 * 
 * @author Daniel Pires Martins
 * @since 04/08/2011
 */
public class PesquisarProcessoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = -8808152611079946837L;

	/*
	 * (non-Javadoc)
	 * @see
	 * net.sourceforge.ajaxtags.servlets.BaseAjaxXmlAction#getXmlContent(javax.servlet.http.HttpServletRequest
	 * , javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {
		StringBuffer select = new StringBuffer();
		String txtSearch = request.getParameter( "txtSearch" );
		String textoSelect = request.getParameter( "textoSelect" );
		String idCampo = request.getParameter( "idCampo" );

		List<Processo> listProcesso =
				Processo.findByNumeroSpiDataNomeEmpreendimentoTipoProcessoOr( txtSearch );

		if ( listProcesso != null && listProcesso.size() > 0 ) {
			if ( listProcesso.size() == 1 ) {
				Processo processo = (Processo) listProcesso.get( 0 );
				select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo + "' value='"
						+ processo.getPkProcesso() + "'>" );
				select.append( "Nº " + processo.getNumero() + ", Situação:" + processo.getStatusProcesso()
						+ " - " + processo.getEmpreendimento().getNome() );
			} else {
				select.append( "<select name='" + idCampo + "' id='" + idCampo + "'>" );
				select.append( "<option value='' checked='checked'>" + textoSelect + "</option>" );
				for ( Processo processo : listProcesso ) {
					select.append( "<option value='" + processo.getPkProcesso() + "'>" + "Nº "
							+ processo.getNumero() + ", Situação:" + processo.getStatusProcesso() + " - "
							+ processo.getEmpreendimento().getNome() + "</option>" );
				}
				select.append( "</select>" );
			}
		} else {
			select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo + "' value=''>" );
			select.append( "Nenhum registro encontrado." );
		}
		return select.toString();
	}
}