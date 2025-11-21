package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;
import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.util.Validator;

@SuppressWarnings( "serial" )
public class EtapaAjax extends BaseAjaxServlet {

	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {

		try {
			Validator.assertRequired( request.getParameter( "tipoProcesso" ), "Favor selecionar o tipo de processo" );
			Validator.assertRequired( request.getParameter( "tipoEmpreendimento" ), "Favor selecionar o tipo de empreendimento" );
		} catch ( FacadeInfoException e ) {
			throw new ServletException( e );
		}

		Integer pkTipoProcesso = Integer.valueOf( request.getParameter( "tipoProcesso" ) );
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();
		TipoProcesso tipoProcesso = TipoProcesso.findByPrimaryKey( pkTipoProcesso );

		List<Etapa> lista = Etapa.findByFluxoAndAtivo( tipoProcesso.getFluxo().getPkFluxo(), Etapa.SIM );
		for ( Etapa item : lista ) {
			xmlRes.addItem( item.getNome(), item.getPkEtapa().toString() );
		}
		return xmlRes.toString();
	}

}
