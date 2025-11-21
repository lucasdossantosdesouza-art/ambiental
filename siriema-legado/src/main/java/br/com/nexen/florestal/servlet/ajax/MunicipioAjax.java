package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;
import br.com.nexen.florestal.model.Municipio;

@SuppressWarnings("serial")
public class MunicipioAjax extends BaseAjaxServlet {
	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String estado = request.getParameter("estado");
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();
		List<Municipio> municipios = Municipio.findByEstadoAjax(Integer.valueOf(estado));
		for (Municipio m : municipios) {
			xmlRes.addItem(m.getNome(), m.getPkMunicipio().toString()); 
		}
		return xmlRes.toString();
	}
}
