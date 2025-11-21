package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimento;

public class TipoProcessoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = 7246291534113292002L;

	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {
		String parametro = request.getParameter( "tipoEmpreendimento" );
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();
		if ( parametro != null && !parametro.equals( "" ) ) {
			Integer tipoEmpreendimento = Integer.valueOf( parametro );
			List<TipoProcessoTipoEmpreendimento> lista =
					TipoProcessoTipoEmpreendimento.findTipoProcessoTipoEmpreendimentoPorTipoEmpreendimento( tipoEmpreendimento );
			if ( lista.size() > 0 ) {
				xmlRes.addItem( "", "" );
				for ( TipoProcessoTipoEmpreendimento item : lista ) {
					xmlRes.addItem( item.getTipoProcesso().getNome(), item.getTipoProcesso().getPkTipoProcesso().toString() );
				}
			}
		}
		return xmlRes.toString();
	}
}
