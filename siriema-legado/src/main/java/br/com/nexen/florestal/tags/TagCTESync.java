package br.com.nexen.florestal.tags;

import javax.persistence.EntityManager;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.jsp.JspTagException;
import javax.servlet.jsp.tagext.TagSupport;

import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.jpa.JPAUtil;
import br.com.nexen.xfweb.servlet.XHttpRequest;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.ControllerUtil;

/**
 * Tag utilizada para conexão com o IBAMA e atualização dos dados do CTE.<br>
 * 
 * @author Isis do Val
 */

public class TagCTESync extends TagSupport {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4490455631336320503L;

	protected XRequest request = null;

	HttpServletRequest httpRequest = null;

	protected HttpServletResponse response = null;

	protected String numerocpfcnpj = "";

	EntityManager broker = null;

	public TagCTESync() {
		super();
	}

	public int doEndTag() throws JspTagException {

		/**
		 * Conecta ao IBAMA e atualiza os dados do CTE
		 */
		try {
			httpRequest = (HttpServletRequest) pageContext.getRequest();
			request = new XHttpRequest(httpRequest);

			response = (HttpServletResponse) pageContext.getResponse();

			broker = JPAUtil.createEntityManager();

//			XWebServiceIBAMAUtil.atualizaDados(this.numerocpfcnpj, broker);

			if (broker.getTransaction().isActive()) {
				broker.getTransaction().commit();
			}

		} catch (Exception ex) {
			XFacadeContext facadeContext = new XFacadeContext("TagCTESync",broker.getTransaction(),broker,response, request.getParameterMap(),request);
			ControllerUtil.treatException(facadeContext, ex);
		} finally {
			if (broker != null) {
				broker.close();
			}
		}

		return EVAL_PAGE;
	}

	public String getNumerocpfcnpj() {
		return numerocpfcnpj;
	}

	public void setNumerocpfcnpj(String numerocpfcnpj) {
		this.numerocpfcnpj = numerocpfcnpj;
	}

}
