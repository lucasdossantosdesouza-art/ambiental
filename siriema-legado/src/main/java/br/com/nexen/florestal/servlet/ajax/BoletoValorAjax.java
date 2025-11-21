/**
 * 
 */
package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;
import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 15/12/2010
 */
public class BoletoValorAjax extends BaseAjaxServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2896866601334669791L;

	/*
	 * (non-Javadoc)
	 * @see
	 * net.sourceforge.ajaxtags.servlets.BaseAjaxXmlAction#getXmlContent(javax.servlet
	 * .http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();


		try {
			Validator.assertRequiredAtLeast("O valor em Uferms deve ser preenchido para o Cálculo!",
					request.getParameter("valorReal"),
					request.getParameter("valorUferms"));
		} catch (FacadeInfoException e) {
			return "O valor em Uferms deve ser preenchido para o Cálculo!";
		}


		Double valorUferms = NumberUtil.convertToDouble(request.getParameter(
				"valorUferms").toString());
		Boleto boleto = new Boleto();
		xmlRes.addItem(NumberUtil.convertToString(boleto.getValorUfermsAtual()
				* valorUferms));

		return xmlRes.toString();
	}
}