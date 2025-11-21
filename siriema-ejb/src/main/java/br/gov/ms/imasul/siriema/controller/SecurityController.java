package br.gov.ms.imasul.siriema.controller;

import java.io.Serializable;

import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped;
import javax.enterprise.inject.Instance;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.annotation.UsuarioLoggedIn;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IUsuarioBO;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.imasul.xfweb.controller.UserController;
import br.gov.ms.sgi.crud.exception.SGIException;

@SessionScoped
public class SecurityController implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject Instance<UserController> userSource;
	
	@EJB IUsuarioBO usuarioBO;
	
	@EJB IPessoaBO pessoaBO;
	
	/**
	 * 
	 */
	public Pessoa getLoggedIn() throws SGIException {
		return pessoaBO.getPessoaByUsuario(getUsuarioLoggedIn());
	}
	
	/**
	 * 
	 */
	@Produces @UsuarioLoggedIn
	public Usuario getUsuarioLoggedIn() throws SGIException {
		return usuarioBO.findByUser(userSource.get().getUser());
	}
	
	/**
	 * 
	 */
	@Produces @PessoaLoggedIn
	public IPessoa getPessoa() throws SGIException {
		return getLoggedIn();
	}


}