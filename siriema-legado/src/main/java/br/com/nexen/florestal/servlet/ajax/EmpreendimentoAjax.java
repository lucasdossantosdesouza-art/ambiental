package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.model.Pessoa;

@SuppressWarnings("serial")
public class EmpreendimentoAjax extends BaseAjaxServlet {

	private static final Logger logger = Logger.getLogger(EmpreendimentoAjax.class);
	
	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String tipoEmpreendimento = request.getParameter("tipoEmpreendimento");
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();
		if (tipoEmpreendimento != null && StringUtils.isNotEmpty(tipoEmpreendimento)) {
			// Pessoa pessoa = (Pessoa)
			// request.getSession().getAttribute("FLORESTAL.PESSOA");
			String pkPessoa = request.getParameter("pessoa.pkPessoa");
			logger.debug("pkPessoa = "+pkPessoa);
			if (!"".equals(pkPessoa)) {
				Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(Integer.valueOf(pkPessoa));

				List<Empreendimento> lista = Empreendimento.findByPessoaTipoEmpreendimento(pessoa.getPkPessoa(), Integer.valueOf(tipoEmpreendimento));
				logger.debug("Lista Vazia "+lista.isEmpty());
				// while (lista.hasNext()) {
				// Empreendimento empreendimento = (Empreendimento)
				// lista.next();
				// xmlRes.addItem(empreendimento.getNome(),
				// empreendimento.getPkEmpreendimento().toString());
				// }
				for (Empreendimento item : lista) {
					logger.debug("Empreendimento: "+item.getNome()+" "+ item.getPkEmpreendimento().toString()); 
					if(item.getActive().equals(Empreendimento.ATIVO)){
						xmlRes.addItemAsCData(item.getNome(), item.getPkEmpreendimento().toString());
					}
				}
			}
		}
		logger.debug("XML FINAL: "+xmlRes.toString());
		return xmlRes.toString();
	}

}
