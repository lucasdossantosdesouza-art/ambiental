package br.com.nexen.florestal.facade;

import javax.inject.Inject;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.SystemLogin;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.security.Login;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.xfweb.controller.UserController;

public class UserLogin extends SystemLogin {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private UserController userController;

	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeInfoException, FacadeException, FacadeWarnException {

		Integer tipoIdentificacao = Integer.valueOf(facadeContext.getFields().get("tipoIdentificacao").toString());
		Pessoa pessoa = null;
		String documento = facadeContext.getFields().get("documento").toString();
		boolean temRepresentanteLegal=true;
		
		switch (tipoIdentificacao.intValue()) {
		case Pessoa.CPF:
			XContext.logger.debug("Iniciando login utilizando CPF");
			pessoa = PessoaFisica.findByIdentificacao(documento);
			break;
		case Pessoa.PASSAPORTE:
			XContext.logger.debug("Iniciando login utilizando PASSAPORTE");
			pessoa = PessoaFisica.findByIdentificacao(documento);
			break;
		case Pessoa.CNPJ:
			XContext.logger.debug("Iniciando login utilizando CNPJ");
			pessoa = PessoaJuridica.findByIdentificacao(documento);
			PessoaJuridica pj = (PessoaJuridica)pessoa;
			if (pj != null ) {
				Pessoa rep = pj.getRepresentanteLegal();
				Pessoa rep2 = pj.getRepresentanteLegal2();
				if(rep==null && rep2==null){
					temRepresentanteLegal=false;
				}
			}

			break;
		case Pessoa.ID_ESTRANGEIRA:
			XContext.logger.debug("Iniciando login utilizando ID_ESTRANGEIRA");
			String tipoIdentificacaoEstrangeira = facadeContext.getFields().get("tipoIdentificacaoEstrangeira").toString();
			pessoa = PessoaJuridica.findByIdentificacao(documento, tipoIdentificacaoEstrangeira);
			break;
		}
		
		facadeContext.getRequest().getSession(true).setAttribute("TEM.REPRESENTANTE.LEGAL", temRepresentanteLegal );


		
		// Verifica se a pessoa existe no sistema
		if (pessoa == null) {
			throw new FacadeWarnException("O usuário não existe ou está inativo.");
		}

		facadeContext.getFields().remove("User");
		facadeContext.getFields().put("User", pessoa.getUser().getLogin());
		facadeContext.getFields().put("pkUser", pessoa.getUser().getPkUser());
		User user = pessoa.getUser();

		// Verifica se o login existe
		if (user == null) {
			throw new FacadeWarnException("O usuário não existe ou está inativo.");
		}

		// verifica se esta bloqueado
		if (user.getBloqueado().intValue() == User.BLOQUEADO_YES.intValue()) {
			throw new FacadeWarnException("O usuário está bloqueado.");
		}

		XContext.logger.debug("Adicionando a variável FLORESTAL.PESSOAFISICA. "+pessoa);
		facadeContext.getRequest().getSession(true).setAttribute("FLORESTAL.PESSOA", pessoa);
		facadeContext.getRequest().getSession(true).setAttribute("FLORESTAL.pkPESSOA", pessoa.getPkPessoa());
	}

	@Override
	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		Login login = (Login) facadeContext.getRequest().getSession().getAttribute("XFWEB_LOGIN");
		
		XContext.logger.debug("Definindo injeção @LoggedIn ... ["+login.getUser().getLogin()+"]");
		userController.setUser(login.getUser());
		XContext.logger.debug("Definindo injeção @RemoteHost ... ["+facadeContext.getRequest().getRemoteAddr()+"]");
		userController.setHost(facadeContext.getRequest().getRemoteAddr());
	}
}
