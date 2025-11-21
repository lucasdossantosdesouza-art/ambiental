package br.gov.ms.imasul.siriema.mb;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import javax.swing.text.MaskFormatter;

import br.gov.ms.imasul.siriema.bo.IPessoaEnderecoCorrespondenciaBO;
import br.gov.ms.imasul.siriema.entity.*;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import br.gov.ms.imasul.siriema.bo.IPessoaAlteracaoCadastralBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaJuridicaBO;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoRelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaAlteracaoCadastral;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.PessoaRamoAtividade;
import br.gov.ms.imasul.siriema.entity.RelacaoPessoa;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import org.primefaces.event.TabChangeEvent;

@Named
@ConversationScoped
public class PessoaJuridicaMB extends BaseMB<PessoaJuridica> {

	private static final long serialVersionUID = 1L;

	@Inject
	private SecurityMB securityMB;

	@EJB
	private IPessoaJuridicaBO pessoaJuridicaBO;

	@EJB
	private IPessoaBO pessoaBO;

	@EJB
	IPessoaAlteracaoCadastralBO pessoaAlteracaoCadastralBO;

	@EJB
	IPessoaEnderecoCorrespondenciaBO enderecoCorrespondenciaBO;

	private PessoaEnderecoCorrespondencia pessoaEnderecoCorrespondencia;

	private TipoIdentificacaoPessoa tipoIdentificacaoPessoa;

	private PessoaRamoAtividade pessoaRamoAtividade = new PessoaRamoAtividade();

	private List<PessoaRamoAtividade> ramoAtividades = new ArrayList<PessoaRamoAtividade>();

	private List<RelacaoPessoa> representantes = new ArrayList<RelacaoPessoa>();

	private List<Pessoa> antigosRepresentantes = new ArrayList<Pessoa>();

	private RelacaoPessoa relacaoPessoa = new RelacaoPessoa(TipoRelacaoPessoa.REPRESENTANTE_LEGAL);

	//Variável que indica se vem da tela de cadastro externo
	private boolean isNewExterno = false;

	private boolean isEditExterno = false;

	@Inject
	private RamoAtividadeMB ramoAtividadeMB;

	@Inject
	private SearchPessoaMB searchPessoaMB;

	public PessoaJuridicaMB() {
		orderListBy = "razaoSocial";
	}

	private Integer id=0;

	private String abaAtual = "default";

	public void setId(Integer id){
		this.id = id;
		this.model = pessoaJuridicaBO.findById(PessoaJuridica.class, id);
		if(model != null && model.isPersistent()){
			setupModel();
		}
	}

	public Integer getId(){
		return this.id;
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

	public PessoaEnderecoCorrespondencia getPessoaEnderecoCorrespondencia() {
		return pessoaEnderecoCorrespondencia;
	}

	/**
	 * Método recupera a pessoa fisica logada na sessão.
	 * @return PessoaFisica
	 */
	public PessoaJuridica getSessionPessoaJuridica() {
		try {
			Integer id = (Integer) FacesUtil.getHttpSession().getAttribute("FLORESTAL.pkPESSOA");
			return getSessionPessoaJuridica(id);
		} catch (Exception e) {
			log.info("Erro MB pessoa jurídica: "+e.getMessage());
		}
		return null;
	}

	/**
	 * Método recupera a pessoa jurídica logada na sessão.
	 * @return PessoaFisica
	 */
	public PessoaJuridica getSessionPessoaJuridica(Integer pkPessoa) {
		try {
			if (pkPessoa != null) {
				PessoaJuridica pessoaJuridica = (PessoaJuridica) pessoaJuridicaBO.findById(PessoaJuridica.class, pkPessoa);

				return pessoaJuridica;
			} else {
				return null;
			}
		} catch (Exception e) {
			log.info("Erro ao recuperar pessoa juridica da sessão "+e.getMessage());
		}
		return null;
	}

	/**
	 * Método para recuperar pessoa jurídica através do cnpj
	 * @param numeroIdentificacao
	 * @return List<Pessoa>
	 */
	public List<PessoaJuridica> autoComplete(String numeroIdentificacao) {
		try {
			String numero = numeroIdentificacao.trim().replace("_", "").replace(".", "").replace("/","").replace(" ", "").replace("-","");

			if (numero.length() > 13) {
				List<PessoaJuridica> listPessoaJuridica = pessoaJuridicaBO.autoComplete(numeroIdentificacao);

				if (listPessoaJuridica != null && listPessoaJuridica.size() > 0) {
					return listPessoaJuridica;
				} else {
					this.facesUtil.addInfoMessage(null, "Pessoa Jurídica não encontrada no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar cadastro de pessoas jurídicas.");
			return null;
		}
	}

	public Boolean isBrasil() {
		if (model.getPais() != null && model.getPais().getNome().equals("BRASIL")) {
			return true;
		}
		return false;

	}

	public String saveExterno() {
		try {
			model = pessoaJuridicaBO.save(model, ramoAtividades, representantes, antigosRepresentantes);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao salvar dados.");
			return null;
		}
		FacesContext.getCurrentInstance().getExternalContext().getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Seu cadastro foi efetuado com sucesso!");
		return "detail?faces-redirect=true";
	}


	@Override
	public String save() throws SGIException {
		try {
			boolean novoCadastro = false;
			if (!model.isPersistent()) {
				novoCadastro = true;
			}

			if(model.getNaturezaJuridica() != null && !model.getNaturezaJuridica().getSigla().equals("DIPU")) {
				model.setPermitirVerCarsCadastrante(null);
			}

			model = pessoaJuridicaBO.save(model, ramoAtividades, representantes, antigosRepresentantes);
			/**
			 * Bloqueio do envio de email sprint 10 em 08/04/2025
			 */
			/* if (novoCadastro) {
				pessoaJuridicaBO.sendMail(this.model);
			}*/
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao salvar dados.");
			return null;
		}
		FacesContext.getCurrentInstance().getExternalContext().getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Seu cadastro foi efetuado com sucesso!");
		return saveRedirect();
	}

	public String saveAdicionarRepresentantes() throws SGIException {
		try {

			model = pessoaJuridicaBO.save(model, representantes, antigosRepresentantes);

		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao salvar dados.");
			return null;
		}

		/* Redireciona para a tela de login após alteração */
		facesUtil.redirectRootPage("Representantes legais incluídos com sucesso. Favor logar novamente.", Level.INFO);
		return null;
	}

	private String saveRedirect(){
		/**
		 * Incluido no lugar de bloque abaixo, retirar a tela de cadastro efetuado com sucesso - sprint 10 - em 08/04/2025
		 */
		/*if(isNewExterno == true){
			endConversation();
			return "detailexterno?faces-redirect=true";
		}else if(isEditExterno == true){
			return "detailexterno?faces-redirect=true";
		}else{
			return viewDefaultRedirect();
		}*/

		/**
		 * Retirado tela de cadastro efetuado com sucesso - sprint 10 - em 08/04/2025
		 */
		if(isNewExterno == true){
			endConversation();
			FacesUtil.getFlash().put("login", model.getUser().getLogin());
			FacesUtil.getFlash().put("senha", model.getUser().getClearTextPassword());
			FacesUtil.getFlash().put("email", model.getUser().getEmail());
			return "cadastro_sucesso?faces-redirect=true";
		}else if(isEditExterno == true){
			return "detailexterno?faces-redirect=true";
		}else{
			return viewDefaultRedirect();
		}


	}

	public void preRenderDetailExterno() {
		try {
			securityMB.check("EXT_ITEM_CAD_PJ",false,"VIEW");
			this.setModel(getSessionPessoaJuridica());
			if (!model.isPersistent()) {
				this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			} else {
				this.beginConversation();
				setupModel();
			}
		} catch(SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public String reenviaSenha(){
		try {
			pessoaJuridicaBO.reenviaSenha(this.model);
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

	@Override
	public String viewNew() {
		this.model = getModelInstance();
		this.beginConversation();
		tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.CNPJ;
		listenerTipoIdentificacaoPessoa();
		return "new?faces-redirect=true";
	}

	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			setupModel();
			this.beginConversation();
			return "edit?faces-redirect=true";
		}
	}

	public String viewEditExterno(){
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			isEditExterno = true;
			setupModel();
			return "edit?faces-redirect=true";
		}
	}

	@Override
	public String viewDetail() {
		if(model != null && model.isPersistent()){
			setupModel();
		}
		return super.viewDetail();
	}

	@SuppressWarnings("unchecked")
	public String viewFilter() {
		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				//Adicionando parâmetro
				if(tipoIdentificacaoPessoa != null){
					filters.put("tipoIdentificacaoPessoa", tipoIdentificacaoPessoa);
				}
				//Realiza a pesquisa
				list = pessoaJuridicaBO.findFiltered((Class<PessoaJuridica>)getModelInstance().getClass(), filters);
				if(FacesUtil.getFacesContext().getMessageList().size() != 0)
					return null;
			}catch (SGIInfoException e) {
				e.printStackTrace();
				this.facesUtil.addInfoMessage(null, e.getMessage());
				return null;
			}catch (Exception e) {
				e.printStackTrace();
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}

	public void listenerTipoIdentificacaoPessoa() {
		if (model.getId() == null) {
			if (tipoIdentificacaoPessoa.equals(TipoIdentificacaoPessoa.CNPJ)) {
				model.setNacionalidade("BRASILEIRA");
			} else {
				model.setNacionalidade(null);
			}
		} else {
			if (model.getCnpj() != null) {
				tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.CNPJ;
			} else {
				tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.IDENTIFICACAO_ESTRANGEIRA;
			}
		}
	}


	public void addPessoaRamoAtividade() {
		//pega o ramo atividade setado pelo componente
		validacaoUtil.assertRequired(ramoAtividadeMB.getRamoAtividade(), "Selecione um Ramo de Atividade.");

		if (!validacaoUtil.isValid()) return;

		pessoaRamoAtividade.setRamoAtividade(ramoAtividadeMB.getRamoAtividade());
		ramoAtividades.add(pessoaRamoAtividade);

		pessoaRamoAtividade = new PessoaRamoAtividade();
		ramoAtividadeMB.setRamoAtividade(null);
	}

	public void addRelacaoPessoa() {
		relacaoPessoa.setRepresentante(searchPessoaMB.getAutoCompleteSelected());

		if (!validacaoUtil
				.assertRequired(relacaoPessoa.getRepresentante(), "Pessoa - Preenchimento obrigatório")
				.assertRequired(relacaoPessoa.getTipoRelacaoPessoa(), "Tipo de Relação - Preenchimento obrigatório")
					.isValid()) {
			return;
		}

		try{
			pessoaJuridicaBO.validateAddRelacaoPessoa(relacaoPessoa, representantes);
			representantes.add(relacaoPessoa);
			relacaoPessoa = new RelacaoPessoa(TipoRelacaoPessoa.REPRESENTANTE_LEGAL);
			searchPessoaMB.setAutoCompleteSelected(null);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	/**
	 * Método para inicialização das variáveis, carregando seus valores a partir do model.
	 */
	private void setupModel(){
		ramoAtividades = pessoaBO.getPessoaRamoAtividades(model);
		representantes = pessoaJuridicaBO.getRelacaoPessoasByTipo(model, EnumSet.of(TipoRelacaoPessoa.REPRESENTANTE_LEGAL));
		listenerTipoIdentificacaoPessoa();
		this.buildEnderecoCorrespondencia();
	}

	private void buildEnderecoCorrespondencia(){
		String numeroIdentificacao = this.model.getNumeroIdentificacao();
		PessoaEnderecoCorrespondencia enderecoCorrespondencia = this.enderecoCorrespondenciaBO
				.findContatoAtivoByNumeroDeIdentificacao(numeroIdentificacao);
		if(enderecoCorrespondencia != null){
			this.setPessoaEnderecoCorrespondencia(enderecoCorrespondencia);
		}
	}

public void imprimirComprovanteAlteracaoRazaoSocial(){

		List<PessoaAlteracaoCadastral> alteracoesCadastrais = listPessoaAlteracaoCadastrais();
		PessoaAlteracaoCadastral pessoaAlteracao = alteracoesCadastrais.get(alteracoesCadastrais.size() - 1);

		if(pessoaAlteracao != null){

			ReportUtil reportUtil = new ReportUtil();
			Connection conn = reportUtil.getConnection();
			try{
				Map<String, Object> params = new HashMap<String, Object>();
				HttpServletRequest request = (HttpServletRequest)FacesContext.getCurrentInstance().getExternalContext().getRequest();
				Integer id = pessoaAlteracaoCadastralBO.findLastId(pessoaAlteracao);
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

	public void deletePessoaRamoAtividade(PessoaRamoAtividade ramoAtividade) {
		ramoAtividades.remove(ramoAtividade);
	}

	public void deleteRelacaoPessoa(RelacaoPessoa relacaoPessoa) {
		representantes.remove(relacaoPessoa);
		if(relacaoPessoa.isPersistent()){
			antigosRepresentantes.add(relacaoPessoa.getRepresentante());
		}
	}

	public List<RelacaoPessoa> getRelacaoPessoas() {
		return representantes;
	}

	public void setRelacaoPessoas(List<RelacaoPessoa> relacaoPessoas) {
		this.representantes = relacaoPessoas;
	}

	public RelacaoPessoa getRelacaoPessoa() {
		return relacaoPessoa;
	}

	public void setRelacaoPessoa(RelacaoPessoa relacaoPessoa) {
		this.relacaoPessoa = relacaoPessoa;
	}

	/**
	 * @return the tipoIdentificacaoPessoa
	 */
	public TipoIdentificacaoPessoa getTipoIdentificacaoPessoa() {
		return tipoIdentificacaoPessoa;
	}

	/**
	 * @param tipoIdentificacaoPessoa the tipoIdentificacaoPessoa to set
	 */
	public void setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa tipoIdentificacaoPessoa) {
		this.tipoIdentificacaoPessoa = tipoIdentificacaoPessoa;
	}

	public PessoaRamoAtividade getPessoaRamoAtividade() {
		return pessoaRamoAtividade;
	}

	public void setPessoaRamoAtividade(PessoaRamoAtividade pessoaRamoAtividade) {
		this.pessoaRamoAtividade = pessoaRamoAtividade;
	}

	private void setPessoaEnderecoCorrespondencia(PessoaEnderecoCorrespondencia pessoaEnderecoCorrespondencia) {
		this.pessoaEnderecoCorrespondencia = pessoaEnderecoCorrespondencia;
	}

	public List<PessoaRamoAtividade> getRamoAtividades() {
		return ramoAtividades;
	}

	public void setRamoAtividades(List<PessoaRamoAtividade> ramoAtividades) {
		this.ramoAtividades = ramoAtividades;
	}

	/**
	 * @return the isEditExterno
	 */
	public boolean getIsEditExterno() {
		return isEditExterno;
	}

	/**
	 * @param isEditExterno the isEditExterno to set
	 */
	public void setIsEditExterno(boolean isEditExterno) {
		this.isEditExterno = isEditExterno;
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

	public String cancelExterno() {
		return "detail?faces-redirect=true";
	}

	public String viewEditNome(){
		return "editNome?faces-redirect=true";
	}

	public List<PessoaAlteracaoCadastral> listPessoaAlteracaoCadastrais(){
		try{
			return pessoaBO.getPessoaAlteracaoCadastrais(model);
		}catch(SGIException e){
			facesUtil.addMessage(e);
			return null;
		}
	}

	public List<PessoaAlteracaoCadastral> listPessoaAlteracaoCadastraisSemUltimo(){
		try{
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

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(PessoaJuridica.class, pessoaJuridicaBO, filters);
		}
	}

	public List<PessoaDocumento> listPessoaDocumento(){
		return pessoaBO.getDocumentosAtuais(model);
	}

	public void viewAddRepresentanteLegal() {
		try {
			if (this.model == null) {
				String login = securityMB.getLogin().getUser().getLogin();
				// Convertemos o login do usuário (só numeros)
				// para o formato do documento CNPJ (formatado)
				// e buscamos o objeto PessoaJuridica no banco
				this.model = pessoaJuridicaBO.findByDocumento(format(
						"##.###.###/####-##", login));
				setupModel();
				this.beginConversation();
			}

		}
		catch(SGIException e){
			facesUtil.addMessage(e);
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

	/**
	 * Método que formata uma String com uma máscara
	 * @param pattern
	 * @param value
	 * @return
	 */
	private static String format(String pattern, Object value) {
		MaskFormatter mask;
		try {
			mask = new MaskFormatter(pattern);
			mask.setValueContainsLiteralCharacters(false);
			return mask.valueToString(value);
		} catch (ParseException e) {
			throw new RuntimeException(e);
		}
	}

	public String validaCampoNumeroIdentificacao() {
		if(temCnpjOuIdentificacaoEstrangeira()){
			facesUtil.addWarningMessage(null, "Já existe um cadastro com o número de identificação " + model.getNumCnpjIdentificacao() + ". Acesse a página de login e utilize a opção "
					+ " \"Esqueci Minha Senha/E-mail\" " + "para recuperar seu acesso.");
		}
		return null;

	}


	private boolean temCnpjOuIdentificacaoEstrangeira() {

		Pessoa numeroIdentificacao = pessoaBO.findByDocumento(model.getNumeroIdentificacao());

		if (numeroIdentificacao != null) {
			return true;
		}

		return false;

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

}