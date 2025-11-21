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
import br.gov.ms.imasul.siriema.exception.FiscalizacaoRelatorioException;
import br.gov.ms.imasul.siriema.util.SecurityCodeFiscalizacaoUtil;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.bo.ILaudoConstatacaoBO;
import br.gov.ms.imasul.siriema.bo.ILicencaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.domain.SituacaoLaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.Fiscalizacao;
import br.gov.ms.imasul.siriema.entity.ItemLaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.LaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.LaudoDigitalizado;
import br.gov.ms.imasul.siriema.entity.LaudoTecnico;
import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class LaudoConstatacaoMB extends BaseMB<LaudoConstatacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private SearchPessoaMB searchPessoaMB;
	
	@Inject
	private CentroInformacaoMB centroInformacaoMB;
	
	@Inject
	private UploadMB uploadMB;
	
	@Inject MunicipioBO municipioBO;
	
	@EJB
	private ILaudoConstatacaoBO laudoConstatacaoBO;
	
	@EJB
	private ILicencaBO licencaBO;

	@EJB
	IDownloadRelatorioFiscalizacao downloadRelatorioFiscalizacao;
	
	private Date dataEmissao;
	
	private String horaEmissao;
	
	private UploadedFile laudoDigitalizado;
	
	private Boolean licencaNaoEmitidaSIRIEMA = false;
	
	private String numeroSerie;
	
	private LaudoDigitalizado arquivoSelecionado = null;
	
	private LaudoTecnico tecnicoSelecionado = null;
	
	private PessoaFisica tecnico;
	
	private boolean isPesquisa = false;
	
	private ItemLaudoConstatacao itemLaudoConstatacao = new ItemLaudoConstatacao();
	
	private List<ItemLaudoConstatacao> listaItemLaudoConstatacao = new ArrayList<ItemLaudoConstatacao>();
	
	private Date dataFiscalizacao;
	
	private Date horaFiscalizacao;
	
	private Pessoa pessoaAutuada;
	
	private Integer id;
	
	private String latitude;
	
	private String longitude;
	
	private String mostrarProjecao;
	
	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}
	
	public String getmostrarProjecao() {
		return mostrarProjecao;
	}

	public void setmostrarProjecao(String projecao) {
		this.mostrarProjecao = projecao;
	}

	public void setId(Integer id){
		this.id = id;
		this.model = laudoConstatacaoBO.findById(LaudoConstatacao.class, id);
	}

	public Integer getId(){
		return this.id;
	}
	
	public Pessoa getPessoaAutuada() {
		return pessoaAutuada;
	}

	public void setPessoaAutuada(Pessoa pessoaAutuada) {
		this.pessoaAutuada = pessoaAutuada;
	}
	
	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	@Override
	public String viewNew() {
		String retorno = super.viewNew();
		beginConversation();
		//Instanciando Fiscalização
		this.model.setFiscalizacao(new Fiscalizacao());
		model.setMunicipioLavratura(municipioBO.findByCodigoIBGE(1100205));
		
		return retorno;
	}
	
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			//Carregando Pessoa Fiscalizada
			beginConversation();
			searchPessoaMB.setAutoCompleteSelected(this.model.getFiscalizacao().getPessoaFiscalizada());
			pessoaAutuada = this.model.getFiscalizacao().getPessoaFiscalizada();
			populateCoordenadas();
			setDataHoraRealizacaoLaudo();
			setLicencaNaoEmitidaSIRIEMA(model.getFiscalizacao().getNumeroLicenca() != null);
			centroInformacaoMB.setCentroInformacao(this.getModel().getCentroInformacaoEmissor());
			
			if(model.getMunicipioLavratura() == null){
				model.setMunicipioLavratura(municipioBO.findByCodigoIBGE(1100205));
			}
			
			if (model.getSituacao().equals(SituacaoLaudoConstatacao.LAVRADO)){
				
				setListaItemLaudoConstatacao(laudoConstatacaoBO.getConstatacao(model));
				return "edit?faces-redirect=true";
			}
			else{
				setListaItemLaudoConstatacao(laudoConstatacaoBO.getConstatacao(model));
				return "editsituacao?faces-redirect=true";
			}
		}		
	}
	
	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			setDataHoraRealizacaoLaudo();
			return "detail?faces-redirect=true";
		}
	}
	
	@Override
	public String search() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				if(searchPessoaMB.getAutoCompleteSelected() != null){
					filters.put("fiscalizacao.pessoaFiscalizada", searchPessoaMB.getAutoCompleteSelected());
				}
				
				if (centroInformacaoMB.getCentroInformacao() != null) {
					filters.put("centroInformacaoEmissor", centroInformacaoMB.getCentroInformacao());
				}
				
				list = laudoConstatacaoBO.findFiltered(filters);
				isPesquisa = true;
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		} else {
			list = laudoConstatacaoBO.getOrderedList();
		}
		return "default";
	}
	
	@Override
	public void clearFilters() {
		searchPessoaMB.setAutoCompleteSelected(null);
		centroInformacaoMB.setCentroInformacao(null);
		super.clearFilters();
	}

	@Override
	public List<LaudoConstatacao> getList() {
		try {
			if (list == null) {
				list = laudoConstatacaoBO.getOrderedList();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;		
	}

	/**
	 * @return the lazyList
	 */
	@Override
	public BaseLazyDataModel<LaudoConstatacao> getLazyList() {
		beginConversation();
		if(lazyList == null){
			lazyList = new BaseLazyDataModel<LaudoConstatacao>() {
				private static final long serialVersionUID = 1L;

				@Override
				public List<LaudoConstatacao> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
					List<LaudoConstatacao> listaAn = laudoConstatacaoBO.findAllOrdered(startingAt, maxPerPage, sortOrder.toString(), sortField);
					
					if (getRowCount() == 0) {
						setRowCount(laudoConstatacaoBO.getRowCount(LaudoConstatacao.class).intValue());
					}
					
					setPageSize(maxPerPage);
					
					return listaAn;
				}
			};
		}
		return lazyList;
	}	
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#save(java.lang.Boolean)
	 */
	@Override
	public String save(Boolean endConversation) {
		try {
			if (!validacaoUtil
					.assertRequired(searchPessoaMB.getAutoCompleteSelected(), "Pessoa - Preenchimento obrigatório")
					.isValid())
					return null;
			
			if (this.model.getSituacao() != null && this.model.getSituacao().equals(SituacaoLaudoConstatacao.DADO_CIENCIA)
					&& this.model.getDataCiencia() == null) {
				UIComponent component = FacesUtil.getFacesContext().getViewRoot().findComponent(":principal:tabView:attr_dataciencia");
				String style = "";
				if(component.getAttributes().get("styleClass") != null){
					style = (String)component.getAttributes().get("styleClass");
					style = style.replaceAll("ui-state-error", "");
					style = style.replaceAll("  ", " ");
		        	style = style.trim();
					style = style + " ui-state-error";
					style = style.trim();
					component.getAttributes().put("styleClass", style);
				}
				throw new SGIErrorException("Data da Ciência - Preenchimento obrigatório.");
			}
			
			setCoordenadas();
			
			this.model.getFiscalizacao().setPessoaFiscalizada((Pessoa)searchPessoaMB.getAutoCompleteSelected());
			
			// Define a data e hora da fiscalização
			if(dataFiscalizacao != null && horaFiscalizacao != null){
				Date dataHoraRealizacao = DateUtil.dateTime(dataFiscalizacao, horaFiscalizacao);
				this.model.getFiscalizacao().setDataHoraRealizacao(dataHoraRealizacao);
			}else if(dataFiscalizacao != null) {
				validacaoUtil
				.assertRequired(horaFiscalizacao, "Hora da Fiscalização - Preenchimento obrigatório");
				return null;
			}else if (horaFiscalizacao != null) {
				validacaoUtil
				.assertRequired(dataFiscalizacao, "Data da Fiscalização - Preenchimento obrigatório");
				return null;
			}else {
				this.model.getFiscalizacao().setDataHoraRealizacao(null);
			}

			
			handleUpload();			
			
			if (!licencaNaoEmitidaSIRIEMA) {
				model.getFiscalizacao().setNumeroLicenca(null);
			}
			
			if (this.model.getOrgaoEmissor().getNome().equals("IMASUL")) {
				this.model.setCentroInformacaoEmissor(centroInformacaoMB.getCentroInformacao());
			} else {
				this.model.setCentroInformacaoEmissor(null);
			}
			
			laudoConstatacaoBO.save(model, listaItemLaudoConstatacao);
			if (!getConversation().isTransient() && endConversation) {
				getConversation().end();
			}
			searchPessoaMB.setAutoCompleteSelected(null);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (NullPointerException e) {
			facesUtil.addErrorMessage(null, "Objeto nulo."+e.getMessage());
			return null;
		}
		return viewDefaultRedirect();
	}
	
	@Override
	public String delete() {
		try {
			laudoConstatacaoBO.delete(model);
			removeLaudosDigitalizados(model);
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null,e.getMessage());
			return null;
		} catch (EJBException e) {
			RollbackException re = (RollbackException) e.getCause();
			if (re !=null) {
				this.facesUtil.addErrorMessage(null, "Este registro não pode ser excluído, pois pode estar associado a outro cadastro.");
			} else {
				this.facesUtil.addErrorMessage(null,e.getMessage());
			}
			return null;
		}

		//Definindo o model como null para que o crudBar desabilite o botão de excluir.
		model = null;
		list = laudoConstatacaoBO.getOrderedList();
		
		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return "default";
	}
	
	private void removeLaudosDigitalizados(LaudoConstatacao model) {
		try {
			if (!model.getLaudoDigitalizados().isEmpty() ) {
				for (LaudoDigitalizado item : model.getLaudoDigitalizados()) {
					uploadMB.removeFile(item.getArquivo());
				}
			}
		} catch (SGIException e) {
			throw new SGIErrorException("Não foi possível remover laudos digitalizados.");
		}
	}
	
	public void validaExclusao() {
		if(model != null){
			if (!model.getSituacao().equals(SituacaoLaudoConstatacao.LAVRADO)) {
				this.facesUtil.addWarningMessage(null, "Somente podem ser excluídos Laudos de Constatação com situação Lavrado.");
			}
		}
	}

	public List<LaudoConstatacao> autoCompleteByNumero(String numero) {
		try {
			if (numero.length() > 2) {
				List<LaudoConstatacao> lista = laudoConstatacaoBO.autoCompleteByNumero(numero);

				if (lista != null && lista.size() > 0) {
					return lista;
				} else {
					this.facesUtil.addInfoMessage(null, "Laudo não encontrado no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar cadastro de laudos.");
			return null;
		}
	}
	
	public List<LaudoConstatacao> findAllByPessoaFiscalizada() {
		try {
			List<LaudoConstatacao> listaLaudos = new ArrayList<LaudoConstatacao>();
			if ((Pessoa)searchPessoaMB.getAutoCompleteSelected() != null) {
				listaLaudos = laudoConstatacaoBO.findAllByPessoaFiscalizada((Pessoa)searchPessoaMB.getAutoCompleteSelected());
			}
			return listaLaudos;
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar cadastro de laudos.");
			return null;
		}
	}
	
	public List<LaudoConstatacao> findAllByPessoaFiscalizadaSituacao() {
		try {
			List<LaudoConstatacao> listaLaudos = new ArrayList<LaudoConstatacao>();
			if ((Pessoa)searchPessoaMB.getAutoCompleteSelected() != null) {
				listaLaudos = laudoConstatacaoBO.findAllByPessoaFiscalizadaSituacao((Pessoa)searchPessoaMB.getAutoCompleteSelected());
			}
			return listaLaudos;
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar cadastro de laudos.");
			return null;
		}
	}
	
	public void handleSelectTecnico(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
//			this.getModel().setTecnicoResponsavel((Tecnico) event.getObject());
			if (!containsLaudoTecnicosByTecnico((PessoaFisica) event.getObject())) {
				LaudoTecnico laudoTecnico = new LaudoTecnico();
				laudoTecnico.setLaudoConstatacao(this.getModel());
				laudoTecnico.setTecnico((PessoaFisica) event.getObject());
				this.getModel().getLaudoTecnicos().add(laudoTecnico);
				this.setTecnico(null);
			} else {
				this.facesUtil.addErrorMessage(null, "Técnico já associado ao Laudo de Constatação.");
			}
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar o técnico.");
		}
	}
	
	public void removerTecnicos() {
		try {
			if (tecnicoSelecionado != null && this.getModel().getLaudoTecnicos() != null 
					&& this.getModel().getLaudoTecnicos().contains(tecnicoSelecionado)) {
				laudoConstatacaoBO.deleteLaudoTecnico(this.getModel(), tecnicoSelecionado);
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, "Falha inesperada favor informar o administrador do sistema. "+e.getMessage());
		}
	}
	
	public Boolean containsLaudoTecnicosByTecnico(PessoaFisica tecnico) {
		if (this.getModel() != null && this.getModel().getLaudoTecnicos() != null) {
			for (LaudoTecnico laudoTecnico : this.getModel().getLaudoTecnicos()) {
				if (laudoTecnico.getTecnico().equals(tecnico)) {
					return true;
				}
			}
		}
		return false;
	}
	
	public void uploadArquivos(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
	        event.setPhaseId(PhaseId.INVOKE_APPLICATION);
	        event.queue();
	    } else {
	    	if (this.model != null) {
		    	if(!validacaoUtil.assertRequired(numeroSerie, "Número de Série do Laudo - Preenchimento obrigatório").isValid()) return;
		    	
		    	LaudoDigitalizado laudoDigitalizado = new LaudoDigitalizado();
		    	laudoDigitalizado.setLaudoConstatacao(this.model);
		    	laudoDigitalizado.setNumeroSerie(numeroSerie);
		    	laudoDigitalizado.setArquivo(uploadMB.doUpload(event));
		    	model.getLaudoDigitalizados().add(laudoDigitalizado);
		    	setNumeroSerie(null);
	    	}
	    }
    }

	public void removeUploadedFile() throws SGIException {
		if (arquivoSelecionado != null && model.getLaudoDigitalizados().contains(arquivoSelecionado)) {
			laudoConstatacaoBO.deleteLaudoDigitalizadoArquivo(this.model, arquivoSelecionado);
			uploadMB.removeFile(arquivoSelecionado.getArquivo());
		}
	}	
	
	private void setCoordenadas() {
		//Verificando se existe algum valor preenchido
		if(this.model.getFiscalizacao().getLatGrau() != null || this.model.getFiscalizacao().getLatMin() != null || this.model.getFiscalizacao().getLatSeg() != null ||
				this.model.getFiscalizacao().getLongGrau() != null || this.model.getFiscalizacao().getLongMin() != null || this.model.getFiscalizacao().getLongSeg() != null ||
				this.model.getFiscalizacao().getProjecao() != null){
			validacaoUtil.assertRequired(this.model.getFiscalizacao().getLatGrau(), "Grau da Latitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.model.getFiscalizacao().getLatMin(), "Minuto da Latitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.model.getFiscalizacao().getLatSeg(), "Segundo da Latitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.model.getFiscalizacao().getLongGrau(), "Grau da Longitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.model.getFiscalizacao().getLongMin(), "Minuto da Longitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.model.getFiscalizacao().getLongSeg(), "Segundo da Longitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.model.getFiscalizacao().getProjecao(), "Projeção - Preenchimento obrigatório");
			//Setando latitude e longitude
			model.getFiscalizacao().setLatitude(this.model.getFiscalizacao().getLatGrau() * (-1) + "°" + this.model.getFiscalizacao().getLatMin() + '\'' + this.model.getFiscalizacao().getLatSeg() + '"');
			model.getFiscalizacao().setLongitude(this.model.getFiscalizacao().getLongGrau() * (-1) + "°" + this.model.getFiscalizacao().getLongMin() + '\'' + this.model.getFiscalizacao().getLongSeg() + '"');
		}
	}
	
	private void populateCoordenadas(){
		//Verifica se existe algum valor preenchido
		if(this.model.getFiscalizacao().getLatitude() != null){
			String tempCoordenada = this.model.getFiscalizacao().getLatitude();
			tempCoordenada = tempCoordenada.replaceAll("°", " ");
			tempCoordenada = tempCoordenada.replaceAll("'", " ");
			tempCoordenada = tempCoordenada.replaceAll("\"", " ");
			String temp[] = tempCoordenada.split(" ");
			if(temp != null && temp.length == 3){
				this.model.getFiscalizacao().setLatGrau((Integer) Integer.parseInt(temp[0].toString()) * (-1));
				this.model.getFiscalizacao().setLatMin(Integer.parseInt(temp[1].toString()));
				this.model.getFiscalizacao().setLatSeg(Double.parseDouble(temp[2].toString()));
			}
		}
		if(this.model.getFiscalizacao().getLatitude() != null){
			String tempCoordenada = this.model.getFiscalizacao().getLongitude();
			tempCoordenada = tempCoordenada.replaceAll("°", " ");
			tempCoordenada = tempCoordenada.replaceAll("'", " ");
			tempCoordenada = tempCoordenada.replaceAll("\"", " ");
			String temp[] = tempCoordenada.split(" ");
			if(temp != null && temp.length == 3){
				this.model.getFiscalizacao().setLongGrau((Integer) Integer.parseInt(temp[0].toString()) * (-1));
				this.model.getFiscalizacao().setLongMin(Integer.parseInt(temp[1].toString()));
				this.model.getFiscalizacao().setLongSeg(Double.parseDouble(temp[2].toString()));
			}
		}
		
		mostrarCoordenadas();
	}
	
	public void mostrarCoordenadas(){
		/*verificando se ha valore preenchido*/
		if(this.model.getFiscalizacao().getLatGrau() != null || this.model.getFiscalizacao().getLatMin() != null || this.model.getFiscalizacao().getLatSeg() != null ||
				this.model.getFiscalizacao().getLongGrau() != null || this.model.getFiscalizacao().getLongMin() != null || this.model.getFiscalizacao().getLongSeg() != null ||
				this.model.getFiscalizacao().getProjecao() != null){
			/*setando valore preenchidos no popup*/
			setLatitude("Latitude: " +  this.model.getFiscalizacao().getLatGrau() * (-1) +  "°"  +   this.model.getFiscalizacao().getLatMin() + '\'' + this.model.getFiscalizacao().getLatSeg() +  '"' + "  " ); 
			setLongitude( "Longitude:  " +  this.model.getFiscalizacao().getLongGrau() * (-1) +  "°"  +   this.model.getFiscalizacao().getLongMin() + '\'' + this.model.getFiscalizacao().getLongSeg() +  '"'  + "  ");
			setmostrarProjecao( "Projeção: " +  this.model.getFiscalizacao().getProjecao().getNome());
		}else{
			setLatitude(null);
			setLongitude(null);
			setmostrarProjecao(null);
		}
		
	}
	
	/**
	 * Método para carregar os valores de data e hora separadamente ao editar um Laudo de Constatação
	 */
	public void setDataHoraRealizacaoLaudo() {
		if (model != null && model.getDataHoraEmissao() != null) {
			SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");		
			this.setDataEmissao(model.getDataHoraEmissao());
			this.setHoraEmissao(formatoHora.format(model.getDataHoraEmissao()));
		}
	}
	
	/**
	 * Método para recuperar a lista de técnicos responsaveis pelo laudo de constatacao
	 * @param laudoConstatacao
	 * @return List<LaudoTecnico>
	 */
	public List<LaudoTecnico> getTecnicosResponsaveis(LaudoConstatacao laudoConstatacao) {
		try {
			return laudoConstatacaoBO.findLaudoTecnicosByLaudoConstatacao(laudoConstatacao);
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		}
	}
	
	/**
	 * @return the dataEmissao
	 */
	public Date getDataEmissao() {
		return dataEmissao;
	}

	/**
	 * @param dataEmissao the dataEmissao to set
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
	 * @param horaEmissao the horaEmissao to set
	 */
	public void setHoraEmissao(String horaEmissao) {
		this.horaEmissao = horaEmissao;
	}

	/**
	 * @return the laudoDigitalizado
	 */
	public UploadedFile getLaudoDigitalizado() {
		return laudoDigitalizado;
	}

	/**
	 * @param laudoDigitalizado the laudoDigitalizado to set
	 */
	public void setLaudoDigitalizado(UploadedFile laudoDigitalizado) {
		this.laudoDigitalizado = laudoDigitalizado;
	}
	
	/**
	 * @return the licencaNaoEmitidaSIRIEMA
	 */
	public Boolean getLicencaNaoEmitidaSIRIEMA() {
		return licencaNaoEmitidaSIRIEMA;
	}

	/**
	 * @param licencaNaoEmitidaSIRIEMA the licencaNaoEmitidaSIRIEMA to set
	 */
	public void setLicencaNaoEmitidaSIRIEMA(Boolean licencaNaoEmitidaSIRIEMA) {
		this.licencaNaoEmitidaSIRIEMA = licencaNaoEmitidaSIRIEMA;
	}
	
	/**
	 * @return the numeroSerie
	 */
	public String getNumeroSerie() {
		return numeroSerie;
	}

	/**
	 * @param numeroSerie the numeroSerie to set
	 */
	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	/**
	 * @return the arquivoSelecionado
	 */
	public LaudoDigitalizado getArquivoSelecionado() {
		return arquivoSelecionado;
	}

	/**
	 * @param arquivoSelecionado the arquivoSelecionado to set
	 */
	public void setArquivoSelecionado(LaudoDigitalizado arquivoSelecionado) {
		this.arquivoSelecionado = arquivoSelecionado;
	}

	/**
	 * @return the tecnico
	 */
	public PessoaFisica getTecnico() {
		return tecnico;
	}

	/**
	 * @param tecnico the tecnico to set
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}

	/**
	 * @return the tecnicoSelecionado
	 */
	public LaudoTecnico getTecnicoSelecionado() {
		return tecnicoSelecionado;
	}

	/**
	 * @param tecnicoSelecionado the tecnicoSelecionado to set
	 */
	public void setTecnicoSelecionado(LaudoTecnico tecnicoSelecionado) {
		this.tecnicoSelecionado = tecnicoSelecionado;
	}
	
	/**
	 * @return the isPesquisa
	 */
	public boolean getIsPesquisa() {
		return isPesquisa;
	}

	/**
	 * @param isPesquisa the isPesquisa to set
	 */
	public void setPesquisa(boolean isPesquisa) {
		this.isPesquisa = isPesquisa;
	}
	
	public Date getDataFiscalizacao() {
//		Date d = model.getFiscalizacao().getDataHoraRealizacao();
//		try {
//			return d != null ? DateUtil.get(DateUtil.format(d)) : null;
//		} catch (ParseException e) {
//			facesUtil.addErrorMessage(null, "Erro inesperado ao recuperar o Laudo de Constatação.");
//			log.error("Erro ao formatar a data de realização.", e);
//		}
//		return null;
		return model.getFiscalizacao() != null
				? model.getFiscalizacao().getDataHoraRealizacao()
				: null;
	}

	public void setDataFiscalizacao(Date dataFiscalizacao) {
		this.dataFiscalizacao = dataFiscalizacao;
	}

	public Date getHoraFiscalizacao() {
//		Date d = model.getFiscalizacao().getDataHoraRealizacao();
//		try {
//			return d != null ? DateUtil.get(DateUtil.format(d, DateUtil.DEFAULT_TIME_FORMAT)) : null;
//		} catch (ParseException e) {
//			facesUtil.addErrorMessage(null, "Erro inesperado ao recuperar o Laudo de Constatação.");
//			log.error("Erro ao formatar a data de realização.", e);
//		}
//		return null;
		return model.getFiscalizacao() != null
				? model.getFiscalizacao().getDataHoraRealizacao()
				: null;
	}

	public void setHoraFiscalizacao(Date horaFiscalizacao) {
		this.horaFiscalizacao = horaFiscalizacao;
	}

	public void validarImpressaoLaudo() {
		if (model == null) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
		} 
	}

	public void imprimirLaudoConstatacao() {
		geraESalvaCodSegurancaSeNaoTiver();
		try{
			this.downloadRelatorioFiscalizacao.realizarDownloadRelatorioFiscalizacao(model.getCodigoDeSeguranca(), model.getNumero(), FacesUtil.getHttpServletResponse(), FacesContext.getCurrentInstance(), "LAUDO CONSTATAÇÃO");
        }catch (IOException | FiscalizacaoRelatorioException e){
        	e.printStackTrace();
            log.error(e.getMessage(), e);
            facesUtil.addErrorMessage(null, "Não foi possível realizar o download do Laudo de Constatação. Caso o erro persista entre em contato com o nosso suporte");
        }

	}

	private void geraESalvaCodSegurancaSeNaoTiver() {
		if(model != null && model.getNumero() != null && model.getCodigoDeSeguranca() == null ) {
			model.setCodigoDeSeguranca(
					SecurityCodeFiscalizacaoUtil.geraCodigoSeguranca(model.getNumero()));
			laudoConstatacaoBO.save(model);
		}
	}

	public void enviarEmailLaudo(){
		try {
			if(model != null) {
				this.downloadRelatorioFiscalizacao.enviarEmail(this.model.getId(), "Laudo");
				facesUtil.addInfoMessage(null, "Email enviado com sucesso");
			}else{
				validarImpressaoLaudo();
			}
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao enviar email");
		}
	}
	
	public List<Licenca> listByRequerente(Pessoa req){
		if(req == null){
			return null;
		}
		return licencaBO.findAllByRequerente(req);
	}


	public ItemLaudoConstatacao getItemLaudoConstatacao() {
		return itemLaudoConstatacao;
	}


	public void setItemLaudoConstatacao(ItemLaudoConstatacao itemLaudoConstatacao) {
		this.itemLaudoConstatacao = itemLaudoConstatacao;
	}


	public List<ItemLaudoConstatacao> getListaItemLaudoConstatacao() {
		return listaItemLaudoConstatacao;
	}


	public void setListaItemLaudoConstatacao(
			List<ItemLaudoConstatacao> listaItemLaudoConstatacao) {
		this.listaItemLaudoConstatacao = listaItemLaudoConstatacao;
	}
	
	/**
	 * Método para a adição de Itens de Laudo de Constatação relacionadas à Laudo de Constatação
	 */
	public void addItemLaudoConstatacao() {
		if (!validacaoUtil
			.assertRequired(itemLaudoConstatacao.getDescritivo(), "Constatação - Preenchimento obrigatório")
		.isValid()) return;

		try{
			
			itemLaudoConstatacao.setLaudoConstatacao(this.model);
			itemLaudoConstatacao.setNumero(listaItemLaudoConstatacao.size()+1);

			listaItemLaudoConstatacao.add(itemLaudoConstatacao);
			itemLaudoConstatacao = new ItemLaudoConstatacao();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	/**
	 * Método para a remoção de Notas relacionadas à Notificação Fiscal
	 */
	public void deleteItemLaudoConstatacao(ItemLaudoConstatacao itemLaudoConstatacao) {
//		this.model.getNotas().remove(nota);
		
		if (listaItemLaudoConstatacao.contains(itemLaudoConstatacao)) {
			listaItemLaudoConstatacao.remove(itemLaudoConstatacao);
		}
		int cont=1;
		for (ItemLaudoConstatacao itemLaudoConstatacao2 : listaItemLaudoConstatacao) {
			itemLaudoConstatacao2.setNumero(cont);
			cont++;
		}
	}
	
	/**
	 * Método para a Edição de Notas
	 */
	public void editItemLaudoConstatacao(ItemLaudoConstatacao constatacaoEdit){
		this.itemLaudoConstatacao = constatacaoEdit;
	}
	
	public void novaConstatacao(){
		this.itemLaudoConstatacao = new ItemLaudoConstatacao();
	}
	
	@Override
	public String cancel() {
		searchPessoaMB.setAutoCompleteSelected(null);
		return super.cancel();
	}


	
}