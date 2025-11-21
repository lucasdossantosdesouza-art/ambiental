package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.XContext;

public class FacadeRecuperaDestinatario extends EmptyFacade{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		
		String destinatario = "";
	//	String validacaoEstadoPag;
		
		if (facadeContext.getFields().containsKey("cpf") && !facadeContext.getFields().get("cpf").equals("")){
			
			destinatario = facadeContext.getFields().get("cpf").toString();
			
			Pessoa pessoaFisica = PessoaFisica.findByIdentificacao(destinatario);
			
			if (pessoaFisica != null && !pessoaFisica.getTipo().equals(2)){
				facadeContext.getRequest().getSession().setAttribute("destinatario", pessoaFisica);
				facadeContext.getRequest().getSession().setAttribute("identificacao", destinatario);
				facadeContext.getRequest().getSession().setAttribute("tipo", "0");
				facadeContext.getRequest().getHttpRequest().setAttribute("validacaoPaginaDestinatario", false);
			}else{
				//validacaoEstadoPag = facadeContext.getFields().get("validacao").toString();
//				facadeContext.getRequest().getSession().setAttribute("validacaoPagina", true);
				XContext.logger.debug(" ATENÇÃO - CPF: " + destinatario + " NÃO LOCALIZADO OU É UM TÉCNICO!");
				facadeContext.getRequest().getHttpRequest().setAttribute("validacaoPaginaDestinatario", true);
				facadeContext.getFields().put("cpf", "");
//				facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
				facadeContext.getRequest().setRedirectType(XRequest.DISPATCH);
//				throw new FacadeInfoException(
//				"Não foi encontrada nenhuma Pessoa Física em nossa base de dados para o CPF/Passaporte informado!");			}
			}
		} else if (facadeContext.getFields().containsKey("cnpj") && !facadeContext.getFields().get("cnpj").equals("")){
			
			destinatario = facadeContext.getFields().get("cnpj").toString();
			
			Pessoa pessoaJuridica = PessoaJuridica.findByIdentificacao(destinatario);
			
			if (pessoaJuridica != null){
				facadeContext.getRequest().getSession().setAttribute("destinatario", pessoaJuridica);
				facadeContext.getRequest().getSession().setAttribute("identificacao", destinatario);
				facadeContext.getRequest().getSession().setAttribute("tipo", "1");
				facadeContext.getRequest().getHttpRequest().setAttribute("validacaoPaginaDestinatario", false);
			} else {
				XContext.logger.debug(" ATENÇÃO! CNPJ: " + destinatario + " NÃO LOCALIZADO!!!");
				facadeContext.getRequest().getHttpRequest().setAttribute("validacaoPaginaDestinatario", true);
				facadeContext.getFields().put("cnpj", "");
				facadeContext.getRequest().setRedirectType(XRequest.DISPATCH);
			}
				
		}
		//facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
	}

}
