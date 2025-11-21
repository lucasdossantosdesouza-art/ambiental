package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;
import br.com.nexen.florestal.model.Processo;

public class ProcessoAjax extends BaseAjaxServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String numeroProcesso = request.getParameter("numeroProcesso");
		Processo processo = Processo.findByNumero(numeroProcesso);
		
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();
		String resposta = "";
		if(processo == null){
			resposta = "O processo " + numeroProcesso + " não foi encontrado.";
		}else{
			resposta = numeroProcesso +" - "+  processo.getTipoProcesso().getNome();
		}
		xmlRes.addItemAsCData(resposta, (processo != null) ? processo.getPkProcesso().toString() : "");
		return xmlRes.toString();
	}

}
