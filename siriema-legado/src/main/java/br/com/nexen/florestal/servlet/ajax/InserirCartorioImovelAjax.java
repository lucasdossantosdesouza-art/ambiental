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
import br.com.nexen.florestal.model.CartorioImovel;
import br.com.nexen.florestal.model.Municipio;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para inclusão do dado cartorário
 * 
 * @author Daniel Pires Martins
 * @since 23/03/2011
 */
public class InserirCartorioImovelAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = -6909149805655608687L;

	/**
	 * Método para validar as informações dos dados cartorários
	 * 
	 * @param request
	 * @throws ServletException
	 */
	@SuppressWarnings("unused")
	private void isValid(HttpServletRequest request) throws ServletException {
		try {
			Validator.assertRequired(request.getParameter("tipoCartorio"),
					"Tipo do cartório obrigatório!");
			Validator.assertRequired(request.getParameter("cartorio"), "Cartório obrigatório!");
			Validator.assertRequired(request.getParameter("fkEstado"),
					"Estado da comarca obrigatório!");
			Validator.assertRequired(request.getParameter("fkComarca"), "Município obrigatório!");
			Validator.assertRequired(request.getParameter("numero"), "Número obrigatório!");
			Validator.assertRequired(request.getParameter("livro"), "Livro obrigatório!");
			Validator.assertRequired(request.getParameter("folha"), "Folha obrigatória!");
			Validator.assertRequired(request.getParameter("areaTotalDocumentada"),
					"Área total documentada obrigatória!");
			
			Double areaTotalDocumentada = new Double(NumberUtil.convertToDouble(request.getParameter("areaTotalDocumentada").toString()));

		} catch (FacadeInfoException e) {
			throw new ServletException(e.getMessage());
		} catch (NumberFormatException e) {
			throw new NumberFormatException(e.getMessage());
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
		List<CartorioImovel> listCartorioImovel;

		try {
			// Valida as informações do cartório
			this.isValid(request);
		} catch (ServletException e) {
			return e.getMessage();
		}

		// Teste se já existe um cartório na sessão para apenas incluir mais 1
		if (request.getSession().getAttribute("listCartorioImovel") != null) {
			listCartorioImovel = (List<CartorioImovel>) request.getSession().getAttribute(
					"listCartorioImovel");
		} else {
			listCartorioImovel = new ArrayList<CartorioImovel>();
		}

		Integer pkMunicipio = Integer.valueOf(request.getParameter("fkComarca").toString());
		Municipio municipio = Municipio.findByPrimaryKey(pkMunicipio);

		if (municipio == null) {
			return "Município não encontrado.";
		}

		CartorioImovel cartorioImovel = new CartorioImovel();
		Integer tipoCartorio = Integer.valueOf(request.getParameter("tipoCartorio").toString());
		cartorioImovel.setTipoCartorio(tipoCartorio);
		cartorioImovel.setMunicipio(municipio);
		cartorioImovel.setLivro(request.getParameter("livro"));
		cartorioImovel.setFolha(request.getParameter("folha"));
		cartorioImovel.setCartorio(request.getParameter("cartorio"));
		cartorioImovel.setNumero(request.getParameter("numero"));
		cartorioImovel.setAreaTotalDocumentada(new Double (NumberUtil.convertToDouble(request
				.getParameter("areaTotalDocumentada").toString())));

		// Adiciona um novo cartório na sessão
		listCartorioImovel.add(cartorioImovel);

		// Inclui a lista de cartórios na sessão para mostrar na página
		request.getSession().setAttribute("listCartorioImovel", listCartorioImovel);

		// Converte em string o XML para retornar a página, onde será recuperado
		// cada atributo usando jQuery
		return "";
	}
}