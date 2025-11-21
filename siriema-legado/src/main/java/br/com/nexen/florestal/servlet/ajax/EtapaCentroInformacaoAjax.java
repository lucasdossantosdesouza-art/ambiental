package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;

import org.apache.commons.lang.StringUtils;

import br.com.nexen.florestal.model.EtapaCentroInformacao;

/**
 * Classe para pesquisar o centro de informação pela etapa
 * 
 * @author Daniel Pires Martins
 * @since 12/08/2011
 * 
 */
@SuppressWarnings( "serial" )
public class EtapaCentroInformacaoAjax extends BaseAjaxServlet {

	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {
		request.setCharacterEncoding("iso-8859-1");
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();
		StringBuffer select = new StringBuffer();
		String parametro = request.getParameter( "etapa" );
		String montarSelect =
				( request.getParameter( "montarSelect" ) != null ? request.getParameter( "montarSelect" ).toString() : "" );

		// Verificar se a rotina deve gerar um componente select
		if ( !montarSelect.equals( "" ) ) {
			String idCampo = request.getParameter( "idCampo" ).toString();
			String textoSelect = request.getParameter( "textoSelect" ).toString();
			List<EtapaCentroInformacao> lista =
					EtapaCentroInformacao.findEtapaCentroInformacaoByEtapa( Integer.valueOf( parametro ) );
			if ( lista != null && lista.size() > 0 ) {
				if ( lista.size() == 1 ) {
					EtapaCentroInformacao etapaCentroInformacao = (EtapaCentroInformacao) lista.get( 0 );
					select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo + "' value='"
							+ etapaCentroInformacao.getCentroInformacao().getPkCentroInformacao() + "'>" );
					select.append( etapaCentroInformacao.getCentroInformacao().getNome() );
				} else {
					select.append( "<select name='" + idCampo + "' id='" + idCampo + "'>" );
					select.append( "<option value='' checked='checked'>" + textoSelect + "</option>" );
					for ( EtapaCentroInformacao etapaCentroInformacao : lista ) {
						select.append( "<option value='"
								+ etapaCentroInformacao.getCentroInformacao().getPkCentroInformacao() + "'>"
								+ etapaCentroInformacao.getCentroInformacao().getNome() + "</option>" );
					}
					select.append( "</select>" );
				}
			} else {
				select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo + "' value=''>" );
				select.append( "Nenhum registro encontrado." );
			}

			return select.toString();
		} else {
			if ( parametro != null && StringUtils.isNotEmpty( (String) parametro ) ) {
				Integer etapa = Integer.valueOf( parametro );
				List<EtapaCentroInformacao> lista =
						EtapaCentroInformacao.findEtapaCentroInformacaoByEtapa( etapa );
				for ( EtapaCentroInformacao item : lista ) {
					xmlRes.addItem( item.getCentroInformacao().getNome(), item.getCentroInformacao().getPkCentroInformacao().toString() );
				}
			}
			return xmlRes.toString();
		}
	}
}
