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
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.CartorioImovel;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.jpa.JPAUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para excluir o dado cartorário do banco ou da sessão
 * 
 * @author Daniel Pires Martins
 * @since 24/03/2011
 */
public class ExcluirCartorioImovelAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = 7829603874579432248L;
	private static final Logger logger = Logger.getLogger(ExcluirCartorioImovelAjax.class);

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
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();

		try {
			Validator.assertRequiredAtLeast("Código do cartório obrigatório!",
					request.getParameter("pkCartorioImovel"),
					request.getParameter("indiceCartorioImovel"));
		} catch (FacadeInfoException e) {
			throw new ServletException(e);
		}

		// Verifica se o parâmetro passado eh o código do cartório para remover
		// do banco
		if (request.getParameter("pkCartorioImovel") != null
				&& !request.getParameter("pkCartorioImovel").equals("")) {

			Integer pkCartorioImovel = Integer.valueOf(request.getParameter("pkCartorioImovel"));
			CartorioImovel cartorioImovel = CartorioImovel.findByPrimaryKey(pkCartorioImovel);

			EntityManager entityManager = JPAUtil.createEntityManager();
			entityManager.getTransaction().begin();
			try {
				entityManager.remove(cartorioImovel);
				entityManager.getTransaction().commit();
				logger.info("REMOÇÃO POR OBJETO - pkCartorioImovel: " + pkCartorioImovel);
			} catch (Exception e) {
				entityManager.getTransaction().rollback();
				throw new ServletException(e);
			}
			// Verifica se o parâmetro passado eh o índice do cartório para
			// remover apenas da sessão
		} else {
			if (request.getSession().getAttribute("listCartorioImovel") != null) {
				Integer indiceCartorioImovel = Integer.valueOf(request
						.getParameter("indiceCartorioImovel"));
				@SuppressWarnings("unchecked")
				List<CartorioImovel> listCartorioImovel = (List<CartorioImovel>) request
						.getSession().getAttribute("listCartorioImovel");
				listCartorioImovel.remove(indiceCartorioImovel.intValue());
				request.getSession().setAttribute("listCartorioImovel", listCartorioImovel);
				logger.info("REMOÇÃO POR ÍNDICE - indice: " + indiceCartorioImovel);
			}
		}

		return xmlRes.toString();
	}
}
