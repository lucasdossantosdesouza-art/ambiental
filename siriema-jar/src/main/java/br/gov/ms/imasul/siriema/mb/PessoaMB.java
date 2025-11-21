/**
 *
 */
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.SelectEvent;

import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * @author Helton M. Leite
 *
 */
@Named("pessoaMB")
@ConversationScoped
public class PessoaMB extends BaseMB<Pessoa>{

	@Inject
	private PessoaFisicaMB pessoaFisicaMB;

	@Inject
	private PessoaJuridicaMB pessoaJuridicaMB;

	@EJB
	private IPessoaBO pessoaBO;

	private static final long serialVersionUID = 1L;

	private Integer activeTab = 0;

	private TipoPessoa tipoPessoa;

	private Pessoa pessoa;

	private PessoaFisica pessoaFisica;

	private PessoaJuridica pessoaJuridica;

	/**
	 * Método para recuperar a entidade pessoa pela pkPessoa logada no siriema
	 * @return Pessoa
	 */
	public Pessoa getSessionPessoa() {
		Integer id = (Integer) FacesUtil.getHttpSession().getAttribute("FLORESTAL.pkPESSOA");
		Pessoa sessao = null;
		
		if (id != null) {
			sessao = pessoaBO.findById(Pessoa.class, id); 
		}
		
		return sessao;
	}

	/**
	 * Método para recuperar a entidade de pessoa fisica da sessão
	 * @return PessoaFisica
	 */
	public PessoaFisica getSessionPessoaFisica() {
		Integer id = (Integer) FacesUtil.getHttpSession().getAttribute("FLORESTAL.pkPESSOA");
		return pessoaFisicaMB.getSessionPessoaFisica(id);
	}

	/**
	 * Método para recuperar a entidade de pessoa juridica da sessão
	 * @return PessoaJuridica
	 */
	public PessoaJuridica getSessionPessoaJuridica() {
		Integer id = (Integer) FacesUtil.getHttpSession().getAttribute("FLORESTAL.pkPESSOA");
		return pessoaJuridicaMB.getSessionPessoaJuridica(id);
	}

	/**
	 * Método para recuperar o responsável tecnico pela declaração
	 * @param numeroIdentificacao
	 * @return List<Pessoa>
	 */
	public List<PessoaFisica> autoComplete(String numeroIdentificacao) {
		try {
			if (numeroIdentificacao.trim().length() > 13) {
				List<Pessoa> listPessoa = pessoaBO.autoComplete(numeroIdentificacao+"%");
				List<PessoaFisica> listPessoaFisica = new ArrayList<PessoaFisica>();
				for (Iterator<Pessoa> iterator = listPessoa.iterator(); iterator.hasNext();) {
					PessoaFisica pessoaFisica = (PessoaFisica) iterator.next();
					listPessoaFisica.add(pessoaFisica);
				}

				if (listPessoaFisica != null && listPessoaFisica.size() > 0) {
					return listPessoaFisica;
				} else {
					this.facesUtil.addInfoMessage(null, "Responsável Técnico não cadastrado no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar responsável técnico.");
			return null;
		}
	}

	/**
	 * Método para setar o objeto pessoa na seleção do componente
	 * @param event
	 */
	public void handleSelect(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			log.info(((Pessoa) event.getObject()).getNomeCompleto());
		    setModel((Pessoa) event.getObject());
		} else {
			log.info("Objeto nulo!");
		}
	}

	public Integer getActiveTab() {
		return activeTab;
	}

	public void setActiveTab(Integer activeTab) {
		this.activeTab = activeTab;
	}

	/*
	 * REDIRECTS
	 */
	public String redirect(String tipo){
		//this.model = getModelInstance();
		this.beginConversation();
		activeTab = 0;
		if(tipo.equals("cpf")){
			pessoaFisicaMB.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF);
			return redirectPessoaFisica();
		}else if(tipo.equals("passaporte")){
			pessoaFisicaMB.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.PASSAPORTE);
			return redirectPessoaFisica();
		}else if (tipo.equals("pescacpf")) {
			pessoaFisicaMB.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF);
			return redirectPessoaFisicaPesca();
		}else if (tipo.equals("pescapassaporte")) {
			pessoaFisicaMB.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.PASSAPORTE);
			return redirectPessoaFisicaPesca();
		}else if(tipo.equals("cnpj")){
			pessoaJuridicaMB.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CNPJ);
			pessoaJuridicaMB.getModel().setNacionalidade("BRASILEIRA");
			return redirectPessoaJuridica();
		}else {
			pessoaJuridicaMB.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.IDENTIFICACAO_ESTRANGEIRA);
			return redirectPessoaJuridica();
		}
	}

	private String redirectPessoaFisica(){
		pessoaFisicaMB.setisNewExterno(true);
		return "pessoafisicanew?faces-redirect=true";
	}

	private String redirectPessoaJuridica(){
		pessoaJuridicaMB.setisNewExterno(true);
		return "pessoajuridicanew?faces-redirect=true";
	}

	private String redirectPessoaFisicaPesca(){
		pessoaFisicaMB.setisNewExterno(true);
		return "pessoafisicapesca?faces-redirect=true";
	}


	/**
	 * Método para setar o objeto pessoa na seleção do componente
	 * @param event
	 */
	public void handleSelectPessoaFisica(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			pessoa = (PessoaFisica) event.getObject();

		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar a pessoa.");
		}
	}

	public void handleSelectPessoaJuridica(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			pessoa = (PessoaJuridica) event.getObject();

		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar a pessoa.");
		}
	}

	public Pessoa getPessoaByUsuarioID(Usuario usuario) {
		try {
			return pessoaBO.getPessoaByUsuario(usuario);
		} catch (Exception e) {
			this.facesUtil.addInfoMessage(null, "Não foi possivel localizar pessoa por usuario.");
		}
		return null;
	}
	
	public TipoPessoa getTipoPessoa() {
		return tipoPessoa;
	}

	public void setTipoPessoa(TipoPessoa tipoPessoa) {
		this.tipoPessoa = tipoPessoa;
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

	public PessoaJuridica getPessoaJuridica() {
		return pessoaJuridica;
	}

	public void setPessoaJuridica(PessoaJuridica pessoaJuridica) {
		this.pessoaJuridica = pessoaJuridica;
	}


}