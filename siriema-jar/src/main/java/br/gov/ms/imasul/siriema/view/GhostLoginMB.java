package br.gov.ms.imasul.siriema.view;

import java.io.Serializable;

import javax.enterprise.context.SessionScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.xfweb.security.Login;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * @author dqmota
 *
 */
@Named
@SessionScoped
public class GhostLoginMB implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private TipoIdentificacaoPessoa tipoIdentificacao;
	private String numeroIdentificacao;

	@Inject
	protected SecurityMB security;
	
	@Inject
	protected MenuInterno menuInterno;
	
	@Inject
	protected FacesUtil facesUtil;

	public GhostLoginMB() {
		this.tipoIdentificacao = TipoIdentificacaoPessoa.CPF;
	}

	/**
	 * @return the tipoIdentificacao
	 */
	public TipoIdentificacaoPessoa getTipoIdentificacao() {
		return tipoIdentificacao;
	}

	/**
	 * @param tipoIdentificacao the tipoIdentificacao to set
	 */
	public void setTipoIdentificacao(TipoIdentificacaoPessoa tipoIdentificacao) {
		this.tipoIdentificacao = tipoIdentificacao;
	}

	/**
	 * @return the numeroIdentificacao
	 */
	public String getNumeroIdentificacao() {
		return numeroIdentificacao;
	}

	/**
	 * @param numeroIdentificacao the numeroIdentificacao to set
	 */
	public void setNumeroIdentificacao(String numeroIdentificacao) {
		this.numeroIdentificacao = numeroIdentificacao;
	}

	public String doLogin() {
		Pessoa pessoa = null;
		switch (tipoIdentificacao) {
		case CPF:
			pessoa = PessoaFisica.findByIdentificacao(numeroIdentificacao);
			break;
		case PASSAPORTE:
			pessoa = PessoaFisica.findByIdentificacao(numeroIdentificacao);
			break;
		case CNPJ:
			pessoa = PessoaJuridica.findByIdentificacao(numeroIdentificacao);
			break;
		case IDENTIFICACAO_ESTRANGEIRA:
			pessoa = PessoaJuridica.findByIdentificacao(numeroIdentificacao);
			break;
		}
		
		FacesUtil.getHttpSession().setAttribute("XFWEB_LOGIN", new Login(pessoa.getUser()));
		FacesUtil.getHttpSession().setAttribute("FLORESTAL.PESSOA", pessoa);
		FacesUtil.getHttpSession().setAttribute("FLORESTAL.pkPESSOA", pessoa.getPkPessoa());
		
		security.reload();
		menuInterno.setNodes(null);
		return security.getHome();
	}

}