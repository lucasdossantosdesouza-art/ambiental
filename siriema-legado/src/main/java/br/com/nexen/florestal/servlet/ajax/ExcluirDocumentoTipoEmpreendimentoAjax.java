/**
 * 
 */
package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para excluir o documento associado ao tipo de empreendimento do banco
 * ou da sessão
 * 
 * @author Helton M. Leite
 * @since 26/04/2011
 * @version 1.0
 */
public class ExcluirDocumentoTipoEmpreendimentoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = -5042665481958072075L;

	/**
	 * Método para validar a pk do documento a ser excluido
	 * 
	 * @param request
	 */
	public void isValid(HttpServletRequest request) throws ServletException, Exception {
		Validator.assertRequired(request.getParameter("indiceDocumentoTipoEmpreendimento"),
				"Índice do documento obrigátorio!");
	}

	/**
	 * Método para remover do documento da lista de documentos que esta na
	 * sessao
	 */
	@SuppressWarnings("unchecked")
	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		SessionCollectionUtil session = new SessionCollectionUtil(request.getSession());

		try {
			// Validação para o documento
			isValid(request);
		} catch (Exception e) {
			return e.getMessage();
		}

		// Verifica se existe documento na sessão para remover
		if (request.getSession().getAttribute("listDocumentoTipoEmpreendimento") != null) {
			Integer indiceDocumentoTipoEmpreendimento = Integer.valueOf(request.getParameter(
					"indiceDocumentoTipoEmpreendimento").toString());
			List<Documento> listDocumentoTipoEmpreendimento = (List<Documento>) request
					.getSession().getAttribute("listDocumentoTipoEmpreendimento");
			listDocumentoTipoEmpreendimento.remove(indiceDocumentoTipoEmpreendimento.intValue());
			session.put("listDocumentoTipoEmpreendimento",listDocumentoTipoEmpreendimento);
		}

		// Converte em string o XML para retornar a página, onde será recuperado
		// cada atributo usando jQuery
		return "";
	}

}
