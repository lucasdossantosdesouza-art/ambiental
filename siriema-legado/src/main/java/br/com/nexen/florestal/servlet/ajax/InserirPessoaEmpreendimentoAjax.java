/**
 * 
 */
package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import br.com.nexen.florestal.model.Papel;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaEmpreendimento;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe de manipulação da inclusão de pessoa/empreendimento
 * 
 * @author Daniel Pires Martins
 * @since 29/04/2011
 */
public class InserirPessoaEmpreendimentoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = 2150027606468552889L;

	/**
	 * Método para validar as informações
	 * 
	 * @param request
	 * @param response
	 * @throws FacadeInfoException
	 */
	@SuppressWarnings("unchecked")
	private void isValid(HttpServletRequest request, HttpServletResponse response)
			throws FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(request.getSession());
		List<PessoaEmpreendimento> listPessoaEmpreendimento = new ArrayList<PessoaEmpreendimento>();
		
		Validator.assertRequired(request.getParameter("tipo"), "Tipo de pessoa obrigatório!");
		Validator.assertRequired(request.getParameter("pessoa.pkPessoaResponsavel"),"Pessoa obrigatória!");
		Validator.assertRequired(request.getParameter("pkPapel"), "Papel obrigatório!");
		
		if (session.get("listPessoaEmpreendimento") != null) {
			Integer pkPessoa = Integer.valueOf(request.getParameter("pessoa.pkPessoaResponsavel").toString());
			listPessoaEmpreendimento = (List<PessoaEmpreendimento>) session.get("listPessoaEmpreendimento");
			for (PessoaEmpreendimento pessoaEmpreendimento : listPessoaEmpreendimento) {
				if (pessoaEmpreendimento.getPessoa().getPkPessoa().equals(pkPessoa)) {
					throw new FacadeInfoException("Resposavel já associado!");
				}
			}
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * net.sourceforge.ajaxtags.servlets.BaseAjaxXmlAction#getXmlContent(javax
	 * .servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		SessionCollectionUtil session = new SessionCollectionUtil(request.getSession());
		List<PessoaEmpreendimento> listPessoaEmpreendimento = new ArrayList<PessoaEmpreendimento>();
		PessoaEmpreendimento pessoaEmpreendimento = new PessoaEmpreendimento();
		Papel papel = new Papel();

		// Validação dos campos vindos do formulário
		try {
			this.isValid(request, response);
		} catch (FacadeInfoException e) {
			return e.getMessage();
		}

		Integer tipo = Integer.valueOf(request.getParameter("tipo").toString());
		Integer pkPessoa = Integer.valueOf(request.getParameter("pessoa.pkPessoaResponsavel")
				.toString());
		Integer pkPapel = Integer.valueOf(request.getParameter("pkPapel").toString());

		Pessoa pessoa = null;
		
		if (tipo == Pessoa.CPF) { // Física
			pessoa = PessoaFisica.findByPrimaryKey(pkPessoa);
		} else if (tipo == Pessoa.CNPJ) { // Jurídica
			pessoa = PessoaJuridica.findByPrimaryKey(pkPessoa);
		} else {
			return "Tipo de pessoa não identificado!";
		}		
		
		papel = Papel.findByPrimaryKey(pkPapel);
		pessoaEmpreendimento.setEmpreendimento(null);
		pessoaEmpreendimento.setPessoa(pessoa);
		pessoaEmpreendimento.setPapel(papel);

		if (session.get("listPessoaEmpreendimento") != null) {
			listPessoaEmpreendimento = (List<PessoaEmpreendimento>) session
					.get("listPessoaEmpreendimento");
			listPessoaEmpreendimento.add(pessoaEmpreendimento);
		} else {
			listPessoaEmpreendimento.add(pessoaEmpreendimento);
		}
		session.put("listPessoaEmpreendimento", listPessoaEmpreendimento);

		return "";
	}
}
