package br.gov.ms.imasul.siriema.mb;

import java.text.SimpleDateFormat;
import java.util.*;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.bo.IAnimalSolturaBO;
import br.gov.ms.imasul.siriema.domain.TipoBemApreendido;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.service.imp.FiscalizacaoServiceImp;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.bo.IAutoInfracaoBO;
import br.gov.ms.imasul.siriema.bo.IBemApreendidoBO;
import br.gov.ms.imasul.siriema.bo.ITermoApreensaoParalisacaoBO;
import br.gov.ms.imasul.siriema.domain.TipoTermo;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class TermoApreensaoParalisacaoMB extends BaseMB<TermoApreensaoParalisacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EJB
	private ITermoApreensaoParalisacaoBO termoApreensaoParalisacaoBO;

	@EJB
	IDownloadRelatorioFiscalizacao downloadRelatorioFiscalizacao;

	@EJB
	private IBemApreendidoBO bemApreendidoBO;

	@EJB
	private IAnimalSolturaBO animalSolturaBO;

	@EJB
	private IAutoInfracaoBO autoInfracaoBO;

	@EJB
	private ILaudoConstatacaoBO laudoConstatacaoBO;

	@Inject
	private MunicipioBO municiopioBO;

	@Inject
	private SearchPessoaMB searchPessoaMB;

	@Inject
	private UnidadeMB unidadeMB;

	@Transient
	private Integer latGrau;
	@Transient
	private Integer latMin;
	@Transient
	private Double latSeg;
	@Transient
	private Integer longGrau;
	@Transient
	private Integer longMin;
	@Transient
	private Double longSeg;

	private String latitude;

	private String longitude;

	private String mostrarProjecao;

	/**
	 * Projeção utilizada juntamente com a Latitude e Longitude do local da Fiscalização.
	 */
	@JoinColumn(name = "projecao_id")
	@ManyToOne(targetEntity = Projecao.class)
	private Projecao projecao;

	/**
	 *
	 */
	public Projecao getProjecao() {
		return this.projecao;
	}

	/**
	 *
	 */
	public void setProjecao(Projecao projecao) {
		this.projecao = projecao;
	}

	private FiscalizacaoServiceImp fiscalizacaoService = new FiscalizacaoServiceImp();
	
	private BemApreendido bemApreendido = new BemApreendido();
	private List<BemApreendido> bensApreendidos = new ArrayList<BemApreendido>();

	private AnimalSoltura animalSoltura = new AnimalSoltura();

	private Date dataEmissao;
	
	private String horaEmissao;
	
	private UploadedFile termoDigitalizado;
	
	private boolean viewEdit = false;

	private boolean viewDetail = false;


	private Pessoa responsavel;
	
	private Pessoa pessoaAutuada;
	private List<AnimalSoltura> animalSolturas = new ArrayList<>();


	/**
	 * @return the latGrau
	 */
	public Integer getLatGrau() {
		return latGrau;
	}

	/**
	 * @param latGrau the latGrau to set
	 */
	public void setLatGrau(Integer latGrau) {
		this.latGrau = latGrau;
	}

	/**
	 * @return the latMin
	 */
	public Integer getLatMin() {
		return latMin;
	}

	/**
	 * @param latMin the latMin to set
	 */
	public void setLatMin(Integer latMin) {
		this.latMin = latMin;
	}

	/**
	 * @return the latSeg
	 */
	public Double getLatSeg() {
		return latSeg;
	}

	/**
	 * @param latSeg the latSeg to set
	 */
	public void setLatSeg(Double latSeg) {
		this.latSeg = latSeg;
	}

	/**
	 * @return the longGrau
	 */
	public Integer getLongGrau() {
		return longGrau;
	}

	/**
	 * @param longGrau the longGrau to set
	 */
	public void setLongGrau(Integer longGrau) {
		this.longGrau = longGrau;
	}

	/**
	 * @return the longMin
	 */
	public Integer getLongMin() {
		return longMin;
	}

	/**
	 * @param longMin the longMin to set
	 */
	public void setLongMin(Integer longMin) {
		this.longMin = longMin;
	}

	/**
	 * @return the longSeg
	 */
	public Double getLongSeg() {
		return longSeg;
	}

	/**
	 * @param longSeg the longSeg to set
	 */
	public void setLongSeg(Double longSeg) {
		this.longSeg = longSeg;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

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

	public AnimalSoltura getAnimalSoltura() {
		return animalSoltura;
	}

	public void setAnimalSoltura(AnimalSoltura animalSoltura) { this.animalSoltura = animalSoltura; }

	public BemApreendido getBemApreendido() {
		return bemApreendido;
	}

	public void setBemApreendido(BemApreendido bemApreendido) {
		this.bemApreendido = bemApreendido;
	}

	public List<BemApreendido> getBensApreendidos() {
		return bensApreendidos;
	}

	public void setBensApreendidos(List<BemApreendido> bensApreendidos) {
		this.bensApreendidos = bensApreendidos;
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

	public UploadedFile getTermoDigitalizado() {
		return termoDigitalizado;
	}

	public void setTermoDigitalizado(UploadedFile termoDigitalizado) {
		this.termoDigitalizado = termoDigitalizado;
	}

	public boolean isViewDetail() {
		return viewDetail;
	}

	public void setViewDetail(boolean viewDetail) {
		this.viewDetail = viewDetail;
	}

	public boolean isViewEdit() {
		return viewEdit;
	}

	public void setViewEdit(boolean viewEdit) {
		this.viewEdit = viewEdit;
	}

	public Pessoa getResponsavel() {
		return responsavel;
	}

	public void setResponsavel(Pessoa responsavel) {
		this.responsavel = responsavel;
	}

	public Pessoa getPessoaAutuada() {
		return pessoaAutuada;
	}

	public void setPessoaAutuada(Pessoa pessoaAutuada) {
		this.pessoaAutuada = pessoaAutuada;
	}

	@Override
	public List<TermoApreensaoParalisacao> getList() {
		if (list == null) {
			list = termoApreensaoParalisacaoBO.findAll();
		}
		this.ordenaListaDeTermosPelaDataEmissaoMaisAtual(list);
		return list;
	}

//	public List<TermoApreensaoParalisacao> getTermoApreensaoList() {
//		if (list == null) {
//			list = termoApreensaoParalisacaoBO.findAllByTipoTermo(this.model.getTipoTermo());
//		}
//		this.ordenaListaDeTermosPelaDataEmissaoMaisAtual(list);
//		return list;
//	}

	public List<TermoApreensaoParalisacao> getTermoApreensaoList() {

		return termoApreensaoParalisacaoBO.findAllByTipoTermo(this.model.getTipoTermo(),this.model.getAutoInfracao());

	}

	private void ordenaListaDeTermosPelaDataEmissaoMaisAtual(List<TermoApreensaoParalisacao> list) {
		Collections.sort(list, Collections.reverseOrder(new Comparator<TermoApreensaoParalisacao>() {
			@Override
			public int compare(TermoApreensaoParalisacao o1, TermoApreensaoParalisacao o2) {
				if(o1.getDataHoraEmissao() == null) return -1;
				else if(o2.getDataHoraEmissao() == null) return 1;
				return o1.getDataHoraEmissao().compareTo(o2.getDataHoraEmissao());
			}
		}));
	}

	@Override
	public void loadList() {
		list = termoApreensaoParalisacaoBO.findAll();
	}

	@Override
	public String viewNew() {
		beginConversation();
		this.model = getModelInstance();
		model.setTipoTermo(TipoTermo.APREENSAO);
		return "new?faces-redirect=true";
	}
	
	public void addBemApreendido() {
		validacaoUtil.assertRequired(getBemApreendido().getTipoBemApreendido(), "Tipo do Bem Apreendido - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(getBemApreendido().getDescricao(), "Descrição - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(getBemApreendido().getQuantidade(), "Quantidade - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(getBemApreendido().getUnidade(), "Unidade - Preenchimento obrigatório.");

		if (!validacaoUtil.isValid()) return;

		if(getBemApreendido().getValorAvaliacao() == null){
			getBemApreendido().setValorAvaliacao(0.0);
		}

		if (getBemApreendido().getQuantidade() != null && getBemApreendido().getQuantidade() <= 0) {
			this.facesUtil.addErrorMessage(null, "Quantidade inválida.");
			return;
		}
		if(!verificaValorMinimoBemApreendido()){
			return;
		}
		try {
			bensApreendidos.add(getBemApreendido());
			bemApreendido = new BemApreendido();
			setValorBensApreendidos();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	private void setValorBensApreendidos() {
		model.setValorAtribuido(this.getValorTotalBensApreendidos());
	}

	public boolean verificaValorMinimoBemApreendido() {

		if(bemApreendido.getValorAvaliacao() == null ){
			this.facesUtil.addErrorMessage(null, "Valor da Avaliação não pode ser null");
			return false;
		}

		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.ANIMAIS_SILVESTRES_FAUNA) && getBemApreendido().getValorAvaliacao() < 0.0){
			this.facesUtil.addErrorMessage(null,"Animais Silvestres/Fauna deve ser maior ou igual a zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.PRODUTOS_SUBPRODUTOS_FAUNA_SILVESTRE) && getBemApreendido().getValorAvaliacao() < 0.0){
			this.facesUtil.addErrorMessage(null,"Produtos e Subprodutos da Fauna Silvestre (Nativa) deve ser maior ou igual a zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.PRODUTOS_SUBPRODUTOS_FLORA) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null, "Produtos e Subprodutos/Flora deve ser maior que zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.SUBSTANCIAS_TOXICAS_PERIGOSAS) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null,"Substâncias Tóxicas e Perigosas deve ser maior que zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.ARMAS) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null,"Armas deve ser maior que zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.MOTOSSERRAS) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null, "Motosserras deve ser maior que zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.VEICULOS) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null, "Veículos deve ser maior que zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.BARCOS) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null, "Barcos deve ser maior que zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.EQUIPAMENTOS) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null, "Equipamentos deve ser maior que zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.PETRECHOS_DE_CACA_E_PESCA) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null, "Petrechos de Caça e Pesca deve ser maior que zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.PRODUTOS_QUIMICOS) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null, "Produtos Químicos deve ser maior que zero");
			return false;
		}
		if(getBemApreendido().getTipoBemApreendido().equals(TipoBemApreendido.OUTROS) && getBemApreendido().getValorAvaliacao() <= 0.0){
			this.facesUtil.addErrorMessage(null, "Outros deve ser maior que zero");
			return false;
		}
		return true;
	}


	public void addAnimalSoltura() {
		validacaoUtil.assertRequired(getAnimalSoltura().getDescricao(), "Descrição dos Animais Silvestres Soltos - Preenchimento obrigatório.");

		if (!validacaoUtil.isValid()) return;

		try {
			animalSolturas.add(getAnimalSoltura());
			animalSoltura = new AnimalSoltura();

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void removeBemApreendido(BemApreendido bemApreendido) {
		try {
			bensApreendidos = bemApreendidoBO.validateDelete(bemApreendido, bensApreendidos);
		} catch (SGIErrorException e) {
			facesUtil.addWarningMessage(null, e.getMessage());
		}
	}

	public void removeAnimaisSilvestresSoltos(AnimalSoltura animalSoltura) {
		try {
			animalSolturas = animalSolturaBO.validateDelete(animalSoltura, animalSolturas);
		} catch (SGIErrorException e) {
			facesUtil.addWarningMessage(null, e.getMessage());
		}
	}

	@Override
	public String save() {
		try {
			handleUpload();

			if (model.getTipoTermo().equals(TipoTermo.APREENSAO)) {
				model.setJustificativa(null);
				model.setNaturezaParalisacao(null);

				validacaoUtil.assertRequired(pessoaAutuada, "Autuado - Preenchimento obrigatório.");
				if (!validacaoUtil.isValid()) return null;
				model.setResponsavel(pessoaAutuada);

			} else if (model.getTipoTermo().equals(TipoTermo.PARALISACAO)) {
//				model.setLocalDeposito(null);
//				model.setFielDepositario(null);
				model.setValorAtribuido(null);
				bensApreendidos.clear();
			} else if (model.getTipoTermo().equals(TipoTermo.FIEL_DEPOSITARIO)) {
				validacaoUtil.assertRequired(model.getResponsavel(), "Responsável - Preenchimento obrigatório.");
				if (!validacaoUtil.isValid()) return null;
				setResponsavel(responsavel);
				model.getTermoApreensaoParalisacaoPai();
			} else if(model.getTipoTermo().equals(TipoTermo.DOACAO)){
				model.getTermoApreensaoParalisacaoPai();
			}
			model.setLongitude(getLongitude());
			model.setLatitude(getLatitude());
			model.setProjecao(getProjecao());

			this.setCoordenadasTermos();
			if(viewEdit==false){
				this.model.setDataHoraEmissao(new Date());
			}
			else{
				this.model.setDataHoraEmissao(
						validacaoUtil.validateDataHora(this.getDataEmissao(), this.getHoraEmissao()));
			}
			this.setValorBensApreendidos();

			if(model.getTipoTermo().equals(TipoTermo.SOLTURA)){
				termoApreensaoParalisacaoBO.saveTermoSoltura(model, animalSolturas);
				model.getTermoApreensaoParalisacaoPai();
			} else {
				termoApreensaoParalisacaoBO.save(model, bensApreendidos);
			}

			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}

	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			viewDetail = true;
			beginConversation();
			return "detail?faces-redirect=true";
		}
	}

	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			viewEdit = true;
			if(model.getLaudoConstatacao().getFiscalizacao() != null
					&& model.getLaudoConstatacao().getFiscalizacao().getPessoaFiscalizada() != null) {
				this.pessoaAutuada = model.getLaudoConstatacao().getFiscalizacao().getPessoaFiscalizada();
			}
			this.responsavel = model.getResponsavel();

			longitude = model.getLongitude();
			latitude = model.getLatitude();
			projecao = model.getProjecao();

			populateCoordenadasTermos();
			setDataHoraEmissao(model);
			bensApreendidos = termoApreensaoParalisacaoBO.getBemApreendidos(model);
			animalSolturas = termoApreensaoParalisacaoBO.getAnimalSoltura(model);
			return "edit?faces-redirect=true";
		}
	}
	
	/**
	 * Método para carregar os valores de data e hora separadamente
	 * @param coleta
	 */
	public void setDataHoraEmissao(TermoApreensaoParalisacao termo) {
		if (termo != null && termo.getDataHoraEmissao() != null) {
			SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");		
			this.setDataEmissao(termo.getDataHoraEmissao());
			this.setHoraEmissao(formatoHora.format(termo.getDataHoraEmissao()));
		}
	}
	
	public List<BemApreendido> getAllBemApreendidoByTermo() {
		return termoApreensaoParalisacaoBO.getBemApreendidos(model);
	}

	public List<AnimalSoltura> getAllAnimalSolturaByTermo() {
		List<AnimalSoltura> animalSolturas =  termoApreensaoParalisacaoBO.getAnimalSoltura(model);
		if(animalSolturas!= null){
			this.animalSolturas = animalSolturas;
		}
		return this.animalSolturas;
	}


	public List<AutoInfracao> autoCompleteByAutoInfracao(String numero) {
		try {
			if (numero.length() > 2) {
				List<AutoInfracao> lista = termoApreensaoParalisacaoBO.autoCompleteByAutoInfracao(numero);

				if (lista != null && lista.size() > 0) {
					return lista;
				} else {
					this.facesUtil.addInfoMessage(null, "Auto de Infração não encontrado no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar Auto de Infração.");
			return null;
		}
	}
	
	@SuppressWarnings("unchecked")
	public String search() {
		if (responsavel != null && !responsavel.toString().equals("")) {
			filters.put("responsavel", responsavel);
		} else if (pessoaAutuada != null && !pessoaAutuada.toString().equals("")) {
			filters.put("autoInfracao.laudoConstatacao.fiscalizacao.pessoaFiscalizada", pessoaAutuada);
		}
		
		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				list = termoApreensaoParalisacaoBO.findFiltered((Class<TermoApreensaoParalisacao>)getModelInstance().getClass(), filters);
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}
	
	@Override
	public void clearFilters() {
		responsavel = null;
		pessoaAutuada = null;
		searchPessoaMB.setAutoCompleteSelected(null);
		super.clearFilters();
	}

	@Override
	public String delete() {
		try {
			termoApreensaoParalisacaoBO.delete(model);
		} catch (SGIErrorException e) {
			facesUtil.addWarningMessage(null, e.getMessage());
			return null;
		}
		return super.delete();
	}
	
	public List<AutoInfracao> getListAutos(){
		if ( this.model.getLaudoConstatacao() != null) {
			return laudoConstatacaoBO.getAutoInfracoes(model.getLaudoConstatacao());
		} else {
			return null;
		}
	}

	public List<LaudoConstatacao> getListLaudos() {
		if(model.getResponsavel() == null && pessoaAutuada == null) {
			return model.getLaudoConstatacao() != null ? Arrays.asList(model.getLaudoConstatacao()) : null;
		}
		if(model.getTipoTermo() == TipoTermo.APREENSAO || model.getTipoTermo() == TipoTermo.PARALISACAO && pessoaAutuada != null) {
			return laudoConstatacaoBO.findAllByPessoaFiscalizada(pessoaAutuada);
		} else if (model.getTipoTermo() != null && model.getResponsavel() != null){
			return laudoConstatacaoBO.findAllByPessoaFiscalizada(model.getResponsavel());
		}
		return null;
	}

	public List<TermoApreensaoParalisacao> listTermos() {
		if (this.model != null && this.model.getAutoInfracao() != null ) {
			return termoApreensaoParalisacaoBO.findAllAutoInfracao(this.model.getAutoInfracao());
		} else {
			return null;
		}
	}

	public List<Municipio> getListMunicipiosDoMS() {
		return municiopioBO.findAllByEstadoUf("ms");
	}

	public List<Unidade> getlistUnidades() {
		return unidadeMB.getList();
	}

	public List<AnimalSoltura> getAnimalSolturas() {
		return animalSolturas;
	}

	public void setAnimalSolturas(List<AnimalSoltura> animalSolturas) {
		this.animalSolturas = animalSolturas;
	}

	public void realizarDownloadDoTermoDeApreensaoParalisacaoPorId(){
		try {
			byte[] pdf = this.fiscalizacaoService.downloadTermoApreensaoParalisacaoPorId(this.model.getId());
			String fileprefix = "TERMO " + this.model.getTipoTermo().getValor().toUpperCase();
			ReportUtil.view(fileprefix, pdf);
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao imprimir o termo selecionado.");
		}
	}

	public void enviarEmailDownloadDoTermoDeApreensaoParalisacaoPorId(){
		try {
			if(model != null) {
				this.fiscalizacaoService.enviarEmailTermosById(this.model.getId());
				facesUtil.addInfoMessage(null, "Email enviado com sucesso");
			}else{
				validarImpressao();
			}
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao enviar email");
		}
	}

	public void validarImpressao() {
		if (model == null) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		}
	}

	public Double getValorTotalBensApreendidos() {
		Double total = 0.0;
		for(BemApreendido bens : bensApreendidos){
			if(bens.getValorAvaliacao() != null && bens.getValorAvaliacao() > 0.0){
				total += bens.getValorAvaliacao();
			}
		}
		return total;
	}

	private void setCoordenadasTermos() {
		//Verificando se existe algum valor preenchido
		if(this.getLatGrau() != null || this.getLatMin() != null || this.getLatSeg() != null ||
				this.getLongGrau() != null || this.getLongMin() != null || this.getLongSeg() != null ||
				this.getProjecao() != null){
			validacaoUtil.assertRequired(this.getLatGrau(), "Grau da Latitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.getLatMin(), "Minuto da Latitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.getLatSeg(), "Segundo da Latitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.getLongGrau(), "Grau da Longitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.getLongMin(), "Minuto da Longitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.getLongSeg(), "Segundo da Longitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(this.getProjecao(), "Projeção - Preenchimento obrigatório");
			//Setando latitude e longitude
			setLatitude(this.getLatGrau() * (-1) + "°" + this.getLatMin() + '\'' + this.getLatSeg() + '"');
			setLongitude(this.getLongGrau() * (-1) + "°" + this.getLongMin() + '\'' + this.getLongSeg() + '"');
		}
	}

	private void populateCoordenadasTermos(){
		//Verifica se existe algum valor preenchido
		if(this.getLatitude() != null){
			String tempCoordenada = this.getLatitude();
			tempCoordenada = tempCoordenada.replaceAll("°", " ");
			tempCoordenada = tempCoordenada.replaceAll("'", " ");
			tempCoordenada = tempCoordenada.replaceAll("\"", " ");
			String temp[] = tempCoordenada.split(" ");
			if(temp != null && temp.length == 3){
				this.setLatGrau((Integer) Integer.parseInt(temp[0].toString()) * (-1));
				this.setLatMin(Integer.parseInt(temp[1].toString()));
				this.setLatSeg(Double.parseDouble(temp[2].toString()));
			}
		}
		if(this.getLatitude() != null){
			String tempCoordenada = this.getLongitude();
			tempCoordenada = tempCoordenada.replaceAll("°", " ");
			tempCoordenada = tempCoordenada.replaceAll("'", " ");
			tempCoordenada = tempCoordenada.replaceAll("\"", " ");
			String temp[] = tempCoordenada.split(" ");
			if(temp != null && temp.length == 3){
				this.setLongGrau((Integer) Integer.parseInt(temp[0].toString()) * (-1));
				this.setLongMin(Integer.parseInt(temp[1].toString()));
				this.setLongSeg(Double.parseDouble(temp[2].toString()));
			}
		}

		mostrarCoordenadasTermos();
	}

	public void mostrarCoordenadasTermos(){
		/*verificando se ha valor e preenchido*/
		if(this.getLatGrau() != null || this.getLatMin() != null || this.getLatSeg() != null ||
				this.getLongGrau() != null || this.getLongMin() != null || this.getLongSeg() != null ||
				this.getProjecao() != null){
			/*setando valore preenchidos no popup*/
			setLatitude("Latitude: " +  this.getLatGrau() * (-1) +  "°"  +   this.getLatMin() + '\'' + this.getLatSeg() +  '"' + "  " );
			setLongitude( "Longitude:  " +  this.getLongGrau() * (-1) +  "°"  +   this.getLongMin() + '\'' + this.getLongSeg() +  '"'  + "  ");
			setmostrarProjecao( "Projeção: " +  this.getProjecao().getNome());
		}else{
			setLatitude(null);
			setLongitude(null);
			setmostrarProjecao(null);
		}

	}
}
				