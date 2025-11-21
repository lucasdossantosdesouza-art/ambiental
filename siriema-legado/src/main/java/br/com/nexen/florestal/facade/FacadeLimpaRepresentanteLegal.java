package br.com.nexen.florestal.facade;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeLimpaRepresentanteLegal extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		String url;
		
		if (facadeContext.getRequest().getXOrigin().contains("/main")){
			url = "main/pessoajuridica/";
		}else{
			url = "externo/PessoaJuridica/";
		}
		if (facadeContext.getFields().containsKey("hidden_cpfRepresentante")){	
			facadeContext.getRequest().getSession().removeAttribute("cpfRepresentante");
			facadeContext.getRequest().setXDestiny(url+"combo-representante.jsp?frame=iframeRepresentante&name=cpfRepresentante&limpar=1");
		} else if (facadeContext.getFields().containsKey("hidden_cpfRepresentante2")){			
			facadeContext.getRequest().getSession().removeAttribute("cpfRepresentante2");
			facadeContext.getRequest().setXDestiny(url+"combo-representante.jsp?frame=iframeRepresentante2&name=cpfRepresentante2&limpar=1");
		}
		
	}
}
