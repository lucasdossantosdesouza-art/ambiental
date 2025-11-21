package br.com.nexen.florestal.tags;

import javax.persistence.EntityManager;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.JspTagException;
import javax.servlet.jsp.tagext.BodyTagSupport;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.xfweb.jpa.JPAUtil;
import br.com.nexen.xfweb.servlet.XHttpRequest;
import br.com.nexen.xfweb.servlet.XRequest;

public class TagCTESecurity extends BodyTagSupport {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3121871837319959857L;

	private static final Logger logger = Logger.getLogger(TagCTESecurity.class);

	protected XRequest request = null;

	HttpServletRequest httpRequest = null;

	private String numerocpfcnpj;

	EntityManager broker = null;

	public TagCTESecurity() {
		super();
	}

	public int doStartTag() throws JspTagException {

		try {

			httpRequest = (HttpServletRequest) pageContext.getRequest();
			request = new XHttpRequest(httpRequest);

			broker = JPAUtil.createEntityManager();

//			RegularidadeUtil.atualizaStatusCte(this.getNumerocpfcnpj(), broker,
//					request);

			Cte cte = (Cte) request.getSession().getAttribute("cte");
			if (!cte.getStatus().equals(Cte.ATIVO)) {
				return SKIP_BODY;
			}
			
			if (broker.getTransaction().isActive()) {
				broker.getTransaction().commit();
			}

		} catch (Exception ex) {
			logger.error(ex.getMessage(), ex);
			return SKIP_BODY;
		} finally {
			if (broker != null) {
				broker.close();
			}
		}
		return EVAL_BODY_INCLUDE;

	}

	public String getNumerocpfcnpj() {
		return numerocpfcnpj;
	}

	public void setNumerocpfcnpj(String numerocpfcnpj) {
		this.numerocpfcnpj = numerocpfcnpj;
	}
}
