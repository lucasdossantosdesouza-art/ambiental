package br.com.nexen.florestal.tags;

import javax.persistence.EntityManager;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.jsp.JspTagException;
import javax.servlet.jsp.tagext.TagSupport;

import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.ControllerUtil;

public class TagCTEPendencias extends TagSupport {

	/**
	 * 
	 */
	private static final long serialVersionUID = 963911712617003065L;

	protected XRequest request = null;

	HttpServletRequest httpRequest = null;

	protected HttpServletResponse response = null;

	protected String numerocpfcnpj = "";

	EntityManager broker = null;

	public TagCTEPendencias() {
		super();
	}

	public String getNumerocpfcnpj() {
		return numerocpfcnpj;
	}

	public void setNumerocpfcnpj(String numerocpfcnpj) {
		this.numerocpfcnpj = numerocpfcnpj;
	}

	public int doEndTag() throws JspTagException {

		/**
		 * Conecta ao IBAMA e atualiza os dados do CTE
		 */
		try {
//			httpRequest = (HttpServletRequest) pageContext.getRequest();
//			request = new XHttpRequest(httpRequest);
//
//			response = (HttpServletResponse) pageContext.getResponse();

//			broker = JPAUtil.createEntityManager();

//			RegularidadeUtil.atualizaRegularidadeCTE(numerocpfcnpj, broker,
//					request);
//
//			XWebServiceIBAMAUtil.atualizaDados(this.numerocpfcnpj, broker);
//
//			if (broker.getTransaction().isActive()) {
//				broker.getTransaction().commit();
//			}

		} catch (Exception ex) {
			XFacadeContext facadeContext = new XFacadeContext("TagCTEPendencias",broker.getTransaction(),broker,response, request.getParameterMap(),request);
			ControllerUtil.treatException(facadeContext, ex);
		} finally {
//			if (broker != null) {
//				broker.close();
//			}
		}

		return EVAL_PAGE;
	}


}
