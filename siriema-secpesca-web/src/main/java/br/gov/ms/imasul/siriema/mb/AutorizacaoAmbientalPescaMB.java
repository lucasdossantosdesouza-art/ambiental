package br.gov.ms.imasul.siriema.mb;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.annotation.ConsumerResourceBundle;
import br.gov.ms.imasul.siriema.bo.IAutorizacaoAmbientalPescaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.domain.PeriodoModalidadePesca;
import br.gov.ms.imasul.siriema.domain.Sexo;
import br.gov.ms.imasul.siriema.domain.SituacaoAutorizacaoPesca;
import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.AutorizacaoAmbientalPesca;
import br.gov.ms.imasul.siriema.entity.Modalidade;
import br.gov.ms.imasul.siriema.entity.MunicipioAutorizacaoPesca;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import net.sf.jasperreports.engine.JasperPrint;

/**
 * 
 */
@Named
@ConversationScoped
public class AutorizacaoAmbientalPescaMB extends BaseMB<AutorizacaoAmbientalPesca> {

	private static final long serialVersionUID = 1L;

	@Inject
	private ModalidadePeriodoMB modalidadePeriodoMB;

	@Inject
	private PessoaFisicaMB pessoaFisicaMB;

	@EJB
	private IAutorizacaoAmbientalPescaBO autorizacaoAmbientalPescaBO;
	
	@EJB 
	private IPessoaBO pessoaBO;

	private Modalidade modalidade;
	
	private PeriodoModalidadePesca periodoModalidadePesca;

	private List<MunicipioAutorizacaoPesca> listaMunicipioAutorizacaoPescas = new ArrayList<MunicipioAutorizacaoPesca>();

	private MunicipioAutorizacaoPesca municipioAutorizacaoPesca = new MunicipioAutorizacaoPesca();

	private Boolean checkCienteNormativo;

	private Boolean checkCienteIdosoAposentado = false;

	private Boolean editar = false;
	
	private TipoIdentificacaoPessoa tipoPessoa;

	private SituacaoAutorizacaoPesca situacaoAutorizacaoPesca;

	private String codigoSeguranca;

	private String qrCode;

	private static final String PROPERTIES_CONSUMER_FILEPATH = "META-INF/server.properties";

	@Inject
	private SecurityMB security;

	private String numeroDocumentoPessoa = "";
	private final String sim = "Sim";
	private final String nao = "Não";
	private final String todas = "Todas";

	@Override
	public String viewNew() {
		try {
			super.beginConversation();
			this.model = getModelInstance();
			PessoaFisica pessoaLogada = pessoaFisicaMB.getSessionPessoaFisica();
			autorizacaoAmbientalPescaBO.setDatasAutorizacaoAmbientalPesca(this.model);
			this.model.setSituacao(SituacaoAutorizacaoPesca.PENDENTE);
			this.model.setRequerente((Pessoa)pessoaLogada);
			
			if(pessoaLogada.getDataNascimento() != null && pessoaLogada.getSexo() != null){
				
				if(pessoaLogada.getSexo().equals(Sexo.MASCULINO)){
					if(pessoaLogada.getIdade() >= 65) {
						checkCienteIdosoAposentado = true;
					}
				}else{
					if(pessoaLogada.getIdade() >= 60) {
						checkCienteIdosoAposentado = true;
					}
				}
			}else{
				checkCienteIdosoAposentado = false;
			}
			
			return "new?faces-redirect=true";
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return null;
	}

	public boolean isIdoso(){
		try {
			PessoaFisica pessoaLogada = (PessoaFisica) security.getLoggedIn();
			return autorizacaoAmbientalPescaBO.isIdoso(pessoaLogada);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public List<AutorizacaoAmbientalPesca> getListExterno() {
		try {
			if (list == null) {
				list = autorizacaoAmbientalPescaBO.findAllByRequerente(pessoaFisicaMB.getSessionPessoaFisica());
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;
	}

	/**
	 * Método save utilizado para efetuar autorização ambiental externa junto ao
	 * cadastr externo de pessoa fisica
	 */
	@Override
	public String save() {
		try {
			if (!checkCienteNormativo) {
				throw new SGIException("Para solicitar um nova autorização ambiental de pesca é preciso estar ciente das normas.", SGIException.Level.ERROR);
			}

			autorizacaoAmbientalPescaBO.validateEmptyListMunicipioAutorizacaoPesca(this.listaMunicipioAutorizacaoPescas);
			this.model.setAposentadoIdoso(checkCienteIdosoAposentado);

			autorizacaoAmbientalPescaBO.setDatasAutorizacaoAmbientalPesca(this.model);
			model.setSituacao(SituacaoAutorizacaoPesca.PENDENTE);
			model.setRequerente(pessoaFisicaMB.getModel());

			if (pessoaFisicaMB.getModel() != null && pessoaFisicaMB.getModel().getId() == null) {
				pessoaFisicaMB.save();
			}

			autorizacaoAmbientalPescaBO.save(this.model, this.listaMunicipioAutorizacaoPescas, this.checkCienteNormativo);

			return "includessecpesca/cadastro_sucesso?faces-redirect=true";
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage() + " Não foi possível salvar a Autorização Ambiental de Pesca Amadora.");
		}
		return null;
	}

	@Override
	public String refreshDefault() {
		if (security.getProfile().equals(TipoPessoa.FISICA)) {
			endConversation();
			return "defaultexterno?faces-redirect=true";
		} else {
			endConversation();
			return "default?faces-redirect=true";
		}
	}

	@Override
	public String cancel() {
		return this.refreshDefault();
	}

	public String cancelExterno() {
		endConversation();
		return "defaultpesca?faces-redirect=true";
	}

	public String confirmaAutorizacao() {
		try {
			if (!checkCienteNormativo) {
				throw new SGIException("Para solicitar um nova autorização ambiental de pesca é preciso estar ciente das normas", SGIException.Level.ERROR);
			}
			if (checkCienteIdosoAposentado) {
				this.model.setModalidadePeriodo(null);
				this.model.setValorAutorizacao(null);
				this.model.setSituacao(SituacaoAutorizacaoPesca.ATIVA);
			}
			
			validaDataNascimento();

			autorizacaoAmbientalPescaBO.validateEmptyListMunicipioAutorizacaoPesca(this.listaMunicipioAutorizacaoPescas);

			return "confirmautorizacao?faces-redirect=true";
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return null;
	}

	private void validaDataNascimento() {
		if (security.getLoggedIn() instanceof PessoaFisica) {
			PessoaFisica pessoa = (PessoaFisica) security.getLoggedIn();
			if(pessoa.getDataNascimento() == null){
				throw new SGIException("Caro Usuário, foi constatado que os seus Dados Cadastrais estão Incompletos!"
						+ " Você deve realizar a atualização deles antes de Emitir esta Autorização!", Level.ERROR);
			}
		}
		
	}
	public String confirmaSave(Boolean externo) {
		try {
			this.model.setAposentadoIdoso(checkCienteIdosoAposentado);
			if (checkCienteIdosoAposentado) {
				this.model.setSituacao(SituacaoAutorizacaoPesca.ATIVA);
			}
			autorizacaoAmbientalPescaBO.save(this.model, this.listaMunicipioAutorizacaoPescas, this.checkCienteNormativo);
			super.endConversation();
			if (externo) {
				return "defaultexterno?faces-redirect=true";
			} else {
				return "default?faces-redirect=true";
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch (NullPointerException e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Falha nulo ao salvar está nova autorização ambiental de pesca amadora/desportiva.");
		}
		return null;
	}
	
	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(AutorizacaoAmbientalPesca.class, autorizacaoAmbientalPescaBO, filters);
		}
	}

	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			if (model.getSituacao().equals(SituacaoAutorizacaoPesca.PENDENTE)) {
				beginConversation();
				autorizacaoAmbientalPescaBO.setDatasAutorizacaoAmbientalPesca(this.model);
				editar = true;
				this.setListaMunicipioAutorizacaoPescas(autorizacaoAmbientalPescaBO.getMunicipioAutorizacaoPescas(this.model));
				return "edit?faces-redirect=true";
			} else {
				this.facesUtil.addWarningMessage(null, "Somente é possivel editar Autorização Ambiental de Pesca Amadora com situação pendente.");
				return null;
			}
		}
	}

	public String viewDetailAutorizacao(Boolean inside) {
		if (this.model != null && this.model.isPersistent()) {
			this.setListaMunicipioAutorizacaoPescas(autorizacaoAmbientalPescaBO.getMunicipioAutorizacaoPescas(this.model));
			if (inside) {
				return super.viewDetail();
			} else {
				beginConversation();
				return "detailexterno?faces-redirect=true";
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar uma autorização ambiental de pesca na listagem abaixo.");
			return null;
		}
	}

	public void handlePeriodoModalidadePesca() {
		if (this.modalidade != null) {
			modalidadePeriodoMB.setListModalidadePeriodo(modalidadePeriodoMB.getListPeriodoModalidadePesca(modalidade));
		} else {
			facesUtil.addInfoMessage(null, "Modalidade - Preenchimento obrigatório.");
		}
	}

	public void setValorAutorizacao() {
		try {
			this.model.setValorAutorizacao(autorizacaoAmbientalPescaBO.findValorAutorizacaoByModalidadePeriodo(this.model.getModalidadePeriodo()));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void addMunicipioAutorizacaoPesca() {
		validacaoUtil.assertRequired(municipioAutorizacaoPesca.getMunicipio(), "Município - Preenchimento obrigatório.");
		if (!validacaoUtil.isValid())
			return;

		try {
			autorizacaoAmbientalPescaBO.validateAddMunicipioAutorizacaoPesca(municipioAutorizacaoPesca, listaMunicipioAutorizacaoPescas);
			listaMunicipioAutorizacaoPescas.add(municipioAutorizacaoPesca);
			municipioAutorizacaoPesca = new MunicipioAutorizacaoPesca();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void deleteMunicipioAutorizacaoPesca(MunicipioAutorizacaoPesca municipioAutorizacaoPesca) {
		listaMunicipioAutorizacaoPescas.remove(municipioAutorizacaoPesca);
	}

	public void imprimirBoleto() throws IOException {
		try {
			String redirect = "/servlet/xcontroller?XFWEB_FACADE=FacadeImprimirBoleto&XFWEB_OID=" + this.model.getBoleto().getId();
			FacesUtil.getHttpServletResponse().sendRedirect(redirect);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Não foi possível solicitar a impressão da guia de recolhimento. " + e.getMessage());
		}
	}

	public void validaImpressaoBoleto() {
		if (this.model != null && this.model.isPersistent()) {
			if (this.model.getBoleto() == null) {
				this.facesUtil.addWarningMessage(null, "Guia de recolhimento não localizada.");
			} else {
				if (!this.model.getSituacao().equals(SituacaoAutorizacaoPesca.PENDENTE)) {
					this.facesUtil.addWarningMessage(null, "Somente é possivel imprimir ou reimprimir guia de recolhimento com situação pendente.");
				} else if (this.model.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.VENCIDO)) {
					this.facesUtil.addWarningMessage(null, "Não é possível emitir a guia de recolhimento Vencida.");
				}
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar uma autorização ambiental de pesca na listagem abaixo.");
		}
	}

	public void imprimirRelatorioSinteticoAutorizacao() {
		ReportUtil reportUtil = new ReportUtil();
		try {
			Connection conn = reportUtil.getConnection();
			
			JasperPrint print = autorizacaoAmbientalPescaBO.imprimirAutorizacaoAmbientalSintetico(reportUtil.getCaminhoArquivo(), filters, conn);
			reportUtil.viewRelatorio("application/pdf", print);
			
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		}

	}

	public void imprimirAutorizacaoAmbientalPesca() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection();
		try {
			JasperPrint print = autorizacaoAmbientalPescaBO.imprimirAutorizacaoAmbientalPesca(reportUtil.getCaminhoArquivo(), this.model, conn);
			reportUtil.viewRelatorio("application/pdf", print);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		} finally {
			try {
				conn.close();
			} catch (SQLException sqlExceptione) {
				this.facesUtil.addErrorMessage(null, sqlExceptione.getMessage());
			}
		}
	}

	public void validaImpressaoAutorizacaoAmbientalPesca() {
		if (this.model != null && this.model.isPersistent()) {
			if (!this.model.getSituacao().equals(SituacaoAutorizacaoPesca.ATIVA)) {
				this.facesUtil.addWarningMessage(null, "Para a impressão da autorização ambiental de pesca amadora deve possuir situação ativa.");
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar uma autorização ambiental de pesca ativa na listagem abaixo.");
		}
	}

	/**
	 * Método para validar a solicitação de cancelamento de uma Autorização
	 * Ambiental
	 */
	public void validaCancelamentoAutorizacao() {
		if (this.model != null && this.model.isPersistent()) {
			if (!this.model.getSituacao().equals(SituacaoAutorizacaoPesca.PENDENTE) && !this.model.getAposentadoIdoso()) {
				this.facesUtil.addWarningMessage(null, "Não é possível cancelar uma Autorização Ambiental de Pesca já ativa.");
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar uma autorização ambiental de pesca ativa ou pendente na listagem abaixo.");
		}
	}

	/*
	 * Método para cancelar uma Autorização Ambiental e o boleto vinculado a
	 * esta autorização
	 */
	public String cancelarAutoriazacao() {
		if (this.model != null && this.model.isPersistent()) {
			try {
				this.model.setSituacao(SituacaoAutorizacaoPesca.CANCELADA);
				if (this.model.getBoleto() != null && this.model.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.EMITIDO)) {
					this.model.getBoleto().setSituacaoBoleto(SituacaoBoleto.CANCELADO);
				}

				autorizacaoAmbientalPescaBO.save(this.model);
			} catch (SGIException e) {
				this.facesUtil.addMessage(e);
			}
		}
		return super.viewDefaultRedirect();
	}

	public String validacaoAutorizacaoAmbiental() {
		if (codigoSeguranca != null && !codigoSeguranca.equals("")) {
			try {
				beginConversation();
				this.setModel(autorizacaoAmbientalPescaBO.findByCodigoSegurancaSituacao(codigoSeguranca));
				if (this.model != null) {
					imprimirAutorizacaoAmbientalPesca();
				} else {
					this.facesUtil.addErrorMessage(null, "O código informado não pertence a uma Autorização Ambiental de Pesca Amadora válida.");
				}
			} catch (SGIException e) {
				this.facesUtil.addMessage(e);
			}
		} else {
			this.facesUtil.addErrorMessage(null, "Código Segurança - Preenchimento obrigatório.");
		}
		return null;
	}
	
	public void autoCompletePessoa() {
		if (this.getNumeroDocumentoPessoa() != null) {
			Pessoa pessoa = pessoaBO.findByDocumento(this.getNumeroDocumentoPessoa());
			if (pessoa != null) {
				filters.put("requerente", pessoa);
			} else {
				this.facesUtil.addWarningMessage(null, "Nenhuma pessoa encontrada com o número de documento informado.");
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Número do documento não foi informado.");
		}
	}
	
	public Date calcularDataVencimento(AutorizacaoAmbientalPesca autorizacaoAmbientalPesca) {
		Calendar calVencimento = Calendar.getInstance();
		calVencimento.setTime(autorizacaoAmbientalPesca.getDataExpedicao());
		if (autorizacaoAmbientalPesca.getModalidadePeriodo() != null) {
			switch (autorizacaoAmbientalPesca.getModalidadePeriodo().getPeriodoModalidadePesca()) {
			case MENSAL:
				calVencimento.add(Calendar.MONTH, 1);
				break;
			case TRIMESTRAL:
				calVencimento.add(Calendar.MONTH, 3);
				break;
			case ANUAL:
				calVencimento.add(Calendar.YEAR, 1);
				break;
			}
			return calVencimento.getTime();
		}
		return null;
	}

	/**
	 * @return the qrCode
	 */
	public String getQrCode() {
		return qrCode;
	}

	/**
	 * @param qrCode
	 *            the qrCode to set
	 */
	public void setQrCode(String qrCode) {
		this.qrCode = qrCode;
		setModel(autorizacaoAmbientalPescaBO.findByCodigoSegurancaSituacao(qrCode));
		if (model != null && model.isPersistent()) {
			imprimirAutorizacaoAmbientalPesca();
		} else {
			if (qrCode != null && !qrCode.equals("") && model == null) {
				this.facesUtil.addErrorMessage(null, "O código informado não pertence a uma Carteira Amadora Válida.");
			}
		}
	}

	/**
	 * @return the modalidade
	 */
	public Modalidade getModalidade() {
		return modalidade;
	}

	/**
	 * @param modalidade
	 *            the modalidade to set
	 */
	public void setModalidade(Modalidade modalidade) {
		this.modalidade = modalidade;
	}

	/**
	 * @return the periodoModalidadePesca
	 */
	public PeriodoModalidadePesca getPeriodoModalidadePesca() {
		return periodoModalidadePesca;
	}

	/**
	 * @param periodoModalidadePesca
	 *            the periodoModalidadePesca to set
	 */
	public void setPeriodoModalidadePesca(PeriodoModalidadePesca periodoModalidadePesca) {
		this.periodoModalidadePesca = periodoModalidadePesca;
	}

	/**
	 * @return the listaMunicipioAutorizacaoPescas
	 */
	public List<MunicipioAutorizacaoPesca> getListaMunicipioAutorizacaoPescas() {
		return listaMunicipioAutorizacaoPescas;
	}

	/**
	 * @param listaMunicipioAutorizacaoPescas
	 *            the listaMunicipioAutorizacaoPescas to set
	 */
	public void setListaMunicipioAutorizacaoPescas(List<MunicipioAutorizacaoPesca> listaMunicipioAutorizacaoPescas) {
		this.listaMunicipioAutorizacaoPescas = listaMunicipioAutorizacaoPescas;
	}

	/**
	 * @return the municipioAutorizacaoPesca
	 */
	public MunicipioAutorizacaoPesca getMunicipioAutorizacaoPesca() {
		return municipioAutorizacaoPesca;
	}

	/**
	 * @param municipioAutorizacaoPesca
	 *            the municipioAutorizacaoPesca to set
	 */
	public void setMunicipioAutorizacaoPesca(MunicipioAutorizacaoPesca municipioAutorizacaoPesca) {
		this.municipioAutorizacaoPesca = municipioAutorizacaoPesca;
	}

	/**
	 * @return the checkCienteNormativo
	 */
	public Boolean getCheckCienteNormativo() {
		return checkCienteNormativo;
	}

	/**
	 * @param checkCienteNormativo
	 *            the checkCienteNormativo to set
	 */
	public void setCheckCienteNormativo(Boolean checkCienteNormativo) {
		this.checkCienteNormativo = checkCienteNormativo;
	}

	/**
	 * @return the tipoPessoa
	 */
	public TipoIdentificacaoPessoa getTipoPessoa() {
		return tipoPessoa;
	}

	/**
	 * @param tipoPessoa
	 *            the tipoPessoa to set
	 */
	public void setTipoPessoa(TipoIdentificacaoPessoa tipoPessoa) {
		this.tipoPessoa = tipoPessoa;
	}

	/**
	 * @return the situacaoAutorizacaoPesca
	 */
	public SituacaoAutorizacaoPesca getSituacaoAutorizacaoPesca() {
		return situacaoAutorizacaoPesca;
	}

	/**
	 * @param situacaoAutorizacaoPesca
	 *            the situacaoAutorizacaoPesca to set
	 */
	public void setSituacaoAutorizacaoPesca(SituacaoAutorizacaoPesca situacaoAutorizacaoPesca) {
		this.situacaoAutorizacaoPesca = situacaoAutorizacaoPesca;
	}

	/**
	 * @return the codigoSeguranca
	 */
	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	/**
	 * @param codigoSeguranca
	 *            the codigoSeguranca to set
	 */
	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public Boolean getCheckCienteIdosoAposentado() {
		return checkCienteIdosoAposentado;
	}

	public void setCheckCienteIdosoAposentado(Boolean checkCienteIdosoAposentado) {
		this.checkCienteIdosoAposentado = checkCienteIdosoAposentado;
	}

	public String getSim() {
		return sim;
	}

	public String getNao() {
		return nao;
	}

	public String getTodas() {
		return todas;
	}

	public Boolean getEditar() {
		return editar;
	}

	public void setEditar(Boolean editar) {
		this.editar = editar;
	}

	public String getNumeroDocumentoPessoa() {
		return numeroDocumentoPessoa;
	}

	public void setNumeroDocumentoPessoa(String numeroDocumentoPessoa) {
		this.numeroDocumentoPessoa = numeroDocumentoPessoa;
	}
	
	@Override
	public void clearFilters() {
		numeroDocumentoPessoa = "";
		super.clearFilters();
	}

	public void redirectToPortal() throws IOException {
		String serverHost = getValueProperties("urlPortalPescaAmadora");
		ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
		externalContext.redirect(serverHost);
	}

	public String getValueProperties(String name){
		return getProperty(name);
	}

	private String getProperty(String property) {
		try {
			InputStream fileInput = this.getClass().getClassLoader().getResourceAsStream(PROPERTIES_CONSUMER_FILEPATH);
			Properties properties = new Properties();
			properties.load(fileInput);
			return properties.getProperty(property);
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}

}
