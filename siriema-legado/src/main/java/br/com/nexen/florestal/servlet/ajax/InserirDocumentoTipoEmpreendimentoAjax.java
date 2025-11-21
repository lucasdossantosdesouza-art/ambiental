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

import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.util.Validator;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;

/**
 * Classe para incluir o documento associado ao tipo de empreendimento do banco ou da sessão
 * 
 * @author Helton M. Leite
 * @since 26/04/2011
 * @version 1.0
 */
public class InserirDocumentoTipoEmpreendimentoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = 1L;
	
	/***
	 * Método para validar as informações dos documento de tipo de empreendimento
	 * @param request
	 */
	@SuppressWarnings("unchecked")
	public void isValid(HttpServletRequest request) throws ServletException, Exception {
		try {
			Validator.assertRequired(request.getParameter("pkDocumento"), "Documento obrigátorio!");

			Integer pkDocumento;
			pkDocumento = Integer.valueOf(request.getParameter("pkDocumento"));
			if (request.getSession().getAttribute("listDocumentoTipoEmpreendimento") != null) {
				List<Documento> listDocumentoTipoEmpreendimento = (List<Documento>) request.getSession().getAttribute("listDocumentoTipoEmpreendimento");
				for (Documento documento : listDocumentoTipoEmpreendimento) {
					if (documento.getPkDocumento().equals(pkDocumento)) {
						throw new FacadeInfoException("Documento já relacionado!");
					}
				}
			}
			
			
		} catch (FacadeInfoException e) {
			throw new ServletException(e.getMessage());
		} catch (Exception exception) {
			throw new FacadeInfoException(exception.getMessage());
		}
	}

	/**
	 * Método para incluir uma lista de inteiro de pk de documento na sessao
	 */
	@SuppressWarnings("unchecked")
	@Override
	public String getXmlContent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Documento> listDocumentoTipoEmpreendimento;
		SessionCollectionUtil session = new SessionCollectionUtil(request.getSession());
		
		try {
			// validar a pk do documento
			isValid(request);
		} catch (ServletException e) {
			return e.getMessage();
		} catch (Exception e) {
			return e.getMessage();
		}
		
		// verifica se já existe documento na sessao para incluir mais um
		if (request.getSession().getAttribute("listDocumentoTipoEmpreendimento") != null) {
			listDocumentoTipoEmpreendimento = (List<Documento>) request.getSession().getAttribute("listDocumentoTipoEmpreendimento");
		} else {
			listDocumentoTipoEmpreendimento = new ArrayList<Documento>();
		}
		
		Integer pkDocumento = Integer.valueOf(request.getParameter("pkDocumento").toString());
		Documento documento = Documento.findByPrimaryKey(pkDocumento);
		
		// verifica se a pk do documento é maior que zero 
		if (documento != null) {
			// Adiciona novo documento na lista de inteiro
			listDocumentoTipoEmpreendimento.add(documento);
		}
		
		// Inclui a lista de documento na sessão para mostrar na página
		session.put("listDocumentoTipoEmpreendimento", listDocumentoTipoEmpreendimento);

		// Converte em string o XML para retornar a página, onde será recuperado
		// cada atributo usando jQuery
		return "";
	}
}
