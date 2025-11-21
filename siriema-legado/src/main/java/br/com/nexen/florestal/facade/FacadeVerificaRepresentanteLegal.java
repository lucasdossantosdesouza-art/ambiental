package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeVerificaRepresentanteLegal extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		String cpf = "";
		String url;
		
		if (facadeContext.getRequest().getXOrigin().contains("/main")){
			url = "main/pessoajuridica/";
		}else{
			url = "externo/PessoaJuridica/";
		}
		if (facadeContext.getFields().containsKey("cpfRepresentante")){
			cpf = facadeContext.getFields().get("cpfRepresentante").toString();	
			PessoaFisica pessoaFisica = PessoaFisica.findByIdentificacao(cpf);
			if (pessoaFisica != null){
				facadeContext.getRequest().getSession().setAttribute("cpfRepresentante", pessoaFisica);
				facadeContext.getRequest().setXDestiny(url+"combo-representante.jsp?frame=iframeRepresentante&name=cpfRepresentante");
			}else{
				facadeContext.getRequest().setXDestiny(url+"combo-representante.jsp?frame=iframeRepresentante&name=cpfRepresentante&cadastrar=true");
			}
		} else if (facadeContext.getFields().containsKey("cpfRepresentante2")){
			cpf = facadeContext.getFields().get("cpfRepresentante2").toString();
			PessoaFisica pessoaFisica = PessoaFisica.findByIdentificacao(cpf);
			if (pessoaFisica != null){
				facadeContext.getRequest().getSession().setAttribute("cpfRepresentante2", pessoaFisica);
				facadeContext.getRequest().setXDestiny(url+"combo-representante.jsp?frame=iframeRepresentante2&name=cpfRepresentante2");
			}else{
				facadeContext.getRequest().setXDestiny(url+"combo-representante.jsp?frame=iframeRepresentante2&name=cpfRepresentante2&cadastrar=true");
			}
		}

		
	}
}
