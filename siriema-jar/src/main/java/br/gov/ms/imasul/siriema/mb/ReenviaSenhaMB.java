package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Named;
import javax.servlet.http.HttpSession;

import br.com.nexen.xfweb.util.XMessage;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IUsuarioBO;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

import java.io.IOException;

@Named("reenviaSenhaMB")
@ConversationScoped
public class ReenviaSenhaMB extends BaseMB<Usuario> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@EJB
	private IUsuarioBO usuarioBO;

	@EJB
	private IPessoaBO pessoaBO;

	private Pessoa pessoa;

	private PessoaFisica pessoaFisica;

	private String tipoIdentificacao = "CPF";

	private String identificacao = "";

	private String validacao = "";

	private boolean emailSent;

	public String getTipoIdentificacao() {
		return tipoIdentificacao;
	}

	public void setTipoIdentificacao(String tipoIdentificacao) {
		this.tipoIdentificacao = tipoIdentificacao;
	}

	public String getIdentificacao() {
		return identificacao;
	}

	public void setIdentificacao(String identificacao) {
		this.identificacao = identificacao;
	}

	public String getValidacao() {
		return validacao;
	}

	public void setValidacao(String validacao) {
		this.validacao = validacao;
	}

	private void setupModel() {
		this.model = usuarioBO.findByLogin(identificacao.replaceAll("\\D+", ""));
	}

	public void confirm() {
		try {
			setupModel();
			usuarioBO.confirmaEnvioSenha(model, getPessoaFisicaByUser(model));
			facesUtil.addInfoMessage("messageInfo","Solicitação de alteração de senha enviada com sucesso.");
			emailSent = true;
			pessoa = null;
		} catch (SGIException e) {
			facesUtil.addErrorMessage("messageInfo", e.getMessage());
		}
	}

	public void redirectToRootPage(){
		try {
			FacesContext.getCurrentInstance().getExternalContext().redirect(
					FacesUtil.getInitParameter("SIRIEMA_ROOT_PAGE"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public PessoaFisica getPessoaFisicaByUser(Usuario usuario) {
		return usuarioBO.findPessoaFisicaByUsuario(usuario);
	}


	public boolean emailSent(){
		return emailSent;
	}

	public void preRenderViewConfirma() {
		if (!FacesUtil.isPostback()) {
			try {
				setupModel();
				if (model != null) {
					String message = usuarioBO.geraMD5(model);
					if (message.equals(validacao)) {
						send();
					} else {
						facesUtil.redirectRootPage("O endereço de confirmação não é válido. Solicite novamente a alteração de sua senha", Level.ERROR);
					}
				} else {
					facesUtil.redirectRootPage("O endereço de confirmação não é válido. Solicite novamente a alteração de sua senha", Level.ERROR);
				}
			} catch (SGIException e) {
				facesUtil.redirectRootPage(e.getMessage(), Level.ERROR);
			}
		}
	}

	private void send() {
		try {
			usuarioBO.reenviaSenha(model);
			facesUtil.redirectRootPage("Uma nova senha foi enviada com sucesso.", Level.INFO);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void findPessoaByUsuario() {
		setupModel();
		setPessoa(usuarioBO.findPessoaByUsuario(model));
	}

	public boolean isShowEmail(){
		if(pessoa != null){
			if(pessoa.getEmail() != null || pessoa.getEmailAlternativo() != null){
				return true;
			}
		}
		return false;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public PessoaFisica getPessoaFisica() {
		return pessoaFisica;
	}

	public void setPessoaFisica(PessoaFisica pessoaFisica) {
		this.pessoaFisica = pessoaFisica;
	}
}
