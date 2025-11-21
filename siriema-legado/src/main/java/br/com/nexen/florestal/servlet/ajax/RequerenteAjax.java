package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;

@SuppressWarnings("serial")
public class RequerenteAjax extends BaseAjaxServlet {

	private static final Logger logger = Logger.getLogger(RequerenteAjax.class);
	
	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Integer tipoIdentificacao = Integer.valueOf(request.getParameter("tipo"));
		Pessoa pessoa = null;
		String identificacao = "";
		String tipoIdentif = "";
		switch (tipoIdentificacao.intValue()) {
		case Pessoa.CPF:
			identificacao = request.getParameter("cpf").toString();
			pessoa = PessoaFisica.findByIdentificacao(identificacao);
			tipoIdentif = "CPF";
			break;
		case Pessoa.PASSAPORTE:
			identificacao = request.getParameter("passaporte").toString();
			pessoa = PessoaFisica.findByIdentificacao(identificacao);
			tipoIdentif = "PASSAPORTE";
			break;
		case Pessoa.CNPJ:
			logger.debug("EH CNPJ!!");
			identificacao = request.getParameter("cnpj").toString(); 
			pessoa = PessoaJuridica.findByIdentificacao(identificacao);
			tipoIdentif = "CNPJ";
			break;
		case Pessoa.ID_ESTRANGEIRA:
			String tipoIdentificacaoEstrangeira = request.getParameter("tipoIdentificacaoEstrangeira").toString();
			identificacao = request.getParameter("tipoIdentificacaoEstrangeira").toString() + " " + request.getParameter("identificacaoEstrangeira").toString(); 
			pessoa = PessoaJuridica.findByIdentificacao(request.getParameter("identificacaoEstrangeira").toString(), "%"+tipoIdentificacaoEstrangeira+"%");
			tipoIdentif = "";
			break;

		}
		
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();
		String resposta = "";
		if(pessoa == null){
			resposta = "A pessoa de " + tipoIdentif + " " + identificacao +" não foi encontrada.\n Favor solicitar seu cadastro "+
			" no site: www.imasul.ms.gov.br";
		}else{
			resposta = identificacao +" - "+  pessoa.getNomePessoa();
		}
		xmlRes.addItemAsCData(resposta, (pessoa != null) ? pessoa.getPkPessoa().toString() : "");
		return xmlRes.toString();
	}

}
