package br.gov.ms.imasul.siriema.mb;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import br.gov.ms.imasul.siriema.bo.IDownloadRelatorioFiscalizacao;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FiscalizacaoRelatorioException;
import br.gov.ms.imasul.siriema.util.SecurityCodeFiscalizacaoUtil;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.bo.INotificacaoFiscalBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.domain.SituacaoNota;
import br.gov.ms.imasul.siriema.domain.SituacaoNotificacao;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class NotificacaoFiscalMB extends BaseMB<NotificacaoFiscal> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Inject
	private SearchPessoaMB searchPessoaMB;

	@Inject
	LaudoConstatacaoMB laudoConstatacaoMB;

	@Inject
	CentroInformacaoMB centroInformacaoMB;

	@Inject
	UploadMB uploadMB;

	@Inject
	MunicipioBO municipioBO;

	@EJB
	IDownloadRelatorioFiscalizacao downloadRelatorioFiscalizacao;

	@EJB
	private INotificacaoFiscalBO notificacaoFiscalBO;

	private Date dataEmissao;

	private String horaEmissao;

	private UploadedFile notificacaoDigitalizada;

	private String numeroSerie;

	private NotificacaoDigitalizada arquivoSelecionado = null;

	private PessoaFisica tecnico;

	private NotificacaoTecnico tecnicoSelecionado = null;

	private Nota nota = new Nota();

	private List<Nota> listaNota = new ArrayList<Nota>();

	private List<LaudoConstatacao> listaLaudoConstatacao;

	private Pessoa pessoaAutuada;
	private Integer id;

	@Override
	public String viewNew() {
		super.viewNew();
		beginConversation();
		setupNew(this.model);
		return "new?faces-redirect=true";
	}

	private void setupNew(NotificacaoFiscal notificacaoFiscal) {
		// new notificação set SituacaoNotificacao LAVRADA
		notificacaoFiscal.setSituacao(SituacaoNotificacao.LAVRADA);
		searchPessoaMB.setAutoCompleteSelected(null);
		model.setMunicipioLavratura(municipioBO.findByCodigoIBGE(1100205));
	}

	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
			return null;
		} else {
			beginConversation();
			searchPessoaMB.setAutoCompleteSelected(this.model
					.getLaudoConstatacao().getFiscalizacao()
					.getPessoaFiscalizada());
			laudoConstatacaoMB.findAllByPessoaFiscalizada();
			if (this.model.getOrgaoEmissor().getNome().equals("IMASUL"))
				centroInformacaoMB.setCentroInformacao(this.model
						.getCentroInformacaoEmissor());

			setListaNota(notificacaoFiscalBO.getNotas(this.model));
			setDataHoraNotificacao();

			if (model.getMunicipioLavratura() == null) {
				model.setMunicipioLavratura(municipioBO
						.findByCodigoIBGE(1100205));
			}

			return "edit?faces-redirect=true";
		}

	}

	@Override
	public String save(Boolean endConversation) {
		try {
			handleUpload();

			if (this.model.getSituacao() != null
					&& this.model.getSituacao().equals(
							SituacaoNotificacao.DADO_CIENCIA)
					&& this.model.getDataCiencia() == null) {
				UIComponent component = FacesUtil.getFacesContext()
						.getViewRoot()
						.findComponent(":principal:tabView:attr_dataciencia");
				String style = "";
				if (component.getAttributes().get("styleClass") != null) {
					style = (String) component.getAttributes()
							.get("styleClass");
					style = style.replaceAll("ui-state-error", "");
					style = style.replaceAll("  ", " ");
					style = style.trim();
					style = style + " ui-state-error";
					style = style.trim();
					component.getAttributes().put("styleClass", style);
				}
				throw new SGIErrorException(
						"Data da Ciência - Preenchimento obrigatório.");
			}

			if (this.model.getOrgaoEmissor().getNome().equals("IMASUL")) {
				this.model.setCentroInformacaoEmissor(centroInformacaoMB
						.getCentroInformacao());
			} else {
				this.model.setCentroInformacaoEmissor(null);
			}

			notificacaoFiscalBO.save(model, listaNota);
			if (!getConversation().isTransient() && endConversation) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}

	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
			return null;
		} else {
			beginConversation();
			setDataHoraNotificacao();
			return "detail?faces-redirect=true";
		}
	}

	@Override
	public String search() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				filters.put("laudoConstatacao.fiscalizacao.pessoaFiscalizada",
						searchPessoaMB.getAutoCompleteSelected());
				filters.put("centroInformacaoEmissor",
						centroInformacaoMB.getCentroInformacao());

				list = notificacaoFiscalBO.findFiltered(filters);
			} catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}

	@Override
	public void clearFilters() {
		searchPessoaMB.setAutoCompleteSelected(null);
		centroInformacaoMB.setCentroInformacao(null);
		super.clearFilters();
	}

	public void handleSelectTecnico(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			if (!containsNotificacaoTecnicosByTecnico((PessoaFisica) event
					.getObject())) {
				NotificacaoTecnico notificacaoTecnico = new NotificacaoTecnico();
				notificacaoTecnico.setNotificacaoFiscal(this.getModel());
				notificacaoTecnico.setTecnico((PessoaFisica) event.getObject());
				this.getModel().getNotificacaoTecnicos()
						.add(notificacaoTecnico);
				this.setTecnico(null);
			} else {
				this.facesUtil.addErrorMessage(null,
						"técnico já associado a Notificação.");
			}
		} else {
			this.facesUtil.addInfoMessage(null,
					"Não foi possivel associar o técnico.");
		}

		// if (event.getObject() != null && event.getObject() instanceof Pessoa)
		// {
		// this.getModel().setTecnicoResponsavel((Tecnico) event.getObject());
		// } else {
		// this.facesUtil.addInfoMessage(null,
		// "Não foi possivel associar o técnico.");
		// }
	}

	private Boolean containsNotificacaoTecnicosByTecnico(PessoaFisica tecnico) {
		if (this.getModel() != null
				&& this.getModel().getNotificacaoTecnicos() != null) {
			for (NotificacaoTecnico notificacaoTecnico : this.getModel()
					.getNotificacaoTecnicos()) {
				if (notificacaoTecnico.getTecnico().equals(tecnico)) {
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public String delete() {
		try {
			notificacaoFiscalBO.delete(model);
			removeNotificacaoDigitalizada(model);
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
			return viewDefault();
		} catch (EJBException e) {
			RollbackException re = (RollbackException) e.getCause();
			if (re != null) {
				this.facesUtil
						.addErrorMessage(
								null,
								"Este registro Não pode ser excluído, pois pode estar associado a outro cadastro.");
			} else {
				this.facesUtil.addErrorMessage(null, e.getMessage());
			}
			return viewDefault();
		}

		// Definindo o model como null para que o crudBar desabilite o botão de
		// excluir.
		model = null;
		list = notificacaoFiscalBO.findAll(NotificacaoFiscal.class,
				"numero DESC");

		FacesUtil.getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return "default";
	}

	public void validarExclusao() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		} else if (!model.getSituacao().equals(SituacaoNotificacao.LAVRADA)) {
			this.facesUtil
					.addWarningMessage(null,
							"Somente podem ser excluídas Notificações com situação Lavrada.");
		}
	}

	/**
	 * Méodo para a adição de Notas relacionadas é Notificação Fiscal
	 */
	public void addNota() {
		if (!validacaoUtil
				.assertRequired(nota.getDescritivo(),
						"Nota - Preenchimento obrigatório")
				.assertRequired(nota.getPrazo(),
						"Prazo (dias) - Preenchimento obrigatório").isValid())
			return;

		try {
			if (nota.getPrazo() <= 0) {
				throw new SGIException(
						"Prazo (dias) - Preenchimento Inválido.", Level.ERROR);
			}

			nota.setNotificacaoFiscal(this.model);
			nota.setNumero(listaNota.size() + 1);
			// Setando uma situacao temporariamente pois o campo é not null
			nota.setSituacao(SituacaoNota.LAVRADO);
			// this.model.getNotas().add(nota);
			listaNota.add(nota);
			nota = new Nota();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	/**
	 * Méodo para a remoção de Notas relacionadas é Notificação Fiscal
	 */
	public void deleteNota(Nota nota) {
		// this.model.getNotas().remove(nota);

		if (listaNota.contains(nota)) {
			listaNota.remove(nota);
		}
		int cont = 1;
		for (Nota nota2 : listaNota) {
			nota2.setNumero(cont);
			cont++;
		}
	}

	/**
	 * Méodo para a Edição de Notas
	 */
	public void editNota(Nota notaEdit) {
		this.nota = notaEdit;
	}

	public void novaNota() {
		if (nota.getSituacao() != null
				&& (!nota.getSituacao().equals(SituacaoNota.CUMPRIDO) && !nota
						.getSituacao().equals(
								SituacaoNota.PARCIALMENTE_CUMPRIDO))) {
			nota.setCumprimento(null);
		}
		this.nota = new Nota();
	}

	/**
	 * Méodo para carregar os valores de data e hora separadamente ao editar
	 * uma Notificação Fiscal
	 */
	public void setDataHoraNotificacao() {
		if (model != null && model.getDataHoraEmissao() != null) {
			SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");
			this.setDataEmissao(model.getDataHoraEmissao());
			this.setHoraEmissao(formatoHora.format(model.getDataHoraEmissao()));
		}
	}

	public void removerTecnicos() {
		try {
			if (tecnicoSelecionado != null
					&& this.getModel().getNotificacaoTecnicos() != null
					&& this.getModel().getNotificacaoTecnicos()
							.contains(tecnicoSelecionado)) {
				notificacaoFiscalBO.deleteNotificacaoTecnico(this.getModel(),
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

	public void uploadArquivos(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			if (this.model != null) {
				if (!validacaoUtil
						.assertRequired(numeroSerie,
								"Número de Série da Notificação - Preenchimento obrigatório")
						.isValid())
					return;

				NotificacaoDigitalizada notificacaoDigitalizada = new NotificacaoDigitalizada();
				notificacaoDigitalizada.setNotificacaoFiscal(this.model);
				notificacaoDigitalizada.setNumeroSerie(numeroSerie);
				notificacaoDigitalizada.setArquivo(uploadMB.doUpload(event));
				model.getNotificacaoDigitalizadas()
						.add(notificacaoDigitalizada);
				setNumeroSerie(null);
			}
		}
	}

	public void removeUploadedFile() throws SGIException {
		if (arquivoSelecionado != null
				&& model.getNotificacaoDigitalizadas().contains(
						arquivoSelecionado)) {
			notificacaoFiscalBO.deleteNotificacaoDigitalizadaArquivo(
					this.model, arquivoSelecionado);
			uploadMB.removeFile(arquivoSelecionado.getArquivo());
		}
	}

	private void removeNotificacaoDigitalizada(NotificacaoFiscal model) {
		try {
			if (!model.getNotificacaoDigitalizadas().isEmpty()) {
				for (NotificacaoDigitalizada item : model
						.getNotificacaoDigitalizadas()) {
					uploadMB.removeFile(item.getArquivo());
				}
			}
		} catch (SGIException e) {
			throw new SGIErrorException("Não foi possível remover autos digitalizados.");
		}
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
	 * @return the notificacaoDigitalizada
	 */
	public UploadedFile getNotificacaoDigitalizada() {
		return notificacaoDigitalizada;
	}

	/**
	 * @param notificacaoDigitalizada
	 *            the notificacaoDigitalizada to set
	 */
	public void setNotificacaoDigitalizada(UploadedFile notificacaoDigitalizada) {
		this.notificacaoDigitalizada = notificacaoDigitalizada;
	}

	/**
	 * @return the nota
	 */
	public Nota getNota() {
		return nota;
	}

	/**
	 * @param nota
	 *            the nota to set
	 */
	public void setNota(Nota nota) {
		this.nota = nota;
	}

	/**
	 * @return the listaLaudoConstatacao
	 */
	public List<LaudoConstatacao> getListaLaudoConstatacao() {
		return listaLaudoConstatacao;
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

	public List<LaudoConstatacao> findListaLaudoConstatacao() {
		if (searchPessoaMB.getAutoCompleteSelected() != null) {
			try {
				listaLaudoConstatacao = laudoConstatacaoMB
						.findAllByPessoaFiscalizadaSituacao();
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

	/**
	 * Méodo para recuperar a lista de técnicos responsaveis pelo auto de
	 * infracao
	 * 
	 * @param notificacaoFiscal
	 * @return List<AutoTecnico>
	 */
	public List<NotificacaoTecnico> getTecnicosResponsaveis(
			NotificacaoFiscal notificacaoFiscal) {
		try {
			return notificacaoFiscalBO
					.findNotificacaoTecnicosByNotificacaoFiscal(notificacaoFiscal);
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		}
	}

	/**
	 * @param listaLaudoConstatacao
	 *            the listaLaudoConstatacao to set
	 */
	public void setListaLaudoConstatacao(
			List<LaudoConstatacao> listaLaudoConstatacao) {
		this.listaLaudoConstatacao = listaLaudoConstatacao;
	}

	/**
	 * @return the arquivoSelecionado
	 */
	public NotificacaoDigitalizada getArquivoSelecionado() {
		return arquivoSelecionado;
	}

	/**
	 * @param arquivoSelecionado
	 *            the arquivoSelecionado to set
	 */
	public void setArquivoSelecionado(NotificacaoDigitalizada arquivoSelecionado) {
		this.arquivoSelecionado = arquivoSelecionado;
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

	/**
	 * @return the tecnicoSelecionado
	 */
	public NotificacaoTecnico getTecnicoSelecionado() {
		return tecnicoSelecionado;
	}

	/**
	 * @param tecnicoSelecionado
	 *            the tecnicoSelecionado to set
	 */
	public void setTecnicoSelecionado(NotificacaoTecnico tecnicoSelecionado) {
		this.tecnicoSelecionado = tecnicoSelecionado;
	}

	/**
	 * @return the listaNota
	 */
	public List<Nota> getListaNota() {
		return listaNota;
	}

	/**
	 * @param listaNota
	 *            the listaNota to set
	 */
	public void setListaNota(List<Nota> listaNota) {
		this.listaNota = listaNota;
	}

	public void validarImpressaoNotificacao() {
		if (model == null) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		}
	}


	public void setId(Integer id){
		this.id = id;
		this.model = notificacaoFiscalBO.findById(NotificacaoFiscal.class, id);
	}

	public Integer getId(){
		return this.id;
	}

	public void imprimirNotificacao() {
		geraESalvaCodSegurancaSeNaoTiver();
		try{
			this.downloadRelatorioFiscalizacao.realizarDownloadRelatorioFiscalizacao(model.getCodigoDeSeguranca(), model.getNumero(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance(), "NOTIFICação");
        }catch (IOException | FiscalizacaoRelatorioException e){
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Não foi possível realizar o download da Notificação. Caso o erro persista entre em contato com o nosso suporte");
        }

	}

	private void geraESalvaCodSegurancaSeNaoTiver() {
		if(model != null && model.getNumero() != null && model.getCodigoDeSeguranca() == null ) {
			model.setCodigoDeSeguranca(
					SecurityCodeFiscalizacaoUtil.geraCodigoSeguranca(model.getNumero()));
			notificacaoFiscalBO.save(model);
		}
	}

	public void enviarEmailNotificacao(){
		try {
			if(model != null) {
				this.downloadRelatorioFiscalizacao.enviarEmail(this.model.getId(), "Notificacao");
				facesUtil.addInfoMessage(null, "Email enviado com sucesso");
			}else{
				validarImpressaoNotificacao();
			}
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao enviar email");
		}
	}

	public void addFilterCentroInformacao(Object value) {
		filters.put("centroInformacaoEmissor",
				centroInformacaoMB.getCentroInformacao());
	}

	public Pessoa getPessoaAutuada() {
		return pessoaAutuada;
	}

	public void setPessoaAutuada(Pessoa pessoaAutuada) {
		this.pessoaAutuada = pessoaAutuada;
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(NotificacaoFiscal.class,
					notificacaoFiscalBO, filters);
		}
	}

	/**
	 * @return the lazyList
	 */
	@Override
	public BaseLazyDataModel<NotificacaoFiscal> getLazyList() {
		beginConversation();
		if (lazyList == null) {
			lazyList = new BaseLazyDataModel<NotificacaoFiscal>() {
				private static final long serialVersionUID = 1L;

				@Override
				public List<NotificacaoFiscal> load(int startingAt,
						int maxPerPage, String sortField, SortOrder sortOrder,
						Map<String, String> filters) {
					List<NotificacaoFiscal> listaAn = notificacaoFiscalBO
							.findAll(NotificacaoFiscal.class, startingAt,
									maxPerPage, sortOrder.toString(), sortField);

					if (getRowCount() == 0) {
						setRowCount(notificacaoFiscalBO.getRowCount(
								NotificacaoFiscal.class).intValue());
					}

					setPageSize(maxPerPage);

					return listaAn;
				}
			};
		}
		return lazyList;
	}

	// @Override
	// public void loadLazyList() throws Exception {
	// lazyList = new BaseLazyDataModel<NotificacaoFiscal>() {
	//
	// /**
	// *
	// */
	// private static final long serialVersionUID = 1L;
	//
	// @Override
	// public List<NotificacaoFiscal> load(int startingAt, int maxPerPage,
	// String sortField, SortOrder sortOrder, Map<String, String> filterss) {
	// try {
	// datasource = notificacaoFiscalBO.findAll(NotificacaoFiscal.class,
	// startingAt, maxPerPage, getSortOrder(sortOrder), sortField);
	// if (getRowCount() == 0) {
	// setRowCount(notificacaoFiscalBO.getRowCountFiltered(filters,
	// NotificacaoFiscal.class).intValue());
	// }
	// } catch (ClassNotFoundException e) {
	// e.printStackTrace();
	// }
	//
	// setPageSize(maxPerPage);
	//
	// return datasource;
	// }
	// };
	// }

}