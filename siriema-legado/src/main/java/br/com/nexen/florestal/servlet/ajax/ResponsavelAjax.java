package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;

@SuppressWarnings("serial")
public class ResponsavelAjax extends BaseAjaxServlet {

	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Pessoa pessoa = null;
		String identificacao = "";
		identificacao = request.getParameter("cpf").toString();
		pessoa = PessoaFisica.findByIdentificacao(identificacao);
		
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();
		String resposta = "";
		if(pessoa == null){
			resposta = "A pessoa de CPF " + identificacao +" não foi encontrada.\n Favor Realizar o Cadastro da Pessoa Fisica "+
			" no site: www.imasul.ms.gov.br";
		}else{
			resposta = identificacao +" - "+ pessoa.getNomePessoa();
		}
		xmlRes.addItem(resposta, (pessoa != null) ? pessoa.getPkPessoa().toString() : "");
		return xmlRes.toString();
	}

}
