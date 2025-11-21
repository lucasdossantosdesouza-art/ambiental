package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.com.nexen.xfweb.exception.EncryptException;
import br.gov.ms.imasul.siriema.bo.IUsuarioBO;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class PreferenciaSenhaMB extends BaseMB<Usuario> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private String senhaAntiga;

	private String senhaNova;

	private String senhaNovaConfirm;

	@Inject
	private SecurityMB security;

	@EJB
	private IUsuarioBO usuarioBO;

	/**
	 * @return the senhaAntiga
	 */
	public String getSenhaAntiga() {
		return senhaAntiga;
	}

	/**
	 * @param senhaAntiga
	 *            the senhaAntiga to set
	 */
	public void setSenhaAntiga(String senhaAntiga) {
		this.senhaAntiga = senhaAntiga;
	}

	/**
	 * @return the senhaNova
	 */
	public String getSenhaNova() {
		return senhaNova;
	}

	/**
	 * @param senhaNova
	 *            the senhaNova to set
	 */
	public void setSenhaNova(String senhaNova) {
		this.senhaNova = senhaNova;
	}

	/**
	 * @return the senhaNovaConfirm
	 */
	public String getSenhaNovaConfirm() {
		return senhaNovaConfirm;
	}

	/**
	 * @param senhaNovaConfirm
	 *            the senhaNovaConfirm to set
	 */
	public void setSenhaNovaConfirm(String senhaNovaConfirm) {
		this.senhaNovaConfirm = senhaNovaConfirm;
	}

	/**
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#viewDefault()
	 */
	@Override
	public String viewDefault() {
		return "changepassword_page";
	}

	/**
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#save()
	 */
	@Override
	public String save() {
		try {
			if (!senhaNova.equals(senhaNovaConfirm)) {
				facesUtil.addErrorMessage(null, "A nova senha não foi confirmada corretamente.");
				return null;
			}
			this.model = usuarioBO.findByUser(security.getLogin().getUser());
			usuarioBO.alterarSenha(model, senhaNova, senhaAntiga);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		} catch (EncryptException e) {
			facesUtil.redirectRootPage("Ocorreu um erro na operação. Por favor tente novamente.", Level.ERROR);
		}

		Pessoa pessoa = this.usuarioBO.findPessoaByUsuario(this.model);
		/* Redireciona para a home page apos alteracao */
		if (TipoPessoa.TECNICO.equals(pessoa.getTipo())) {
			return facesUtil.redirectToPageWithMessage("/default", "Senha alterada com sucesso.", SGIException.Level.INFO);
		}
		return facesUtil.redirectToPageWithMessage("/externo", "Senha alterada com sucesso.", SGIException.Level.INFO);
	}

	/**
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#preRenderView()
	 */
	@Override
	public void preRenderView() {
		
		if(security.getLogin() == null){
			security.reload();
		}
		
		if (security.getLogin() == null) {
			facesUtil.redirectRootPage("Esta operação requer autenticação.", Level.WARNING);
		}
	}

}
