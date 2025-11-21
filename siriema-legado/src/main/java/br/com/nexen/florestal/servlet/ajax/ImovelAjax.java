package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;

import org.apache.axis.utils.StringUtils;

import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;

public class ImovelAjax extends BaseAjaxServlet {

	/**
	 * SERIAL VERSION
	 */
	private static final long serialVersionUID = 4148942708685080028L;

	@Override
	public String getXmlContent(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();

		/*
		 * Para suporte a requisições do tipo
		 * tipoIdentificacao={tipoIdentificacao}&numeroIdentificacao={numeroIdentificacao}
		 */
		if (!StringUtils.isEmpty(request.getParameter("tipoIdentificacao"))) {
			Integer tipoIdentificacao = Integer.valueOf(request.getParameter("tipoIdentificacao"));

			if (!StringUtils.isEmpty(request.getParameter("numeroIdentificacao"))) {
				String numeroIdentificacao = request.getParameter("numeroIdentificacao");
				Pessoa pessoa = null;

				switch (tipoIdentificacao.intValue()) {
				case Pessoa.CPF:
					pessoa = PessoaFisica.findByIdentificacao(numeroIdentificacao);
					break;
				case Pessoa.PASSAPORTE:
					pessoa = PessoaFisica.findByIdentificacao(numeroIdentificacao);
					break;
				case Pessoa.CNPJ:
					pessoa = PessoaJuridica.findByIdentificacao(numeroIdentificacao);
					break;
				}

				if (pessoa == null) {
					xmlRes.addItem("Número de identificação não cadastrado", "");
				} else {
					List<Imovel> imoveis = Imovel.findByProprietario(pessoa);

					for (Iterator<Imovel> iterator = imoveis.iterator(); iterator.hasNext();) {
						Imovel imovel = iterator.next();
						xmlRes.addItem(imovel.getNome(), imovel.getPkImovel().toString());
					}
				}
			} else {
				xmlRes.addItem("Informe o número de identificação", "");
			}
			/*
		 * Para suporte a requisições do tipo cpf={cpf} ou cnpj={cnpj}
		 */
		} else if ((StringUtils.isEmpty(request.getParameter("cpf")))
				&& (StringUtils.isEmpty(request.getParameter("cnpj")))) {
			xmlRes.addItem("Favor preencher o campo de identificação do proprietário do imóvel.","0");

		} else {
			String identificacao = "";
			Pessoa proprietario = null;

			if (StringUtils.isEmpty(request.getParameter("cnpj"))) {
				identificacao = request.getParameter("cpf");
				proprietario = PessoaFisica.findByCpf(identificacao);
			} else {
				identificacao = request.getParameter("cnpj");
				proprietario = PessoaJuridica.findByIdentificacao(identificacao);
			}

			List<Imovel> imoveis = Imovel.findByProprietario(proprietario);
			for (Iterator<Imovel> iterator = imoveis.iterator(); iterator.hasNext();) {
				Imovel imovel = iterator.next();
				xmlRes.addItem(imovel.getNome(), imovel.getPkImovel().toString());
			}
		}

		return xmlRes.toString();
	}

}
