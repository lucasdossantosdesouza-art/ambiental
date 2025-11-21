package br.gov.ms.imasul.siriema.mb;

import java.io.IOException;
import java.text.ParseException;
import java.util.*;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.faces.event.ValueChangeEvent;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.exception.FiscalizacaoRelatorioException;
import br.gov.ms.imasul.siriema.util.SecurityCodeFiscalizacaoUtil;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoAutoInfracao;
import br.gov.ms.imasul.siriema.domain.TipoAutoInfracao;
import br.gov.ms.imasul.siriema.domain.UnidadeMonetaria;
import br.gov.ms.imasul.siriema.entity.AutoDigitalizado;
import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.AutoInfracaoBoleto;
import br.gov.ms.imasul.siriema.entity.AutoInfracaoReferencia;
import br.gov.ms.imasul.siriema.entity.AutoTecnico;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.LaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.ReferenciaLegal;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.Util;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.CobrancaWrapper;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.PrimefacesUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class AutoInfracaoMB extends BaseMB<AutoInfracao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EJB
	IAutoInfracaoBO autoInfracaoBO;

	@Inject
	BoletoBO boletoBO;

	@EJB IBoletoEJBBO boletoEJBBO;
	
	@EJB
	ILaudoConstatacaoBO laudoConstatacaoBO;

	@EJB
    IDownloadRelatorioFiscalizacao downloadRelatorioFiscalizacao;

	private UploadedFile autoDigitalizado;

	private Boolean possuiBoletoPago = false;

	private Date dataEmissao;

	private Boleto novoBoleto;

	private String horaEmissao;

	private String numeroSerie;

	private String numeroBoleto;

	private Double totalDevido = 0d;

	private Double totalPago = 0d;
	private double totalReferenciaMulta = 0d;

	private static final String TOTAL_PAGO = "totalPago";

	private static final String TOTAL_DEVIDO = "totalDevido";

	private AutoDigitalizado arquivoSelecionado = null;

	private AutoTecnico tecnicoSelecionado = null;

	private PessoaFisica tecnico;

	private Integer idDetail;

	@Inject
	UploadMB uploadMB;

	@Inject
	SearchPessoaMB searchPessoaMB;

	@Inject
	CentroInformacaoMB centroInformacaoMB;

	@Inject
	MunicipioBO municipioBO;
	
	@Inject SecurityMB security;

	private Pessoa pessoaAutuada;

	private Integer quantidadeParcelas;

	private UnidadeMonetaria unidadeMonetaria;

	private List<AutoInfracaoBoleto> autoInfracaoBoletos = new ArrayList<AutoInfracaoBoleto>();

	private List<AutoInfracaoBoleto> autoInfracaoBoletosSelected = new ArrayList<AutoInfracaoBoleto>();

	private Boleto boleto = new Boleto();

	private double valorTotalPago;

	private CobrancaWrapper cobranca = new CobrancaWrapper();

	/**
	 * Atributos para manipular a DualList de ReferenciaLegal
	 */
	private List<ReferenciaLegal> listReferenciaLegal;
	private AutoInfracaoReferencia autoInfracaoReferencia;
	private AutoInfracaoReferencia autoInfracaoReferenciaCodigo;
	private List<AutoInfracaoReferencia> listAutoInfracaoReferencia;
	private AutoInfracaoReferencia autoInfracaoReferenciaAnterior;
	private List<LaudoConstatacao> listaLaudoConstatacao;
	private Boleto boletoCancelar;

	/**
	 * Atributos para controles da tela
	 */

	@Override
	public String viewNew() {
		super.viewNew();
		beginConversation();
		setListReferenciaLegal(autoInfracaoBO.getIdAndName());
		this.model.setLaudoConstatacao(new LaudoConstatacao());
		this.model.setTipo(TipoAutoInfracao.MULTA);
		this.model.setValorMulta(0.0);
		setAutoInfracaoReferencia(new AutoInfracaoReferencia());
		setListAutoInfracaoReferencia(new ArrayList<AutoInfracaoReferencia>());
		model.setMunicipioLavratura(municipioBO.findByCodigoIBGE(1100205));
		autoInfracaoBoletos = new ArrayList<>();

		return "new?faces-redirect=true";
	}

	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			if (model.getNulo()) {
				this.facesUtil.addWarningMessage(null, "Não é possível editar um Auto de Infração tornado Nulo");
				return null;
			}
			if (!model.getSituacao().getCodigo().equals("CANCELADO")) {
				beginConversation();
				pessoaAutuada = model.getLaudoConstatacao().getFiscalizacao().getPessoaFiscalizada();
				if (this.model.getOrgaoEmissor().getNome().equals("IMASUL"))
					centroInformacaoMB.setCentroInformacao(this.model.getCentroInformacaoEmissor());
				setListReferenciaLegal(autoInfracaoBO.getIdAndName());
				possuiBoletoPago = autoInfracaoBO.checkBoletosPagos(model);
				setListAutoInfracaoReferencia(autoInfracaoBO.getAutoInfracaoReferencias(model));
				setUnidadeMonetaria(this.model.getUnidadeValorMulta());
				this.autoInfracaoReferencia = new AutoInfracaoReferencia();
				setValorTotalPago(model.getValorMulta());

				if (model.getMunicipioLavratura() == null) {
					model.setMunicipioLavratura(municipioBO.findByCodigoIBGE(1100205));
				}

				autoInfracaoBoletos = autoInfracaoBO.getAutoInfracaoBoletos(model);
				ordenarBoletoPorDataVencimento();

				return "edit?faces-redirect=true";
			} else {
				this.facesUtil.addWarningMessage(null, "Auto de Infração Cancelado. Não é possivel editar este Auto.");
				return null;
			}
		}
	}

	public String viewCobranca() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {

			try {
				// Verificar se o AI é do tipo Adivertência e se possui valores
				// maiores que zero para os
				// campos: [Valor Atual da Multa] e [Unidade Monetária]
				autoInfracaoBO.validarAcessoACobranca(model);
			} catch (SGIException e) {
				this.facesUtil.addMessage(e);
				return null;
			}

			beginConversation();
			cobranca.setNumeroParcelas(1);
			List<AutoInfracaoBoleto> autoInfracaoBoletosTemp = autoInfracaoBO.getAutoInfracaoBoletos(model);

			setValoresCobranca();

			carregaDescricaoCobranca(model, getCobranca().getReferenciaLegal());

			removeBoletoDuplicado(autoInfracaoBoletosTemp);

			beginConversation();

			return "cobranca?faces-redirect=true";
		}
	}

	public void removeBoletoDuplicado(List<AutoInfracaoBoleto> autoInfracaoBoletosTemp) {
		if(model.getAutoInfracaoBoletos().size() > 0){
			model.getAutoInfracaoBoletos().removeAll(autoInfracaoBoletosTemp);
			autoInfracaoBoletos.removeAll( autoInfracaoBoletosTemp );
		}

		for (AutoInfracaoBoleto item : autoInfracaoBoletosTemp) {
			if (!model.getAutoInfracaoBoletos().contains( item.getBoleto() )) {
				model.getAutoInfracaoBoletos().add( item );
				autoInfracaoBoletos.add( item );
			}else{
				autoInfracaoBO.deleteAutoInfracaoBoletos(item);
			}
		}
	}

	private void setValoresCobranca() {
		Double valorDevido = getValorTotalDevido();
		cobranca.setPorcentagemDesconto(0.00);
		cobranca.setValorDesconto(0.00);
		if (valorDevido > 0) {
			cobranca.setValorBrutoCobrar(valorDevido);
			cobranca.setValorLiquidoCobrar(valorDevido);

		} else {
			cobranca.setValorBrutoCobrar(0.00);
			cobranca.setValorLiquidoCobrar(0.00);
		}
	}

	public String validateSave() {
		try {
			handleUpload();
			if (this.model.getSituacao() != null
					&& this.model.getSituacao().getCodigo()
							.equals("DADO_CIENCIA")
					&& this.model.getDataCiencia() == null) {
				UIComponent component = FacesUtil.getFacesContext()
						.getViewRoot()
						.findComponent(":principal:tabView:attr_dataCiencia");
				String style = "";
				if (component.getAttributes().get("styleClass") != null) {
					style = (String) component.getAttributes().get("styleClass");
					style = style.replaceAll("ui-state-error", "");
					style = style.replaceAll("  ", " ");
					style = style.trim();
					style = style + " ui-state-error";
					style = style.trim();
					component.getAttributes().put("styleClass", style);
				}
				throw new SGIErrorException("Data da Ciência - Preenchimento obrigatório.");
			}

			if (this.model.getTipo().equals(TipoAutoInfracao.MULTA)) {
				if (!validacaoUtil.assertRequired(this.model.getValorMulta(), "Valor Total de Multa - Preenchimento obrigatório.", "tabView:attr_valorMulta").isValid()) {
					return null;
				}
			}

			if (this.model.getOrgaoEmissor() == null) {
				if (!validacaoUtil.assertRequired(this.model.getOrgaoEmissor(), "Órgão Emissor - Preenchimento obrigatório.", "tabView:attr_orgaoFiscalizador").isValid()) {
					return null;
				}
			}


			if (this.model.getOrgaoEmissor().getNome().equals("IMASUL")) {
				this.model.setCentroInformacaoEmissor(centroInformacaoMB.getCentroInformacao());
			} else {
				this.model.setCentroInformacaoEmissor(null);
			}

			model.setNulo(false);

			if (autoInfracaoBO.verificaModificacaoMulta(model)) {
				if (autoInfracaoBO.checkBoletosEmitidos(model)) {
					PrimefacesUtil.addCallbackParam("confirm", true);
					return null;
				}
			}

			insertAutoInfracaoReferencias(model, listAutoInfracaoReferencia);
			insertAutoInfracaoBoletos(model, autoInfracaoBoletos);

			return save();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}

	private void insertAutoInfracaoReferencias(AutoInfracao model,
											   List<AutoInfracaoReferencia> list) throws SGIException {

		for (AutoInfracaoReferencia item : list) {
			item.setAutoInfracao(model);
			if (!model.getAutoInfracaoReferencias().contains(item)) {
				model.getAutoInfracaoReferencias().add(item);
			}
		}
		if (model.getAutoInfracaoReferencias().isEmpty()) {
			throw new SGIErrorException(
					"É necessário inserir no mínimo um Artigo de Lei Infringido.");
		}
	}

	private void insertAutoInfracaoBoletos(AutoInfracao model,
										   List<AutoInfracaoBoleto> list) throws SGIException {

		for (AutoInfracaoBoleto item : list) {
			item.setAutoInfracao(model);
			if (!model.getAutoInfracaoBoletos().contains(item)) {
				model.getAutoInfracaoBoletos().add(item);
			}
		}
	}

	public String save() {
		try {
			model.setUnidadeValorMulta(this.unidadeMonetaria);
			autoInfracaoBO.save(model, model.getAutoInfracaoBoletos(), unidadeMonetaria);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		}
		return viewDefaultRedirect();
	}

	public UploadedFile getAutoDigitalizado() {
		return autoDigitalizado;
	}

	public void setAutoDigitalizado(UploadedFile autoDigitalizado) {
		this.autoDigitalizado = autoDigitalizado;
	}

	public Boolean getPossuiBoletoPago() {
		return possuiBoletoPago;
	}

	public void setPossuiBoletoPago(Boolean possuiBoletoPago) {
		this.possuiBoletoPago = possuiBoletoPago;
	}

	/**
	 * @return the dataEmissao
	 */
	public Date getDataEmissao() {
		return dataEmissao;
	}

	/**
	 * @param dataEmissao
	 *            the dataEmissao to set
	 */
	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	/**
	 * @return the horaEmissao
	 */
	public String getHoraEmissao() {
		return horaEmissao;
	}

	/**
	 * @param horaEmissao
	 *            the horaEmissao to set
	 */
	public void setHoraEmissao(String horaEmissao) {
		this.horaEmissao = horaEmissao;
	}

	/**
	 * @return the numeroSerie
	 */
	public String getNumeroSerie() {
		return numeroSerie;
	}

	/**
	 * @param numeroSerie
	 *            the numeroSerie to set
	 */
	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	/**
	 * @return the arquivoSelecionado
	 */
	public AutoDigitalizado getArquivoSelecionado() {
		return arquivoSelecionado;
	}

	/**
	 * @param arquivoSelecionado
	 *            the arquivoSelecionado to set
	 */
	public void setArquivoSelecionado(AutoDigitalizado arquivoSelecionado) {
		this.arquivoSelecionado = arquivoSelecionado;
	}

	/**
	 * @return the tecnicoSelecionado
	 */
	public AutoTecnico getTecnicoSelecionado() {
		return tecnicoSelecionado;
	}

	/**
	 * @param tecnicoSelecionado
	 *            the tecnicoSelecionado to set
	 */
	public void setTecnicoSelecionado(AutoTecnico tecnicoSelecionado) {
		this.tecnicoSelecionado = tecnicoSelecionado;
	}

	/**
	 * @return the tecnico
	 */
	public PessoaFisica getTecnico() {
		return tecnico;
	}

	/**
	 * @param tecnico
	 *            the tecnico to set
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}

	public Pessoa getPessoaAutuada() {
		return pessoaAutuada;
	}

	public void setPessoaAutuada(Pessoa pessoaAutuada) {
		this.pessoaAutuada = pessoaAutuada;
	}

	/**
	 * @return the listaLaudoConstatacao
	 */
	public List<LaudoConstatacao> getListaLaudoConstatacao() {
		return listaLaudoConstatacao;
	}

	/**
	 * @param listaLaudoConstatacao
	 *            the listaLaudoConstatacao to set
	 */
	public void setListaLaudoConstatacao(
			List<LaudoConstatacao> listaLaudoConstatacao) {
		this.listaLaudoConstatacao = listaLaudoConstatacao;
	}

	public List<LaudoConstatacao> findListaLaudoConstatacao() {
		if (pessoaAutuada != null) {
			try {
				if (isNovoCadastro()) {
					listaLaudoConstatacao = laudoConstatacaoBO.findAllByPessoaFiscalizadaSituacao(pessoaAutuada);
				} else {
					listaLaudoConstatacao = laudoConstatacaoBO.findAllByPessoaFiscalizada(pessoaAutuada,model.getLaudoConstatacao());
				}
				if (model != null
						&& model.isPersistent()
						&& !listaLaudoConstatacao.contains(this.model
								.getLaudoConstatacao())
						&& model.getLaudoConstatacao()
								.getFiscalizacao()
								.getPessoaFiscalizada()
								.equals(searchPessoaMB
										.getAutoCompleteSelected())) {
					listaLaudoConstatacao.add(this.model.getLaudoConstatacao());
				}
			} catch (SGIException e) {
				facesUtil.addMessage(e);
			}
		}

		return listaLaudoConstatacao;
	}

	public void validarExclusao() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		} else if (model.getSituacao() != null ? !model.getSituacao()
				.getCodigo().equals("LAVRADO") : false) {
			this.facesUtil
					.addWarningMessage(null,
							"Somente podem ser excluídos Autos de Infração com situação Lavrado.");
		}
	}

	@Override
	public String delete() {
		try {
			autoInfracaoBO.delete(model);
			removeAutosDigitalizados(model);
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
			return viewDefault();
		} catch (EJBException e) {
			RollbackException re = (RollbackException) e.getCause();
			if (re != null) {
				this.facesUtil
						.addErrorMessage(
								null,
								"Este registro não pode ser excluído, pois pode estar associado a outro cadastro.");
			} else {
				this.facesUtil.addErrorMessage(null, e.getMessage());
			}
			return viewDefault();
		}

		// Definindo o model como null para que o crudBar desabilite o botão de
		// excluir.
		model = null;
		list = autoInfracaoBO.findAll();

		FacesUtil.getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return "default";
	}

	private void removeAutosDigitalizados(AutoInfracao model) {
		try {
			if (!model.getAutoDigitalizados().isEmpty()) {
				for (AutoDigitalizado item : model.getAutoDigitalizados()) {
					uploadMB.removeFile(item.getArquivo());
				}
			}
		} catch (SGIException e) {
			throw new SGIErrorException("Não foi possível remover autos digitalizados.");
		}
	}

	public void handleSelectTecnico(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			if (!containsAutoTecnicosByTecnico((PessoaFisica) event.getObject())) {
				AutoTecnico autoTecnico = new AutoTecnico();
				autoTecnico.setAutoInfracao(this.getModel());
				autoTecnico.setTecnico((PessoaFisica) event.getObject());
				this.getModel().getAutoTecnicos().add(autoTecnico);
				this.setTecnico(null);
			} else {
				this.facesUtil.addErrorMessage(null,
						"Técnico já associado ao Auto de Infração.");
			}
		} else {
			this.facesUtil.addInfoMessage(null,
					"Não foi possivel associar o técnico.");
		}
	}

	private Boolean containsAutoTecnicosByTecnico(PessoaFisica tecnico) {
		if (this.getModel() != null
				&& this.getModel().getAutoTecnicos() != null) {
			for (AutoTecnico autoTecnico : this.getModel().getAutoTecnicos()) {
				if (autoTecnico.getTecnico().equals(tecnico)) {
					return true;
				}
			}
		}
		return false;
	}

	public void removerTecnicos() {
		try {
			if (tecnicoSelecionado != null
					&& this.getModel().getAutoTecnicos() != null
					&& this.getModel().getAutoTecnicos()
							.contains(tecnicoSelecionado)) {
				autoInfracaoBO.deleteAutoTecnico(this.getModel(),
						tecnicoSelecionado);
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch (Exception e) {
			facesUtil.addErrorMessage(null,
					"Falha inesperada favor informar o administrador do sistema. "
							+ e.getMessage());
		}
	}

	public void cancelar() {
		beginConversation();
		try {
			autoInfracaoBO.cancelar(model);
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}
	}

	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			autoInfracaoBoletos = autoInfracaoBO.getAutoInfracaoBoletos(model);
			calculaValorPago();
			return "detail?faces-redirect=true";
		}
	}

	public String search() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				filters.put("laudoConstatacao.fiscalizacao.pessoaFiscalizada",
						searchPessoaMB.getAutoCompleteSelected());
				filters.put("centroInformacaoEmissor",
						centroInformacaoMB.getCentroInformacao());
				list = autoInfracaoBO.findFiltered(filters);
			} catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
		} else {
			loadList();
		}
		return "default?faces-redirect=true";
	}

	public void clearFilters() {
		if (filters != null) {
			searchPessoaMB.setAutoCompleteSelected(null);
			centroInformacaoMB.setCentroInformacao(null);
			filters.clear();
			filters.put("autoInfracao.nulo", false);
			lazyList = null;
			
		}
	}

	public boolean renderedClearFilters() {
		if (filters.size() > 1) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public String viewFilter() {
		filters.put("autoInfracao.nulo", false);
		return super.viewFilter();
	}

	public void imprimirAutoInfracao() {
		geraESalvaCodSegurancaSeNaoTiver();
		try{
			this.downloadRelatorioFiscalizacao.realizarDownloadRelatorioFiscalizacao(model.getCodigoDeSeguranca(),model.getNumero(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance(), "AUTO INFRAÇÃO");
        }catch (IOException | FiscalizacaoRelatorioException e){
            log.error(e.getMessage(), e);
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Não foi possível realizar o download do Auto de Infração. Caso o erro persista entre em contato com o nosso suporte");
        }
	}

	private void geraESalvaCodSegurancaSeNaoTiver() {
		if(model != null && model.getNumero() != null && model.getCodigoDeSeguranca() == null ) {
            model.setCodigoDeSeguranca(
                    SecurityCodeFiscalizacaoUtil.geraCodigoSeguranca(model.getNumero()));
            autoInfracaoBO.save(model);
        }
	}

	public void enviarEmailAuto(){
		try {
			if(model != null) {
				this.downloadRelatorioFiscalizacao.enviarEmail(this.model.getId(), "Auto");
				facesUtil.addInfoMessage(null, "Email enviado com sucesso");
			}else{
				validarImpressaoAuto();
			}
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao enviar email");
		}
	}

	public void validarCancelar() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		} else if (model.getSituacao().getCodigo().equals("CANCELADO")) {
			this.facesUtil
					.addWarningMessage(
							null,
							"Auto de Infração já Cancelado. Favor selecionar outro item para essa operação.");
		}
	}

	public void uploadArquivos(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			if (this.model != null) {
				if (!validacaoUtil.assertRequired(numeroSerie,
						"Número de Série do Auto - Preenchimento obrigatório")
						.isValid())
					return;

				AutoDigitalizado autoDigitalizado = new AutoDigitalizado();
				autoDigitalizado.setAutoInfracao(this.model);
				autoDigitalizado.setNumeroSerie(numeroSerie);
				autoDigitalizado.setArquivo(uploadMB.doUpload(event));
				model.getAutoDigitalizados().add(autoDigitalizado);
				setNumeroSerie(null);
			}
		}
	}

	public void removeUploadedFile() throws SGIException {
		if (arquivoSelecionado != null
				&& model.getAutoDigitalizados().contains(arquivoSelecionado)) {
			autoInfracaoBO.deleteAutoDigitalizadoArquivo(this.model,
					arquivoSelecionado);
			uploadMB.removeFile(arquivoSelecionado.getArquivo());
		}
	}

	public void validarImpressaoAuto() {
		if (model == null) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		}
	}

	/**
	 * Método para recuperar a lista de técnicos responsaveis pelo auto de
	 * infracao
	 * 
	 * @param autoInfracao
	 * @return List<AutoTecnico>
	 */
	public List<AutoTecnico> getTecnicosResponsaveis(AutoInfracao autoInfracao) {
		try {
			return autoInfracaoBO.findAutoTecnicosByAutoInfracao(autoInfracao);
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		}
	}

	public void dialogUploadView(AutoDigitalizado autoDigitalizado) {
		this.arquivoSelecionado = autoDigitalizado;
		// this.actDocumentoIndex = this.documentos.indexOf(documento);
		// this.documentoSelected = documento;
	}

	public String getValorFormatado() {
		return Util.formatNumber(this.model.getValorMulta());
	}

	@SuppressWarnings("static-access")
	public void addReferenciaLegal() {

		if (!model.getTipo().equals(TipoAutoInfracao.ADVERTENCIA)) {
			if (!validacaoUtil
					.assertRequired(
							autoInfracaoReferencia.getReferenciaLegal(),
							"Referência Legal - Campo obrigatório")
					.assertRequired(getUnidadeMonetaria(),
							"Unidade Monetária - Campo obrigatório")
					.assertRequired(autoInfracaoReferencia.getValorMulta(),
							"Valor Multa (R$) - Preenchimento obrigatório")
					.isValid())
				return;
		}

		try {
			autoInfracaoBO.anyAutoInfracaoReferencia(model.getAutoInfracaoReferencias(), autoInfracaoReferencia);
			autoInfracaoReferencia.setAutoInfracao(this.model);
			this.autoInfracaoReferencia.getAutoInfracao().setUnidadeValorMulta(getUnidadeMonetaria());
			this.autoInfracaoReferencia.getAutoInfracao().setUnidadeValorMulta(unidadeMonetaria.REAL);
			model.getAutoInfracaoReferencias().add(autoInfracaoReferencia);
			calculaMultaAutoInfracaoReferencias();
			this.autoInfracaoReferencia = new AutoInfracaoReferencia();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	private void calculaMultaAutoInfracaoReferencias() {
		totalReferenciaMulta = 0d;
		for (AutoInfracaoReferencia autaoInfracao: model.getAutoInfracaoReferencias()) {
            this.totalReferenciaMulta += autaoInfracao.getValorMulta();
        }
		model.setValorMulta(totalReferenciaMulta);
	}

	public void tornarNulo() {
		try {
			if (model != null) {
				if (!model.getNulo() && autoInfracaoBO.checkBoletosPagos(model)) { // Não
																					// Nulo
					facesUtil
							.addWarningMessage(null,
									"Esse Auto de Infração possui boletos pagos por isso não pode tornar-se Nulo");
					return;
				}
				model = autoInfracaoBO.toggleNulo(model);

				// Recarrega itens da lista
				if (filters.isEmpty()) {
					loadList(); // Sem filtros
				} else {
					search(); // Pesquisa
				}
			} else {
				facesUtil.addWarningMessage(null,
						"Favor selecionar um item para essa operação.");
				return;
			}
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			facesUtil.addErrorMessage(null, e.getMessage());
		}
	}

	public void imprimirBoleto(Boleto boleto) throws IOException {
		try {
			String redirect = "/servlet/xcontroller?XFWEB_FACADE=FacadeImprimirBoletoAutoInfracao&XFWEB_OID="
					+ boleto.getId();
			FacesUtil.getHttpServletResponse().sendRedirect(redirect);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null,
					"Não foi possível solicitar a impressão da guia de recolhimento. "
							+ e.getMessage());
		}
	}

	public void validaBoletoSimples() {
		validacaoUtil.assertRequired(this.boleto.getTipoArrecadacaoBoleto(),
				"Tipo Arrecadação - Preenchimento obrigatório");
		validacaoUtil.assertRequired(this.boleto.getDataVencimento(),
				"Data de Vencimento - Preenchimento obrigatório");
		if (!validacaoUtil.isValid()) {
			return;
		}
	}

	public void validaBoletoParcelado() {
		validacaoUtil.assertRequired(this.getQuantidadeParcelas(),
				"Quantidade de Parcelas - Preenchimento obrigatório");
		validacaoUtil.assertRequired(this.boleto.getDataVencimento(),
				"Data de Vencimento - Preenchimento obrigatório");
		if (!validacaoUtil.isValid()) {
			return;
		}
	}

	public boolean possuiBoletosVencidos() {
		List<AutoInfracaoBoleto> boletosVencidos = new ArrayList<AutoInfracaoBoleto>();
		try {
			boletosVencidos = autoInfracaoBO.findAllBySituacaoBoleto(model,
					EnumSet.of(SituacaoBoleto.VENCIDO), true);
		} catch (SGIException e) {
			log.error(e);
			facesUtil.addMessage(e);
		}
		return !boletosVencidos.isEmpty();
	}

	public String viewBoletoSimples() {
		if (model != null) {
			try {
				autoInfracaoBO.validaEmissaoBoleto(model);
				beginConversation();
				return "boletosimples?faces-redirect=true";
			} catch (SGIException e) {
				log.error(e);
				facesUtil.addMessage(e);
			}
		} else {
			facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		}
		return null;
	}

	public void calculaValorPago() {
		setValorTotalPago(autoInfracaoBO.getValorPago(model));
	}

	public String viewBoletoParcelado() {
		if (model != null) {
			try {
				autoInfracaoBO.validaEmissaoBoleto(model);
				beginConversation();
				return "boletoparcelado?faces-redirect=true";
			} catch (SGIException e) {
				log.error(e);
				facesUtil.addMessage(e);
			}
		} else {
			facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		}
		return null;
	}

	public void deleteReferenciaLegal(
			AutoInfracaoReferencia autoInfracaoReferencia) {
		modificaValorTotal(autoInfracaoReferencia);
		model.getAutoInfracaoReferencias().remove(autoInfracaoReferencia);
	}

	private void modificaValorTotal(
			AutoInfracaoReferencia autoInfracaoReferencia) {
		totalReferenciaMulta = 0d;
		if (isMulta()) {
			if (this.model.getValorMulta() != null && autoInfracaoReferencia.getValorMulta() != null) {
				totalReferenciaMulta = model.getValorMulta() - autoInfracaoReferencia.getValorMulta();
			}
			model.setValorMulta(totalReferenciaMulta);
		}
	}

	private boolean isMulta() {
		if (TipoAutoInfracao.MULTA.equals(this.model.getTipo())) {
			return true;
		}
		return false;
	}

	public void editReferenciaLegal(
			AutoInfracaoReferencia autoInfracaoReferencia) {

		this.autoInfracaoReferencia = new AutoInfracaoReferencia(autoInfracaoReferencia.getReferenciaLegal(),
				autoInfracaoReferencia.getValorMulta());
		setAutoInfracaoReferencia(autoInfracaoReferencia);
	}

	public void addBoleto() {
		if (getNovoBoleto() == null) {
			this.facesUtil.addWarningMessage(null,
					"Nenhum boleto foi selecionado para inserção.");
			return;
		}

		if (this.model.getTipo().equals(TipoAutoInfracao.ADVERTENCIA)
				&& !this.model.isPersistent()) {
			this.facesUtil
					.addWarningMessage(null,
							"Não é permitido Vincular Boletos a um Auto de Infração do tipo Advertência!.");
			return;

		}

		// valida boleto com numeracao repetida em todos os Autos de Infracao
		AutoInfracaoBoleto autoInfracaoBoleto = autoInfracaoBO
				.findByBoleto(getNovoBoleto());
		if (autoInfracaoBoleto != null) {
			this.facesUtil.addErrorMessage(null, "O Boleto "
					+ getNovoBoleto().getId() + " já encontra-se associado ao "
					+ autoInfracaoBoleto.getAutoInfracao().getNumero() + ".");
			return;
		}

		// valida boleto com numeracao repetida na listagem.
		for (AutoInfracaoBoleto autoInfracaoBoletoLista : getAutoInfracaoBoletos()) {
			if (autoInfracaoBoletoLista.getBoleto().equals(getNovoBoleto())) {
				this.facesUtil.addErrorMessage(null,
						"Esse boleto já foi adicionado na listagem.");
				novoBoleto = null;
				numeroBoleto = null;
				getNomePessoa();
				return;
			}
		}

		AutoInfracaoBoleto aib = new AutoInfracaoBoleto();
		aib.setAutoInfracao(this.getModel());
		aib.setBoleto(getNovoBoleto());
		getAutoInfracaoBoletos().add(aib);

		ordenarBoletoPorDataVencimento();
		novoBoleto = null;
		numeroBoleto = null;
		getNomePessoa();
		model.setAutoInfracaoBoletos(getAutoInfracaoBoletos());
		model = autoInfracaoBO.save(model);
		setAutoInfracaoBoletos(model.getAutoInfracaoBoletos());
	}

	public String getNomePessoa() {
		if (novoBoleto == null) {
			return "";
		}
		Pessoa p = novoBoleto.getPessoa();
		if (p != null) {
			if (p instanceof PessoaFisica) {
				PessoaFisica pf = (PessoaFisica) p;
				return novoBoleto.getId() + " - " + pf.getNomePessoa() + " - "
						+ pf.getCpf();
			} else if (p instanceof PessoaJuridica) {
				PessoaJuridica pj = (PessoaJuridica) p;
				return novoBoleto.getId() + " - " + pj.getRazaoSocial() + " - "
						+ pj.getCnpj();
			}
		}
		return novoBoleto.getId() + " - ";
	}

	public void searchBoleto(ValueChangeEvent event) {
		String val = (String) event.getNewValue();
		Integer id = new Integer(val);
		Boleto boleto = boletoBO.findById(Boleto.class, id);
		if (boleto != null) {
			this.setNovoBoleto(boleto);
		} else {
			novoBoleto = null;
			getNomePessoa();
			this.facesUtil.addWarningMessage(null,
					"Nenhum boleto foi encontrado.");
		}
		if (val.equals("")) {
			this.facesUtil.addWarningMessage(null,
					"Número do boleto não foi informado.");
		}
	}

	public Double getTotalBoletos() {
		return new CalculoValoresBoletoBO().getValorTotalBoletos(
				UnidadeMonetaria.REAL, autoInfracaoBoletos);
	}

    //cancelamento de boleto
    public void cancelarBoletoAutoInfracao(Boleto boleto) {
            if(SituacaoBoleto.EMITIDO.equals(boleto.getSituacaoBoleto()) ||
               SituacaoBoleto.VENCIDO.equals(boleto.getSituacaoBoleto()) ||
               SituacaoBoleto.IMPRESSO.equals(boleto.getSituacaoBoleto())){
                    boletoEJBBO.cancelar(boleto);
                    autoInfracaoBO.atualizaSituacaoPagamentoAutoInfracao(model);
                    
                    //atualiza totais footer
                    getTotalPago();
                    getTotalDevido();
                    getTotalEmitido();

              }else {
                       facesUtil.addWarningMessage(null,"Não é Permitido CANCELAR um boleto com a situação " +  boleto.getSituacaoBoleto());
                    return;
            };
    }
	
	// Total Emitido
	public Double getTotalEmitido() {
		totalDevido = new CalculoValoresBoletoBO()
				.getValorTotalBoletosEmitidos(UnidadeMonetaria.REAL,
						autoInfracaoBoletos);
		return totalDevido;
	}

	// Valor pago
	public Double getTotalPago() {
		totalPago = new CalculoValoresBoletoBO().getValorTotalBoletosPagos(
				UnidadeMonetaria.REAL, autoInfracaoBoletos);
		return totalPago;
	}

	// Total Devido
	public Double getTotalDevido() {
		return new CalculoValoresBoletoBO().getValorTotalBoletosDevidos(
				UnidadeMonetaria.REAL, autoInfracaoBoletos);
	}

	public List<ReferenciaLegal> autoCompleteReferenciaLegalByNome(
			String nomeReferenciaLegal) throws Exception {
		try {
			if (nomeReferenciaLegal.length() > 2) {
				List<ReferenciaLegal> listReferencia = autoInfracaoBO
						.autoCompleteReferenciaLegalByNome(nomeReferenciaLegal);

				if (listReferencia != null && listReferencia.size() > 0) {
					return listReferencia;
				} else {
					this.facesUtil.addInfoMessage(null,
							"Referência Legal não encontrada no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null,
					"Erro ao consultar cadastro de Referencia Legal.");
			return null;
		}
	}

	public List<ReferenciaLegal> autoCompleteReferenciaLegalByCodigo(
			String codigoReferenciaLegal) throws Exception {
		try {
			if (codigoReferenciaLegal.length() > 1) {
				List<ReferenciaLegal> listReferencia = autoInfracaoBO
						.autoCompleteReferenciaLegalByCodigo(codigoReferenciaLegal);

				if (listReferencia != null && listReferencia.size() > 0) {
					return listReferencia;
				} else {
					this.facesUtil.addInfoMessage(null,
							"Referência Legal não encontrada no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null,
					"Erro ao consultar cadastro de Referencia Legal.");
			return null;
		}
	}

	public void handleSelectBoleto(SelectEvent event) {
	}

	public void handleSelectReferenciaLegal(SelectEvent event) {
	}

	public void handleSelectReferenciaLegalCodigo(SelectEvent event) {
		carregaDescricaoCobranca(model, (ReferenciaLegal) event.getObject());
	}

	public void saveReferenciaLegal() {
		if (!validacaoUtil
				.assertRequired(autoInfracaoReferencia.getReferenciaLegal(),
						"Referência Legal - Campo obrigatório")
				.assertRequired(autoInfracaoReferencia.getValorMulta(),
						"Valor Multa (R$) - Preenchimento obrigatório")
				.isValid())
			return;

		try {

			if (model.getAutoInfracaoReferencias().size() == 0) {
				this.model.setValorMulta(this.autoInfracaoReferencia
						.getValorMulta());
			} else {
				totalReferenciaMulta = 0d;
				for (AutoInfracaoReferencia air : model.getAutoInfracaoReferencias()) {
					if (autoInfracaoReferencia.getId().equals(air.getId())) {
						air.setReferenciaLegal(autoInfracaoReferencia.getReferenciaLegal());
						air.setValorMulta(autoInfracaoReferencia.getValorMulta());
					}
				}
				calculaMultaAutoInfracaoReferencias();
			}
			setAutoInfracaoReferencia(new AutoInfracaoReferencia());
		} catch (SGIException ex) {
			log.error(ex.getMessage(), ex);
			this.facesUtil.addErrorMessage("messagesDialog", ex.getMessage());
		}
	}

	public void cancelarModal() {
		autoInfracaoReferencia = new AutoInfracaoReferencia();
	}

	public void recuperaAutoInfracaoBoletosBySPI() {

		// Ao criar um novo auto de infração de tipo ADVERTECNIA não é permitido
		// inserir boletos SPI
		if (!this.model.isPersistent()
				&& this.model.getTipo().equals(TipoAutoInfracao.ADVERTENCIA)) {
			this.facesUtil
					.addWarningMessage(null,
							"Não é permitido Vincular Boletos a um Auto de Infração do tipo Advertência!.");
			return;
		}

		List<AutoInfracaoBoleto> boletos = autoInfracaoBO
				.recuperaAutoInfracaoBoletosBySPI(this.model.getSpi());
				
				
		for (AutoInfracaoBoleto autoInfracaoBoleto : boletos) {
			if(validaBoletoEmOutroAutoInfracao(autoInfracaoBoleto.getBoleto())){
				return;
			}
		}

		// valida para não recuperar boletos repetidos na listagem.
		validaBoletosRepetidos(boletos);

		ordenarBoletoPorDataVencimento();

		if (autoInfracaoBoletos.isEmpty()) {
			this.facesUtil
					.addWarningMessage(null,
							"Não foi encontrado nenhum boleto associado ao SPI informado.");
		} else {
			this.facesUtil
					.addInfoMessage(null,
							"Boletos recuperados com sucesso. Você pode visualiza-los na aba de boletos.");
		}

	}
	
	public boolean validaBoletoEmOutroAutoInfracao(Boleto boleto){
		AutoInfracaoBoleto autoInfracaoBoleto = autoInfracaoBO.findByBoleto(boleto);
 
		if (autoInfracaoBoleto != null) {
			this.facesUtil.addErrorMessage(null, "O Boleto "+ boleto.getId() + " Ja encontra-se associado ao "+ autoInfracaoBoleto.getAutoInfracao().getNumero() + ".");
			return true;
		} 
		
		return false;
	}

	private void validaBoletosRepetidos(List<AutoInfracaoBoleto> boletos) {
		for (AutoInfracaoBoleto autoInfracaoBoleto : boletos) {
			if (ObjectUtil.containsValue(autoInfracaoBoletos, "boleto",
					autoInfracaoBoleto.getBoleto())) {
				autoInfracaoBoletos.add(autoInfracaoBoleto);
			}
		}
	}

	public void converterUFERMStoReais() {

		// Calcular valor total liquido a pagar em reais R$
		if (this.model.getUnidadeValorMulta().equals(UnidadeMonetaria.UFERMS)
				&& cobranca.getValorLiquidoCobrar() != null
				&& cobranca.getValorLiquidoCobrar() != 0) {
			cobranca.setValorLiquidoCobrarEmReais(autoInfracaoBO
					.converterUFERMStoReais(cobranca.getValorLiquidoCobrar()));

		}
	}

	public void processarDescontoHeTotalLiquidoHaPagar() {
		if (cobranca.getValorBrutoCobrar() == null) {
			facesUtil.addWarningMessage(null,
					"Valor Total a Cobrar - Preenchimento obrigatório.");
			return;
		}

		// Dar desconto no valor total a cobrar
		if (cobranca.getPorcentagemDesconto() != null
				&& cobranca.getPorcentagemDesconto() != 0.0) {

			if (cobranca.getPorcentagemDesconto() < 0
					|| cobranca.getPorcentagemDesconto() > 100) {
				facesUtil.addWarningMessage(null,
						"O campo Desconto deve estar entre 0 e 100.");
				return;
			}

			calculaValorLiquidoHaPagarComDesconto();
			calculaDescontoSobreTotalHaCobrar();

		} else {
			cobranca.setValorLiquidoCobrar(cobranca.getValorBrutoCobrar());
			cobranca.setValorDesconto(0.00);
		}
	}

	private void calculaValorLiquidoHaPagarComDesconto() {
		cobranca.setValorLiquidoCobrar(((1 - (cobranca.getPorcentagemDesconto() / 100)) * cobranca
				.getValorBrutoCobrar()));
	}

	private void calculaDescontoSobreTotalHaCobrar() {
		cobranca.setValorDesconto((cobranca.getValorBrutoCobrar() * cobranca
				.getPorcentagemDesconto()) / 100);
	}

	public Date getDataPagamentoBoleto(Boleto boleto) {
		return autoInfracaoBO.getDataPagamentoBoleto(boleto);
	}

	public String getStyleSituacao(SituacaoBoleto situacao) {
		if (situacao == null || !situacao.equals(SituacaoBoleto.VENCIDO)) {
			return "color:black;";
		}
		return "color:red;";

	}

	// Altera a cor do texto do footer em função dos valores retornados
	public String getStyleColorValorFooter(String total) {
		String cor = "color:black;";

		if (total.equals("totalPago") && totalPago > 0) {
			cor = "color:blue;";

		} else if (total.equals("totalDevido") && totalDevido > 0) {
			cor = "color:red;";
		}

		return cor;
	}

	// Altera a cor do texto da Situação de Pagamento do Auto de Infração.
	public String getStyleColorValorDefault(
			SituacaoPagamentoAutoInfracao situacao) {
		String cor = "color:black;";

		if (situacao != null) {
			if (situacao.equals(SituacaoPagamentoAutoInfracao.PAGO)) {
				cor = "color:blue;";
			} else if (situacao
					.equals(SituacaoPagamentoAutoInfracao.INADIMPLENTE)) {
				cor = "color:red;";
			} else if (situacao
					.equals(SituacaoPagamentoAutoInfracao.PARCIALMENTE_PAGO)) {
				cor = "color:green;";
			} else if (situacao.equals(SituacaoPagamentoAutoInfracao.A_COBRAR)) {
				cor = "color:orange;";
			}
		}
		return cor;
	}

	public Double getValorTotalBoletosEmitidos() {
		return new CalculoValoresBoletoBO().getValorTotalBoletosEmitidos(
				autoInfracaoBO.getUnidadeMonetariaByAutoInfracao(model),
				autoInfracaoBoletos);
	}

	public Double getValorTotalBoletosPagos() {
		return new CalculoValoresBoletoBO().getValorTotalBoletosPagos(
				autoInfracaoBO.getUnidadeMonetariaByAutoInfracao(model),
				autoInfracaoBoletos);
	}

	public Double getValorTotalBoletosDevidos() {
		return new CalculoValoresBoletoBO().getValorTotalBoletosDevidos(
				autoInfracaoBO.getUnidadeMonetariaByAutoInfracao(model),
				autoInfracaoBoletos);
	}

	public Double getValorTotalDevido() {
		return new CalculoValoresBoletoBO().getValorTotalDevido(
				autoInfracaoBO.getUnidadeMonetariaByAutoInfracao(model),
				autoInfracaoBoletos, this.model);
	}

	public void removerAutoInfracaoBoleto(AutoInfracaoBoleto autoInfracaoBoleto) {
		this.autoInfracaoBoletos.remove(autoInfracaoBoleto);
		model.setAutoInfracaoBoletos( new ArrayList<AutoInfracaoBoleto>() );
		autoInfracaoBO.deleteAutoInfracaoBoletos(autoInfracaoBoleto);
	}

	public List<ReferenciaLegal> getListReferenciaLegal() {
		return listReferenciaLegal;
	}

	public void setListReferenciaLegal(List<ReferenciaLegal> listReferenciaLegal) {
		this.listReferenciaLegal = listReferenciaLegal;
	}

	public AutoInfracaoReferencia getAutoInfracaoReferencia() {
		return autoInfracaoReferencia;
	}

	public void setAutoInfracaoReferencia(
			AutoInfracaoReferencia autoInfracaoReferencia) {
		this.autoInfracaoReferencia = autoInfracaoReferencia;
	}

	public AutoInfracaoReferencia getAutoInfracaoReferenciaCodigo() {
		return autoInfracaoReferenciaCodigo;
	}

	public void setAutoInfracaoReferenciaCodigo(
			AutoInfracaoReferencia autoInfracaoReferenciaCodigo) {
		this.autoInfracaoReferenciaCodigo = autoInfracaoReferenciaCodigo;
	}

	public List<AutoInfracaoReferencia> getListAutoInfracaoReferencia() {
		return listAutoInfracaoReferencia;
	}

	public void setListAutoInfracaoReferencia(
			List<AutoInfracaoReferencia> listAutoInfracaoReferencia) {
		this.listAutoInfracaoReferencia = listAutoInfracaoReferencia;
	}

	public UnidadeMonetaria getUnidadeMonetaria() {
		return unidadeMonetaria;
	}

	public void setUnidadeMonetaria(UnidadeMonetaria unidadeMonetaria) {
		this.unidadeMonetaria = unidadeMonetaria;
	}

	public void setAutoInfracaoReferenciaAnterior(
			AutoInfracaoReferencia autoInfracaoReferenciaAnterior) {
		this.autoInfracaoReferenciaAnterior = autoInfracaoReferenciaAnterior;
	}

	public Boleto getNovoBoleto() {
		return novoBoleto;
	}

	public void setNovoBoleto(Boleto novoBoleto) {
		this.novoBoleto = novoBoleto;
	}

	public String getNumeroBoleto() {
		return numeroBoleto;
	}

	public void setNumeroBoleto(String numeroBoleto) {
		this.numeroBoleto = numeroBoleto;
	}

	public void limpaBuscaBoleto() {
		this.numeroBoleto = null;
		novoBoleto = null;
		getNomePessoa();
	}

	public String getTotal_pago() {
		return TOTAL_PAGO;
	}

	public String getTotal_devido() {
		return TOTAL_DEVIDO;
	}

	public String getEnderecoFormatado() {
		String enderecoFormatado = new String();

		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getEndereco() != null) {
			enderecoFormatado += model.getLaudoConstatacao().getFiscalizacao()
					.getPessoaFiscalizada().getEndereco();
		}

		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getComplemento() != null) {
			enderecoFormatado += ", "
					+ model.getLaudoConstatacao().getFiscalizacao()
							.getPessoaFiscalizada().getComplemento();
		}

		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getMunicipio() != null) {
			enderecoFormatado += " - "
					+ model.getLaudoConstatacao().getFiscalizacao()
							.getPessoaFiscalizada().getMunicipio().getNome();		
		}
		
		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getEstado() != null) {
			enderecoFormatado += "/" + model.getLaudoConstatacao().getFiscalizacao()
									.getPessoaFiscalizada().getEstado().getUf();
								
		}
		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getCep() != null) {
			enderecoFormatado += ", CEP: "
					+ model.getLaudoConstatacao().getFiscalizacao()
							.getPessoaFiscalizada().getCep();
		}
		
		return enderecoFormatado;
	}

	private Pessoa buscarPessoaFiscalizada() {
		
		return model.getLaudoConstatacao().getFiscalizacao().getPessoaFiscalizada();
	}

	public String getTelefoneEmailFormatado() {
		String telefoneEmailFormatado = new String();

		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getTelefone() != null) {
			telefoneEmailFormatado += model.getLaudoConstatacao()
					.getFiscalizacao().getPessoaFiscalizada().getTelefone();
		}

		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getTelefoneAlternativo1() != null) {
			telefoneEmailFormatado += "/"
					+ model.getLaudoConstatacao().getFiscalizacao()
							.getPessoaFiscalizada().getTelefoneAlternativo1();
		}

		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getTelefoneAlternativo2() != null) {
			telefoneEmailFormatado += "/"
					+ model.getLaudoConstatacao().getFiscalizacao()
							.getPessoaFiscalizada().getTelefoneAlternativo2();

		}

		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getEmail() != null) {
			telefoneEmailFormatado += " - "
					+ model.getLaudoConstatacao().getFiscalizacao()
							.getPessoaFiscalizada().getEmail();
		}

		if (model.getLaudoConstatacao().getFiscalizacao()
				.getPessoaFiscalizada().getEmailAlternativo() != null) {
			telefoneEmailFormatado += " / "
					+ model.getLaudoConstatacao().getFiscalizacao()
							.getPessoaFiscalizada().getEmailAlternativo();
		}

		return telefoneEmailFormatado;
	}

	public void emitirCobranca() {
		validacaoUtil
				.assertRequired(cobranca.getValorBrutoCobrar(),
						"Valor Total a Cobrar - Preenchimento obrigatório.")
				.assertRequired(cobranca.getValorBrutoCobrar(),
						"Valor Líquido a Cobrar - Preenchimento obrigatório.")
				.assertRequired(cobranca.getNumeroParcelas(),
						"Numero de Parcelas - Preenchimento obrigatório.")
				.assertRequired(cobranca.getDataVencimento(),
						"Data de Vencimento - Preenchimento obrigatório.")
				.assertRequired(cobranca.getTipoArrecadacaoBoleto(),
						"Tipo Arrecadação - Preenchimento obrigatório.");

		if (cobranca.getValorBrutoCobrar() <= 0.0) {
			validacaoUtil.assertRequired(null,
					"O campo Valor Total a Cobrar deve ser maior que zero.");
		}

		if (cobranca.getValorLiquidoCobrar() <= 0.0) {
			validacaoUtil.assertRequired(null,
					"O campo Valor Líquido a Cobrar deve ser maior que zero.");
		}

		if (cobranca.getNumeroParcelas() <= 0) {
			validacaoUtil.assertRequired(null,
					"O campo Numero de Parcelas deve ser maior que zero.");
		}

		try {
			if (DateUtil.compareDateOnly(cobranca.getDataVencimento(),
					new Date()) < 0) {
				validacaoUtil
						.assertRequired(null,
								"O campo Data de Vencimento deve ser igual ou posterior a data de Hoje.");
			}
		} catch (ParseException e1) {
			facesUtil.addMessage(
					"Erro ao comparar a data de vendicmento com a data atual",
					null);
		}

		if (!validacaoUtil.isValid()) {
			return;
		}

		try {
			Pessoa pessoaLogada = security.getLoggedIn();
			autoInfracaoBO.emitirCobranca(model, cobranca,pessoaLogada);

			this.autoInfracaoBoletos = autoInfracaoBO
					.getAutoInfracaoBoletos(model);
			new SituacaoPagamentoAutoInfracaoBO()
					.chooseSituacaoPagamentoAutoInfracao(model,this.autoInfracaoBoletos);

			autoInfracaoBO.save(model);

			if (cobranca.getNumeroParcelas() > 1) {
				facesUtil.addInfoMessage(null,
						"Boleto parcelado emitido com sucesso.");
			} else {
				facesUtil.addInfoMessage(null, "Boleto emitido com sucesso.");
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public List<AutoInfracaoBoleto> getAutoInfracaoBoletos() {
		return autoInfracaoBoletos;
	}

	public void setAutoInfracaoBoletos(
			List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		this.autoInfracaoBoletos = autoInfracaoBoletos;
	}

	public Integer getQuantidadeParcelas() {
		return quantidadeParcelas;
	}

	public void setQuantidadeParcelas(Integer quantidadeParcelas) {
		this.quantidadeParcelas = quantidadeParcelas;
	}

	public Boleto getBoleto() {
		return boleto;
	}

	public void setBoleto(Boleto boleto) {
		this.boleto = boleto;
	}

	public double getValorTotalPago() {
		return valorTotalPago;
	}

	public void setValorTotalPago(double valorTotalPago) {
		this.valorTotalPago = valorTotalPago;
	}

	public CobrancaWrapper getCobranca() {
		return cobranca;
	}

	public Double getValorTotalMulta() {
		if (this.model != null && this.model.getValorMultaAtual() != null
				&& this.model.getValorMultaAtual() > 0.00) {
			return this.model.getValorMultaAtual();
		} else
			return this.model.getValorMulta();
	}

	public String formatedUnidade(String unidade) {
		if (unidade.toUpperCase().equals("REAL")) {
			return "R$ ";
		} else {
			return unidade + " ";
		}
	}

	public List<ReferenciaLegal> autoCompleteReferenciaLegalCobrancaByCodigo(
			String codigoReferenciaLegal) throws Exception {
		try {
			if (codigoReferenciaLegal.length() > 1) {
				List<ReferenciaLegal> listReferencia = autoInfracaoBO
						.autoCompleteReferenciaLegalByCodigo(codigoReferenciaLegal);

				if (listReferencia != null && listReferencia.size() > 0) {
					return listReferencia;
				} else {
					this.facesUtil.addInfoMessage(null,
							"Referência Legal não encontrada no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null,
					"Erro ao consultar cadastro de Referencia Legal.");
			return null;
		}
	}

	public void carregaDescricaoCobranca(AutoInfracao model,
			ReferenciaLegal referenciaLegal) {
		String descricao;

		descricao = "* MULTA REFERENTE AO AUTO DE INFRAÇÃO Nº "
				+ model.getNumero() + "\n";
		descricao += "** VALORES EXPRESSO EM REAIS ";
		if (referenciaLegal != null) {
			descricao += referenciaLegal.getNome();
		}

		descricao += "\n*** NÃO RECEBER APÓS O VENCIMENTO";

		cobranca.setDescricao(descricao);

	}

	public void imprimirBoletosSelecionados() {
		try {
			if (autoInfracaoBoletosSelected.isEmpty()) {
				this.facesUtil.addWarningMessage(null,
						"Favor selecionar um boleto para essa operação.");
				return;
			}

			String redirect = "/servlet/xcontroller?XFWEB_FACADE=FacadeImprimirListaBoletos";
			FacesUtil.getHttpSession()
					.setAttribute("listBoletos",new AutoInfracaoBoletoBO()
									.extractListIdsBoletoByListAutoInfracaoBoletos(autoInfracaoBoletosSelected));
			FacesUtil.getHttpServletResponse().sendRedirect(redirect);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null,
					"Não foi possível solicitar a impressão da guia de recolhimento. "
							+ e.getMessage());
		}
	}

	public void setCobranca(CobrancaWrapper cobranca) {
		this.cobranca = cobranca;
	}

	public void calculaValorLiquido() {
		cobranca.setValorLiquidoCobrar(cobranca.getValorBrutoCobrar());
	}

	public void removeDuplicateFilter() {
		boolean removeNulo = false;
		Object value = new Object();
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getKey().toString().equals("nulo")) {
				removeNulo = true;
				value = filter.getValue();
			}
		}
		if (removeNulo) {
			filters.put("autoInfracao.nulo", value);
			filters.remove("nulo");
		}
	}

	public void addFilterCentroInformacao(Object value) {
		filters.put("centroInformacaoEmissor", centroInformacaoMB.getCentroInformacao());
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			filters.put("laudoConstatacao.fiscalizacao.pessoaFiscalizada", searchPessoaMB.getAutoCompleteSelected());
			removeDuplicateFilter();
			lazyList = new FilteredLazyDataModel(AutoInfracao.class, autoInfracaoBO, filters);
		}
	}

	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<AutoInfracao>() {

			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public List<AutoInfracao> load(int startingAt, int maxPerPage,
					String sortField, SortOrder sortOrder,
					Map<String, String> filterss) {
				try {
					datasource = autoInfracaoBO.findAllByNulo(false,
							new DefaultPaging(startingAt, maxPerPage));
					
					if (getRowCount() == 0) {
						setRowCount(autoInfracaoBO.getRowCountFiltered(filters,
								AutoInfracao.class).intValue());
					}
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}

				setPageSize(maxPerPage);


				return datasource;
			}
		};
	}

    public void changeBoletoCancelar(Boleto boletoCancelar) {
        this.boletoCancelar = boletoCancelar;
    }


	public Boleto getBoletoCancelar() {
	        return boletoCancelar;
	}
	
	public void setBoletoCancelar(Boleto boletoCancelar) {
	        this.boletoCancelar = boletoCancelar;
	}
	
	public List<AutoInfracaoBoleto> getAutoInfracaoBoletosSelected() {
		return autoInfracaoBoletosSelected;
	}

	public void setAutoInfracaoBoletosSelected(
			List<AutoInfracaoBoleto> autoInfracaoBoletosSelected) {
		this.autoInfracaoBoletosSelected = autoInfracaoBoletosSelected;
	}

	private void ordenarBoletoPorDataVencimento() {

		Collections.sort(autoInfracaoBoletos,
				new Comparator<AutoInfracaoBoleto>() {

					@Override
					public int compare(AutoInfracaoBoleto o1,
							AutoInfracaoBoleto o2) {
						if (o2.getBoleto().getId()
								.equals(o1.getBoleto().getId()))
							return 0;

						return o2.getBoleto().getId()
								.compareTo(o1.getBoleto().getId());
					}
				});

	}

	public UnidadeMonetaria getUnidadeMonetariaByAutoInfracao() {
		return autoInfracaoBO.getUnidadeMonetariaByAutoInfracao(model);
	}

	public boolean laudoConstatacaoIsLavrado(){
		if(model != null){
			if(model.getSituacao() != null){
				if(model.getSituacao().getNome() != null){
					return model.getSituacao().getNome().equals("Lavrado");
				}
			}
		}
		return false;
	}
	
	public boolean isNovoCadastro(){
		if(model != null){
			if(model.getSituacao() == null){
				return true;
			}
		}
		return false;
	}

	public double getTotalReferenciaMulta() {
		return totalReferenciaMulta;
	}

	public void setTotalReferenciaMulta(double totalReferenciaMulta) {
		this.totalReferenciaMulta = totalReferenciaMulta;
	}

	public Integer getIdDetail() {
		return idDetail;
	}

	public void setIdDetail(Integer idDetail) {
		if(idDetail != null){
			this.idDetail = idDetail;
			this.model = bo.findById(AutoInfracao.class, idDetail);
			viewDetail();
		}
		this.idDetail = idDetail;
	}
}

