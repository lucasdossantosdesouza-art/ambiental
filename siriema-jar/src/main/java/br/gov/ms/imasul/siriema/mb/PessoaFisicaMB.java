package br.gov.ms.imasul.siriema.mb;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;

import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.entity.*;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

import org.primefaces.event.SelectEvent;
import org.primefaces.event.TabChangeEvent;
import org.primefaces.model.SortOrder;

import br.gov.ms.imasul.siriema.bo.IPessoaAlteracaoCadastralBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaFisicaBO;
import br.gov.ms.imasul.siriema.bo.ITecnicoBO;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.Grupo;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaAlteracaoCadastral;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaRamoAtividade;
import br.gov.ms.imasul.siriema.entity.RelacaoPessoa;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.PrimefacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class PessoaFisicaMB extends BaseMB<PessoaFisica> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EJB IPessoaFisicaBO pessoaFisicaBO;
	
	@EJB IPessoaBO pessoaBO;
	
	@EJB ITecnicoBO tecnicoBO;

	@EJB
	IPessoaEnderecoCorrespondenciaBO enderecoCorrespondenciaBO;
	
	@EJB 
	IPessoaAlteracaoCadastralBO pessoaAlteracaoCadastralBO;

	@Inject SecurityMB securityMB;
	
	private TipoIdentificacaoPessoa tipoIdentificacaoPessoa;

	private PessoaEnderecoCorrespondencia pessoaEnderecoCorrespondencia;

	private PessoaRamoAtividade pessoaRamoAtividade = new PessoaRamoAtividade();

	private List<PessoaRamoAtividade> ramoAtividades = new ArrayList<PessoaRamoAtividade>();

	private Grupo grupo = new Grupo();

	@Inject RamoAtividadeMB ramoAtividadeMB;

	@Inject CentroInformacaoMB centroInformacaoMB;

	private String matriculaTecnico;
	
	private Boolean disabledCPFPassaporte = false;

	private boolean isNewExterno = false;

	private Integer id = 0;

	private String abaAtual = "default";

	private PessoaFisica pessoaConjuge = new PessoaFisica();

	public void setId(Integer id){
		this.id = id;
		this.model = pessoaFisicaBO.findById(PessoaFisica.class, id);
		if(model != null && model.isPersistent()){
			this.getTipoIdentificacaoPessoa(this.getModel());
		}
	}

	public String getAbaAtual() {
		return abaAtual;
	}

	public void setAbaAtual(String abaAtual) {
		this.abaAtual = abaAtual;
	}

	public void onTabChange(TabChangeEvent event) {
		this.abaAtual = event.getTab().getId();
	}

	public Integer getId(){
		return this.id;
	}

	public PessoaFisicaMB() {
		orderListBy = "nome";
	}
	
	/**
	 * @return the tipoIdentificacaoPessoa
	 */
	public TipoIdentificacaoPessoa getTipoIdentificacaoPessoa() {
		return tipoIdentificacaoPessoa;
	}

	public TipoIdentificacaoPessoa getTipoIdentificacaoPessoa(PessoaFisica pessoaFisica) {
		if (pessoaFisica.getCpf() != null) {
			this.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF) ;
		} else {
			this.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.PASSAPORTE);
		}
		return tipoIdentificacaoPessoa;
	}

	/**
	 * @param tipoIdentificacaoPessoa the tipoIdentificacaoPessoa to set
	 */
	public void setTipoIdentificacaoPessoa(
			TipoIdentificacaoPessoa tipoIdentificacaoPessoa) {
		this.tipoIdentificacaoPessoa = tipoIdentificacaoPessoa;
	}

	public PessoaEnderecoCorrespondencia getPessoaEnderecoCorrespondencia() {
		return pessoaEnderecoCorrespondencia;
	}

	public void setPessoaEnderecoCorrespondencia(PessoaEnderecoCorrespondencia pessoaEnderecoCorrespondencia) {
		this.pessoaEnderecoCorrespondencia = pessoaEnderecoCorrespondencia;
	}

	/**
	 * @return the pessoaRamoAtividade
	 */
	public PessoaRamoAtividade getPessoaRamoAtividade() {
		return pessoaRamoAtividade;
	}

	/**
	 * @param pessoaRamoAtividade the pessoaRamoAtividade to set
	 */
	public void setPessoaRamoAtividade(PessoaRamoAtividade pessoaRamoAtividade) {
		this.pessoaRamoAtividade = pessoaRamoAtividade;
	}

	/**
	 * @return the ramoAtividades
	 */
	public List<PessoaRamoAtividade> getRamoAtividades() {
		return ramoAtividades;
	}

	/**
	 * @param ramoAtividades the ramoAtividades to set
	 */
	public void setRamoAtividades(List<PessoaRamoAtividade> ramoAtividades) {
		this.ramoAtividades = ramoAtividades;
	}

	/**
	 * @return the grupo
	 */
	public Grupo getGrupo() {
		return grupo;
	}

	/**
	 * @param grupo the grupo to set
	 */
	public void setGrupo(Grupo grupo) {
		this.grupo = grupo;
	}

	/**
	 * @return the disabledCPFPassaporte
	 */
	public Boolean getDisabledCPFPassaporte() {
		return disabledCPFPassaporte;
	}

	/**
	 * @param disabledCPFPassaporte the disabledCPFPassaporte to set
	 */
	public void setDisabledCPFPassaporte(Boolean disabledCPFPassaporte) {
		this.disabledCPFPassaporte = disabledCPFPassaporte;
	}

	@Override
	public String viewNew() {
		String result = super.viewNew();
		super.beginConversation();
		tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.CPF;
		this.model.setTipo(TipoPessoa.FISICA);
		return result;
	}

	@Override
	public String viewEdit() {
		if (model != null) {
			this.getTipoIdentificacaoPessoa(this.getModel());
			return super.viewEdit();
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar uma pessoa física na listagem abaixo.");
			return null;
		}
}

	@Override
	public String viewDetail() {
		this.buildEnderecoCorrespondencia();
		return super.viewDetail();
	}

	public String validaCampoNumeroIdentificacao() {
		if(temNumeroIdentificacaoCadastrado()){
			facesUtil.addWarningMessage(null, "Já existe um cadastro com o número de identificação " + model.getNumCpfPassaporte() + ". Acesse a página de login e utilize a opção "
					+ " \"Esqueci Minha Senha/E-mail\" " + "para recuperar seu acesso.");
		}
		return null;

	}

	private boolean temNumeroIdentificacaoCadastrado() {

		Pessoa numeroIdentificacao = pessoaBO.findByDocumento(model.getNumeroIdentificacao());

		if (numeroIdentificacao != null) {
			return true;
		}

		return false;

	}

	@Override
	public String save() {
		try {
			boolean novoCadastro = false;
			if(this.model.getId() == null){
				novoCadastro = true;
			}
			this.setModel(pessoaFisicaBO.save(this.model));
			/**
			 Bloqueio do envio de email. Sprint 10 - em 08/04/2025.

			 if(novoCadastro){
				pessoaFisicaBO.sendMail(this.getModel());
			}*/
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, "Erro ao salvar dados.");
			return null;
		}
		FacesContext.getCurrentInstance().getExternalContext().getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Seu cadastro foi efetuado com sucesso!");
		return saveRedirect();
	}

	public String saveExterno() {
		try {
			this.setModel(pessoaFisicaBO.save(this.model));
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao salvar dados.");
			return null;
		}
		FacesContext.getCurrentInstance().getExternalContext().getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Seu cadastro foi efetuado com sucesso!!");
		return "detail?faces-redirect=true";
	}

	private String saveRedirect(){
		if(isNewExterno == true){
			endConversation();
			FacesUtil.getFlash().put("login", model.getUser().getLogin());
			FacesUtil.getFlash().put("senha", model.getUser().getClearTextPassword());
			FacesUtil.getFlash().put("email", model.getUser().getEmail());
			return "cadastro_sucesso?faces-redirect=true";
		}else{
			return viewDefaultRedirect();
		}

	}

	public String cancelExterno() {
		return "detail?faces-redirect=true";
	}

	@Override
	public String viewDefault() {
		this.setOrderListBy("nome");
		return viewDefault(true);
	}

	public void preRenderDetailExterno() {
		try {
			securityMB.check("EXT_ITEM_CAD_PF",false,"VIEW");
			beginConversation();
			this.setModel(getSessionPessoaFisica());
			this.getTipoIdentificacaoPessoa(this.getModel());
			//	validação para abilitar ou desabilitar o atributo CPF/Passaporte de pessoa fisica.
			if (this.model.getTipo().equals(TipoPessoa.TECNICO))
				this.setDisabledCPFPassaporte(false);
			else
				this.setDisabledCPFPassaporte(true);
			this.buildEnderecoCorrespondencia();
		} catch(SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public String viewEditExterno() {
		try {
			if (this.model.isPersistent()) {
				return "edit?faces-redirect=true";
			} else {
				this.facesUtil.addWarningMessage(null, "Favor selecionar uma pessoa física na listagem abaixo.");
			}
		} catch(SGIException e) {
			facesUtil.addMessage(e);
		}
		return "";
	}

	/**
	 * Método recupera a pessoa fisica logada na sessão.
	 * @return PessoaFisica
	 */
	public PessoaFisica getSessionPessoaFisica() {
		try {
			Integer id = (Integer) FacesUtil.getHttpSession().getAttribute("FLORESTAL.pkPESSOA");

			if (id != null) {
				PessoaFisica pessoaFisica = null;
				pessoaFisica = (PessoaFisica) pessoaFisicaBO.findById(PessoaFisica.class, id);
				if (pessoaFisica == null) {
					pessoaFisica = tecnicoBO.findById(PessoaFisica.class, id);
				}
				return pessoaFisica;
			} else {
				return null;
			}
		} catch (Exception e) {
			log.info("Erro MB pessoa fisica: "+e.getMessage());
		}
		return null;
	}

	/**
	 * Método recupera a pessoa fisica por pkPessoa
	 * @param pkPessoa
	 * @return PessoaFisica
	 */
	public PessoaFisica getSessionPessoaFisica(Integer pkPessoa) {
		try {
			if (pkPessoa != null) {
				PessoaFisica pessoaFisica = null;
				pessoaFisica = (PessoaFisica) pessoaFisicaBO.findById(PessoaFisica.class, pkPessoa);

				return pessoaFisica;
			} else {
				return null;
			}
		} catch (Exception e) {
			log.info("Erro MB pessoa fisica: "+e.getMessage());
		}
		return null;
	}


	/**
	 * Método para recuperar pessoa física através do cpf
	 * @param numeroIdentificacao
	 * @return List<Pessoa>
	 */
	public List<PessoaFisica> autoComplete(String numeroIdentificacao) {
		try {
			String numero = numeroIdentificacao.trim().replace("_", "").replace(".", "").replace(" ", "").replace("-","");

			if (numero.length() > 10) {
				List<PessoaFisica> listPessoaFisica = pessoaFisicaBO.autoComplete(numeroIdentificacao);

				if (listPessoaFisica != null && listPessoaFisica.size() > 0) {
					return listPessoaFisica;
				} else {
					this.facesUtil.addWarningMessage(null, "Pessoa Física não encontrada no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar cadastro de pessoas físicas.");
			return null;
		}
	}

	/**
	 * Método para setar o objeto pessoa na seleção do componente
	 * @param event
	 */
	public void handleSelect(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
		    setModel((PessoaFisica) event.getObject());
		} else {
			log.info("Objeto nulo!");
		}
	}

	/**
	 * Método para adicionar ramo de atividade a uma pessao fisica
	 */
	public void addPessoaRamoAtividade() {
		//pega o ramo atividade setado pelo componente
		validacaoUtil.assertRequired(ramoAtividadeMB.getRamoAtividade(), "Selecione um Ramo de Atividade.");

		if (!validacaoUtil.isValid()) return;

		pessoaRamoAtividade.setRamoAtividade(ramoAtividadeMB.getRamoAtividade());
		ramoAtividades.add(pessoaRamoAtividade);

		pessoaRamoAtividade = new PessoaRamoAtividade();
		ramoAtividadeMB.setRamoAtividade(null);
	}

	/**
	 * Método para remover da lista de pessaoRamoAtividade um ramo de atividade enviado como parametro
	 * @param ramoAtividade
	 */
	public void deletePessoaRamoAtividade(PessoaRamoAtividade ramoAtividade) {
		ramoAtividades.remove(ramoAtividade);
	}

	public String reenviaSenha(){
		try {
			pessoaFisicaBO.reenviaSenha(this.model);
			this.facesUtil.addInfoMessage(null, "Uma nova senha foi gerada e enviada ao seu e-mail. Verifique-o dentro de alguns minutos.");
		}catch (SGIInfoException e) {
			this.facesUtil.addMessage(e);
		}catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}catch (Exception e) {
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, "Erro ao enviar email.");
		}
		return null;
	}

	public String criarTecnico() {
		try {
			if (this.model != null && this.model.isPersistent()) {

				PessoaFisica tecnico = pessoaFisicaBO.criarTecnico(this.getModel(), this.centroInformacaoMB.getCentroInformacao(), this.getGrupo(), this.matriculaTecnico);
				if (tecnico != null && tecnico.getId() > 0) {
					this.facesUtil.addInfoMessage(null, "Técnico criado com sucesso!");
				} else {
					throw new SGIErrorException("Não foi possivel criar técnico apartir deste cadastro de pessoa física.");
				}
			} else {
				throw new SGIWarnException("Favor selecionar uma pessoa física na listagem abaixo.");
			}
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		} finally {
			this.centroInformacaoMB.setCentroInformacao(null);
			this.setGrupo(null);
		}
		return refreshDefault();
	}
	
	/**
	 * 
	 */
	public void autoCompleteConjuge() {
		String cpfConjuge = pessoaConjuge.getCpf();
		if (cpfConjuge == null) {
			model.setConjuge(null);
			pessoaConjuge = new PessoaFisica();
		} else {
			try {
				PessoaFisica pessoa = pessoaFisicaBO.findByCPF(cpfConjuge);
				if (pessoa != null) {
					model.setConjuge(pessoa);
					pessoaConjuge = new PessoaFisica();
				} else {
					PrimefacesUtil.addCallbackParam("conjugenaoencontrado", true);
					facesUtil.addWarningMessage("dialogConjuge", "Nenhum cadastro encontrado para o CPF informado.");
				}
			} catch (SGIException e) {
				facesUtil.addMessage(e);
			}			
		}
	}
	
	public void saveNovoConjuge() {
		validacaoUtil.assertRequired(pessoaConjuge.getNome(), "Nome do Cônjuge - Preenchimento Obrigatório.", "dialogConjuge");
		validacaoUtil.assertRequired(pessoaConjuge.getCpf(), "CPF do Cônjuge - Preenchimento Obrigatório.", "dialogConjuge");
		validacaoUtil.assertRequired(pessoaConjuge.getDataNascimento(), "Data de Nascimento do Cônjuge - Preenchimento Obrigatório.", "dialogConjuge");
		validacaoUtil.assertRequired(pessoaConjuge.getEmail(), "E-mail do Cônjuge - Preenchimento Obrigatório.", "dialogConjuge");
		if (!validacaoUtil.isValid()) {
			return;
		}
		model.setConjuge(pessoaConjuge);
		pessoaConjuge = new PessoaFisica();
	}
	
	public void imprimirComprovanteAlteracaoNome(){
		
		if (model == null || !model.isPersistent()) {
			String pessoaId = FacesUtil.findComponent(FacesContext.getCurrentInstance().getViewRoot(), "alteracaoCadastral").getClientId();
			pessoaId = pessoaId.substring(pessoaId.indexOf("-")+1);
			model = bo.findById(PessoaFisica.class, Integer.valueOf(pessoaId));
		}
		
		List<PessoaAlteracaoCadastral> alteracoesCadastrais = listPessoaAlteracaoCadastrais();
		PessoaAlteracaoCadastral alteracaoCadastral = alteracoesCadastrais.get(alteracoesCadastrais.size() - 1);
	
		if(alteracaoCadastral != null){
			
			ReportUtil reportUtil = new ReportUtil();
			Connection conn = reportUtil.getConnection();
			try{
				Map<String, Object> params = new HashMap<String, Object>();
				HttpServletRequest request = (HttpServletRequest)FacesContext.getCurrentInstance().getExternalContext().getRequest();
				Integer id = pessoaAlteracaoCadastralBO.findLastId(alteracaoCadastral);
				String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
				params.put("id", id);
				params.put("IMAGE_DIR",  imageDir);
				String report = reportUtil.getCaminhoArquivo() + "/" + "ComprovanteAlteracaoNome.jasper";
				JasperPrint print = JasperFillManager.fillReport(report, params, conn);
				String nome = "doc";
				if (model.getTipoPessoa().equals(TipoPessoa.FISICA)){
					nome = "Comprovante_de_alteracao_de_Nome";
				}else if(model.getTipoPessoa().equals(TipoPessoa.JURIDICA)){
					nome = "Comprovante_de_alteracao_de_Razaosocial";
				}
				reportUtil.imprimeRelatorio("application/pdf", nome, print);
			}catch(SGIException e){
				facesUtil.addMessage(e);
			} catch (JRException e) {
				e.printStackTrace();
			}finally{
				try{
					conn.close();
				}catch(SQLException e){
					facesUtil.addErrorMessage(null, e.getMessage());
				}
			}
		}
		else{
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
		}
	}
	
	public void cancelNovoConjuge() {
		pessoaConjuge = new PessoaFisica();
	}

	/**
	 * @return the isNewExterno
	 */
	public boolean getisNewExterno() {
		return isNewExterno;
	}

	/**
	 * @param isNewExterno the isNewExterno to set
	 */
	public void setisNewExterno(boolean isNewExterno) {
		this.isNewExterno = isNewExterno;
	}
	
	public String viewEditNome(){
		return "editNome?faces-redirect=true";
	}
	
	public List<PessoaAlteracaoCadastral> listPessoaAlteracaoCadastrais(){
		try{
			getModel();
			return pessoaBO.getPessoaAlteracaoCadastrais(model).isEmpty() ? null : pessoaBO.getPessoaAlteracaoCadastrais(model);
		}catch(SGIException e){
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public List<PessoaAlteracaoCadastral> listPessoaAlteracaoCadastraisSemUltimo(){
		try{
			getModel();
			List<PessoaAlteracaoCadastral> alteracoes = pessoaBO.getPessoaAlteracaoCadastrais(model);
			if(!alteracoes.isEmpty()){
				alteracoes.remove(alteracoes.get(0));				
			}
			return alteracoes;
		}catch(SGIException e){
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public List<RelacaoPessoa> procuradoresPessoa(){
		try{
			getModel();
			return pessoaBO.getRelacaoPessoaByPessoaAndTipoProcurador(model);
		}catch(SGIException e){
			facesUtil.addMessage(e);
		}
		return null;
	}
	
	public List<PessoaDocumento> listPessoaDocumento(){
		return pessoaBO.getDocumentosAtuais(model);
	}

	public PessoaFisica getPessoaConjuge() {
		return pessoaConjuge;
	}

	public void setPessoaConjuge(PessoaFisica pessoaConjuge) {
		this.pessoaConjuge = pessoaConjuge;
	}
	
	public String getMatriculaTecnico() {
		return matriculaTecnico;
	}

	public void setMatriculaTecnico(String matriculaTecnico) {
		this.matriculaTecnico = matriculaTecnico;
	}
	
	@Override
	public void loadList() {
		list = pessoaFisicaBO.findAllByTipo(TipoPessoa.FISICA);
	}
	
	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<PessoaFisica>() {

			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<PessoaFisica> load(int startingAt, int maxPerPage, String sortField, 
					SortOrder sortOrder, Map<String, String> filters) {
				datasource = pessoaFisicaBO.findAllByTipo(TipoPessoa.FISICA, startingAt, maxPerPage);
				if (getRowCount() == 0) {
					setRowCount(pessoaFisicaBO.countAllByTipo(TipoPessoa.FISICA).intValue());
				}
				setPageSize(maxPerPage);
				return datasource;
			}
			
		};
	}
	
	@Override
	public String lazySearch() {
		filters.put("tipo", TipoPessoa.FISICA);
		return super.lazySearch();
	}
	
	@Override
	public String viewFilter() {
		filters.put("tipo", TipoPessoa.FISICA);
		return super.viewFilter();
	}
	
	@Override
	public void clearFilters() {
		super.clearFilters();
		filters.put("tipo", TipoPessoa.FISICA);
	}

	public boolean isTecnicoImasul(){
		if(model != null){
			if(model.getTipoPessoa() != null){
				return model.getTipoPessoa().equals(TipoPessoa.TECNICO);
			}
		}
		return false;
	}

	private void buildEnderecoCorrespondencia() {
		if(this.model != null){
			String numeroIdentificacao = this.model.getNumeroIdentificacao();
			PessoaEnderecoCorrespondencia enderecoCorrespondencia = this.enderecoCorrespondenciaBO
					.findContatoAtivoByNumeroDeIdentificacao(numeroIdentificacao);
			if (enderecoCorrespondencia != null) {
				this.setPessoaEnderecoCorrespondencia(enderecoCorrespondencia);
			}
		}
	}

}