/**
 * 
 */
package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.PessoaEmpreendimento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.jpa.JPAUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires
 * 
 */
public class ExcluirPessoaEmpreendimentoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = 97768975288708166L;
	private static final Logger logger = Logger.getLogger(ExcluirCartorioImovelAjax.class);

	/**
	 * Método para validar as informações
	 * 
	 * @param request
	 * @param response
	 * @throws FacadeInfoException
	 */
	private void isValid(HttpServletRequest request, HttpServletResponse response)
			throws FacadeInfoException {
		Validator.assertRequiredAtLeast("Código identificador obrigatório!",
				request.getParameter("indicePessoaEmpreendimento"),
				request.getParameter("pkPessoaEmpreendimento"));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * net.sourceforge.ajaxtags.servlets.BaseAjaxXmlAction#getXmlContent(javax
	 * .servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		SessionCollectionUtil session = new SessionCollectionUtil(request.getSession());

		// Validação dos campos vindos do formulário
		try {
			this.isValid(request, response);
		} catch (FacadeInfoException e) {
			return e.getMessage();
		}

		if (request.getParameter("indicePessoaEmpreendimento") != null) {
			if (session.get("listPessoaEmpreendimento") != null) {
				@SuppressWarnings("unchecked")
				List<PessoaEmpreendimento> listPessoaEmpreendimento = (List<PessoaEmpreendimento>) session.get("listPessoaEmpreendimento");
				Integer indicePessoaEmpreendimento = Integer.valueOf(request.getParameter("indicePessoaEmpreendimento").toString());
				listPessoaEmpreendimento.remove(indicePessoaEmpreendimento.intValue());
				session.put("listPessoaEmpreendimento", listPessoaEmpreendimento);
			}
		} else if (request.getParameter("pkPessoaEmpreendimento") != null) {
			Integer pkPessoaEmpreendimento = Integer.valueOf(request.getParameter(
					"pkPessoaEmpreendimento").toString());
			EntityManager entityManager = JPAUtil.createEntityManager();
			entityManager.getTransaction().begin();
			try {
				entityManager.remove(PessoaEmpreendimento.findByPrimaryKey(pkPessoaEmpreendimento));
				entityManager.getTransaction().commit();
				logger.info("REMOÇÃO POR OBJETO - pkPessoaEmpreendimento: "
						+ pkPessoaEmpreendimento);
			} catch (Exception e) {
				entityManager.getTransaction().rollback();
				return "Erro ao excluir registro.<br>" + e.getMessage();
			}
		}
		return "";
	}
}