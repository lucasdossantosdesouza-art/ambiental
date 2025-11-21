package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.axis.utils.StringUtils;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;

@SuppressWarnings("serial")
public class PessoaAjax extends BaseAjaxServlet {

	@Override
	public String getXmlContent(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();

		if (!StringUtils.isEmpty(request.getParameter("tipoIdentificacao"))) {

			Integer tipoIdentificacao = Integer.valueOf(request
					.getParameter("tipoIdentificacao"));

			if (!StringUtils.isEmpty(request
					.getParameter("numeroIdentificacao"))) {

				String numeroIdentificacao = request
						.getParameter("numeroIdentificacao");

				Pessoa pessoa = null;

				switch (tipoIdentificacao.intValue()) {
				case Pessoa.CPF:
					pessoa = PessoaFisica
							.findByIdentificacao(numeroIdentificacao);
					break;
				case Pessoa.PASSAPORTE:
					pessoa = PessoaFisica
							.findByIdentificacao(numeroIdentificacao);
					break;
				case Pessoa.CNPJ:
					pessoa = PessoaJuridica
							.findByIdentificacao(numeroIdentificacao);
					break;
				}

				if (pessoa == null) {
					xmlRes.addItem("Número de identificação não cadastrado", "");
				} else {
					xmlRes.addItem(numeroIdentificacao + " "
							+ pessoa.getNomePessoa(), numeroIdentificacao);
				}
			} else {
				xmlRes.addItem("Informe o número de identificação", "");
			}
		} else {
			xmlRes.addItem("Informe o tipo de identificação", "");
		}

		return xmlRes.toString();
	}
}
