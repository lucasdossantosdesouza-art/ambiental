package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Etapa;

@SuppressWarnings( "serial" )
public class EtapaValidarEncaminhamentoAjax extends BaseAjaxServlet {

	private static final Logger logger = Logger.getLogger( EtapaValidarEncaminhamentoAjax.class );

	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {

		String parametro = request.getParameter( "etapa" );
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();

		if ( parametro != null && StringUtils.isNotEmpty( (String) parametro ) ) {
			Etapa etapa = Etapa.findByPrimaryKey( Integer.valueOf( parametro ) );
			xmlRes.addItem( "pessoal", etapa.getPessoal().toString() );
		}
		logger.debug( xmlRes.toString() );
		return xmlRes.toString();
	}
}
