package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.domain.SituacaoItemPauta;
import br.gov.ms.imasul.siriema.domain.SituacaoPauta;
import br.gov.ms.imasul.siriema.service.IPautaAutoInfracaoService;
import br.gov.ms.imasul.siriema.service.IPautaCarService;
import br.gov.ms.imasul.siriema.service.IPautaNotificacaoFiscalService;
import br.gov.ms.imasul.siriema.service.PautaAutoInfracaoService;
import br.gov.ms.imasul.siriema.service.PautaCarService;
import br.gov.ms.imasul.siriema.service.PautaNotificacaoFiscalService;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.SortOrder;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.faces.component.UIComponent;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;
import java.text.SimpleDateFormat;
import java.util.*;

import static org.springframework.util.CollectionUtils.isEmpty;


@Named
@ConversationScoped
public class PautaFiscalizacaoMB extends BaseMB<PautaFiscalizacao> {
	private static final long serialVersionUID = 1L;
	private static final int MAX_VALUE_VIEW = 3;
	private static final int MAX_LETRA_TIPO_EMPREENDIMENTO = 20;
	public static final int MAX_MUNICIPIOS_NA_PAUTA = 10;

	@EJB IPautaFiscalizacaoBO pautaFiscalizacaoBO;
	@EJB IPautaFiscalizacaoItemBO pautaFiscalizacaoItemBO;
	@EJB ITecnicoBO tecnicoBO;
	@EJB ICarBO carBO;
	@EJB IAutoInfracaoBO autoInfracaoBO;
	@EJB IDeclaracaoUsoBO ceurhBO;
	@EJB ILaudoConstatacaoBO laudoConstatacaoBO;
	@EJB INotificacaoFiscalBO notificacaoBO;
	@EJB ILicencaBO licencaBO;
	@Inject SecurityMB security;
	@Inject SearchPessoaMB searchPessoaMB;
	@Inject CentroInformacaoMB centroInformacaoMB;
	@Inject private MunicipioBO municiopioBO;
	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;
	@Inject	UploadMB uploadMB;
	@Inject CacheBO cache;

	private IPautaCarService pautaCarService;
	private IPautaNotificacaoFiscalService pautaNotificacaoService;
    private IPautaAutoInfracaoService pautaAutoInfracaoService;


    private boolean viewEdit = false;
	private boolean isPesquisa = false;
	private Pessoa pessoaFiscalizada;
	private Pessoa responsavel;
	private Municipio municipio;
	private PessoaFisica tecnico;
	private List<Municipio> municipiosDoMsList = new ArrayList<>();
	private List<PessoaFisica> fiscaisList = new ArrayList<>();
	private Set<Municipio> municipioList = new HashSet<>();
	private Set<PessoaFisica> tecnicoSet = new HashSet<>();
	private List<Pessoa> pessoaFiscalizadaList = new ArrayList<>();

	private List<CAR> carsSelecionadosList = new ArrayList<>();
	private Map<Pessoa, List<CAR>> pessoaCarListMap = new HashMap<>();
	private Map<Pessoa, List<CAR>> pessoaCarListMapSelecionadas = new HashMap<>();

	private Map<Pessoa, List<Licenca>> pessoaLicencaListMapSelecionadas = new HashMap<>();
	private Map<Pessoa, List<Licenca>> pessoaLicencaListMap = new HashMap<>();

	private List<DeclaracaoUso> ceurhSelecionadosList = new ArrayList<>();
    private Map<Pessoa, List<DeclaracaoUso>> pessoaCeurhListMap = new HashMap<>();
    private Map<Pessoa, List<DeclaracaoUso>> pessoaCeurhListMapSelecionadas = new HashMap<>();

    private List<LaudoConstatacao> laudoSelecionadosList = new ArrayList<>();
    private Map<Pessoa, List<LaudoConstatacao>> pessoaLaudoListMap = new HashMap<>();
    private Map<Pessoa, List<LaudoConstatacao>> pessoaLaudoListMapSelecionadas = new HashMap<>();

    private Map<Pessoa, List<AutoInfracao>> pessoaAutoInfracaoListMap = new HashMap<>();
	private Map<Pessoa, List<AutoInfracao>> pessoaAutoInfracaoListMapSelecionadas = new HashMap<>();

	private PautaFiscalizacaoItemAnexo anexoSelecionado = null;
	private Map<Pessoa, List<PautaFiscalizacaoItemAnexo>> pessoaAnexoListMap = new HashMap<>();
	private boolean checkBoxCar;
	private int indexAcordionPessoa = -1;

	public PautaFiscalizacaoMB() {
		if (pautaCarService == null)
				pautaCarService = new PautaCarService();

		if(pautaAutoInfracaoService == null)
			pautaAutoInfracaoService = new PautaAutoInfracaoService();

		if(pautaNotificacaoService == null)
			pautaNotificacaoService = new PautaNotificacaoFiscalService();
	}

	//	public void checkTodasLicenca(Pessoa pessoaFiscalizada){
//		for(Map.Entry<Pessoa, List<Licenca>> mapLicenca : pessoaLicencaListMap.entrySet()) {
//			this.carsSelecionadosList = new ArrayList<>();
//			Pessoa pessoa = mapLicenca.getKey();
//			List<Licenca> licencaList = mapLicenca.getValue();
//
//			for(Licenca licenca : licencaList){
//				if(pessoaFiscalizada.getPkPessoa() == pessoa.getPkPessoa()) {
//					licenca.setAdicionadoAPauta(pessoa.isCheckAllLicencaPautaFiscalizacao());
//				}
//			}
//		}
//	}

	public static int getMaxValueView() {
		return MAX_VALUE_VIEW;
	}

	@Override
	public String viewNew() {
		super.viewNew();
		beginConversation();

		return "new?faces-redirect=true";
	}

	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		else if (!SituacaoPauta.EM_ELABORACAO.equals(this.model.getSituacao())) {
			this.facesUtil.addWarningMessage(null, "A pauta de fiscalização não pode ser editada, pois já foi enviada para fiscalização móvel.");
			return null;
		}else {

			if ( model != null) {
				viewEdit = true;
				beginConversation();

				initListPessoaFiscalizadaEdicao(model.getItensPautaFiscalizacao());
				initSetFiscaisEdicao(model.getFiscais());

				if(!model.getMunicipios().isEmpty())
					initSetMunicipiosEdicao(model.getMunicipios());


				//initMapSelecionadoPessoaFiscalizadaEdicao();

				return "edit?faces-redirect=true";
			} else {
				this.facesUtil.addWarningMessage(null, "Pauta de Fiscalização Cancelada. Não é possivel editar esta Pauta.");
				return null;
			}
		}
	}
	private void initSetFiscaisEdicao(List<PautaFiscalizacaoTecnico> tecnicos){
		for(PautaFiscalizacaoTecnico tecnico : tecnicos ){
			tecnicoSet.add(tecnico.getTecnico());
		}
	}
	private void initSetMunicipiosEdicao(List<PautaFiscalizacaoMunicipio> municipios){
		for(PautaFiscalizacaoMunicipio municipio : municipios ){
			this.municipioList.add(municipio.getMunicipio());
		}
	}
	private void initListPessoaFiscalizadaEdicao(List<PautaFiscalizacaoItem> itens){
		for(PautaFiscalizacaoItem item : itens ){
			pessoaFiscalizadaList.add(item.getResponsavel());
			populaTodosMapPessoaFiscalizadaEdicao(item);
		}

	}
	private void populaTodosMapPessoaFiscalizadaEdicao(PautaFiscalizacaoItem item){
		Pessoa pessoaFiscalizada = item.getResponsavel();

		populaMapCarEdicao(pessoaFiscalizada, item.getCarList());
		populaMapCeurhEdicao(pessoaFiscalizada, item.getDurhList());
		populaMapLicencaEdicao(pessoaFiscalizada, item.getProcessoAmbientalList());
		populaMapLaudoEdicao(pessoaFiscalizada, item.getLaudoConstatacaoList());
		populaMapNotificacaoEdicao(pessoaFiscalizada, item.getNotificacaoList());
		populaMapAutoInfracaoEdicao(pessoaFiscalizada, item.getAutoInfracaoList());
		populaObservacaoItemPautaEdicao(pessoaFiscalizada, item.getObservacao());

	}
	private void populaMapCarEdicao(Pessoa pessoaFiscalizada, List<PautaFiscalizacaoItemCAR> listItemCar){
		List<CAR>carListBO =  pautaCarService.getByPessoa(pessoaFiscalizada, carBO);
		List<CAR>carListSelecionado =  new ArrayList<>();

		for(PautaFiscalizacaoItemCAR itemCar: listItemCar){
			if(carListBO.contains(itemCar.getCar())){

				int index = carListBO.indexOf(itemCar.getCar());
				//carListBO.get(index).setAdicionadoAPauta(true);
				itemCar.getCar().setAdicionadoAPauta(true);
				carListBO.set(index, itemCar.getCar());

				carListSelecionado.add(itemCar.getCar());

			}
		}
		pessoaCarListMap.put(pessoaFiscalizada, carListBO);

		if(!listItemCar.isEmpty())
			pessoaCarListMapSelecionadas.put(pessoaFiscalizada, carListSelecionado);
	}
	private void populaMapCeurhEdicao(Pessoa pessoaFiscalizada, List<PautaFiscalizacaoItemDeclaracaoUso> listItemCeurh){
		List<DeclaracaoUso> ceurhListBO = ceurhBO.findAllExterno(pessoaFiscalizada);
		List<DeclaracaoUso>ceurhListSelecionado =  new ArrayList<>();

		for(PautaFiscalizacaoItemDeclaracaoUso itemCerh: listItemCeurh){
			if(ceurhListBO.contains(itemCerh.getDeclaracaoUso())){

				int index = ceurhListBO.indexOf(itemCerh.getDeclaracaoUso());
				itemCerh.getDeclaracaoUso().setAdicionadoAPauta(true);
				ceurhListBO.set(index, itemCerh.getDeclaracaoUso());

				ceurhListSelecionado.add(itemCerh.getDeclaracaoUso());

			}
		}
		this.pessoaCeurhListMap.put(pessoaFiscalizada, ceurhListBO);

		if(!ceurhListSelecionado.isEmpty())
			this.pessoaCeurhListMapSelecionadas.put(pessoaFiscalizada, ceurhListSelecionado);
	}
	private void populaMapLicencaEdicao(Pessoa pessoaFiscalizada, List<PautaFiscalizacaoItemProcessoLicenca> listItemProcecesso){
		List<Licenca> listLicencaBO = initListaLicencaAtivaMap(pessoaFiscalizada);
		List<Licenca> licencaListSelecionado = new ArrayList<>();

		for(Licenca licenca: listLicencaBO){

			for(PautaFiscalizacaoItemProcessoLicenca itemProcessoPauta : listItemProcecesso)

				if(licenca.getProcesso().equals(itemProcessoPauta.getProcesso())){

					int index = listLicencaBO.indexOf(licenca);

					licenca.setAdicionadoAPauta(true);
					listLicencaBO.set(index, licenca);

					licencaListSelecionado.add(licenca);

				}
		}
		pessoaLicencaListMap.put(pessoaFiscalizada, listLicencaBO);

		if(!licencaListSelecionado.isEmpty())
			pessoaLicencaListMapSelecionadas.put(pessoaFiscalizada, licencaListSelecionado);
	}

	private void populaMapLaudoEdicao(Pessoa pessoaFiscalizada, List<PautaFiscalizacaoItemLaudoConstatacao> listItemLaudo){
		List<LaudoConstatacao> laudoListBO = laudoConstatacaoBO.findAllByPessoaFiscalizada(pessoaFiscalizada);
		List<LaudoConstatacao> laudoListSelecionado =  new ArrayList<>();

		for(PautaFiscalizacaoItemLaudoConstatacao itemLaudo: listItemLaudo){
			if(laudoListBO.contains(itemLaudo.getLaudoConstatacao())){

				int index = laudoListBO.indexOf(itemLaudo.getLaudoConstatacao());
				itemLaudo.getLaudoConstatacao().setAdicionadoAPauta(true);
				laudoListBO.set(index, itemLaudo.getLaudoConstatacao());

				laudoListSelecionado.add(itemLaudo.getLaudoConstatacao());

			}
		}
		this.pessoaLaudoListMap.put(pessoaFiscalizada, laudoListBO);

		if(!laudoListSelecionado.isEmpty())
			this.pessoaLaudoListMapSelecionadas.put(pessoaFiscalizada, laudoListSelecionado);
	}
	private void populaMapNotificacaoEdicao(Pessoa pessoaFiscalizada, List<PautaFiscalizacaoItemNotificacao> listItemNotificacao){
		List<NotificacaoFiscal> notificacaoListBO = pautaNotificacaoService.getByPessoaFiscalizada(pessoaFiscalizada, notificacaoBO);
		List<NotificacaoFiscal> notificacaoListSelecionado =  new ArrayList<>();

		for(PautaFiscalizacaoItemNotificacao itemNotificacao: listItemNotificacao){
			if(notificacaoListBO.contains(itemNotificacao.getNotificacao())){

				int index = notificacaoListBO.indexOf(itemNotificacao.getNotificacao());
				itemNotificacao.getNotificacao().setAdicionadoAPauta(true);
				notificacaoListBO.set(index, itemNotificacao.getNotificacao());

				notificacaoListSelecionado.add(itemNotificacao.getNotificacao());

			}
		}
		this.pautaNotificacaoService.populaPessoaNotificacaoListMap(pessoaFiscalizada, notificacaoListBO);

		if(!notificacaoListSelecionado.isEmpty())
			this.pautaNotificacaoService.populaPessoaNotificacaoListMapSelecionado(pessoaFiscalizada, notificacaoListSelecionado);
	}
	private void populaMapAutoInfracaoEdicao(Pessoa pessoaFiscalizada, List<PautaFiscalizacaoItemAutoInfracao> listItemAuto){
		List<AutoInfracao> autoListBO = autoInfracaoBO.findAllByPessoa(pessoaFiscalizada);
		List<AutoInfracao> autoListSelecionado =  new ArrayList<>();

		for(PautaFiscalizacaoItemAutoInfracao itemAuto: listItemAuto){
			if(autoListBO.contains(itemAuto.getAutoInfracao())){

				int index = autoListBO.indexOf(itemAuto.getAutoInfracao());
				itemAuto.getAutoInfracao().setAdicionadoAPauta(true);
				autoListBO.set(index, itemAuto.getAutoInfracao());

				autoListSelecionado.add(itemAuto.getAutoInfracao());

			}
		}
		this.pessoaAutoInfracaoListMap.put(pessoaFiscalizada, autoListBO);

		if(!autoListSelecionado.isEmpty())
			this.pessoaAutoInfracaoListMapSelecionadas.put(pessoaFiscalizada, autoListSelecionado);
	}

	private void populaObservacaoItemPautaEdicao(Pessoa pessoaFiscalizada, String observacao){

		if(pessoaFiscalizada != null && observacao != null && !observacao.isEmpty() )
			pessoaFiscalizada.setObservacaoItemPauta(observacao);
	}

	public String validateSave() {
		try {
			handleUpload();
			this.model.setResponsavel((Pessoa) pessoaLoggedIn);

			if(isEmpty(pessoaFiscalizadaList)){
				throw new SGIErrorException("Item da Pauta - Preenchimento obrigatório.");
			}

			if(!viewEdit && this.model != null) {
				this.model.setSituacao(SituacaoPauta.EM_ELABORACAO);
			}

			if(isEmpty(tecnicoSet)){
				throw new SGIErrorException("Fiscal - Preenchimento obrigatório.");
			}

			if(viewEdit){
				this.pautaFiscalizacaoBO.deleteCollection(this.model);
			}
			this.criarPautaFiscalizacaoItem();
			this.model.setDataCriacao(new Date());

			if (this.model == null) {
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
				throw new SGIErrorException("Preenchimento dos campos são obrigatórios.");
			}
			return save();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}

	public void removeItensMapSelecionadoPorPessoa(Pessoa pessoaFiscalizada){
		this.pessoaCarListMapSelecionadas.remove(pessoaFiscalizada);
		this.pessoaCeurhListMapSelecionadas.remove(pessoaFiscalizada);
		this.pessoaLicencaListMapSelecionadas.remove(pessoaFiscalizada);
		this.pessoaLaudoListMapSelecionadas.remove(pessoaFiscalizada);
		this.pessoaAutoInfracaoListMapSelecionadas.remove(pessoaFiscalizada);
		this.pautaNotificacaoService.removePessoaMapSelecionado(pessoaFiscalizada);
	}

	public boolean pautaEstaVazia() {
		for(Map.Entry<Pessoa, List<CAR>> pessoaMap : pessoaCarListMapSelecionadas.entrySet()) {
			List<CAR> carList = pessoaMap.getValue();
			if(carList != null && !carList.isEmpty()) return false;
		}
		for(Map.Entry<Pessoa, List<DeclaracaoUso>> pessoaMap : pessoaCeurhListMapSelecionadas.entrySet()) {
			List<DeclaracaoUso> list = pessoaMap.getValue();
			if(list != null && !list.isEmpty()) return false;
		}
		return true;
	}

	private void criarPautaFiscalizacaoItem() {
		if (this.model == null) {
			throw new SGIErrorException("Pauta de Fiscalização não pode ser vazia.");
		}

		this.limpaAtributosDaPauta();

		if(!this.tecnicoSet.isEmpty()){
			List<PautaFiscalizacaoTecnico> fiscaisListModel = this.model.getFiscais();

			for (PessoaFisica tecnico : tecnicoSet){
				PautaFiscalizacaoTecnico pautaFiscalizacaoTecnico = new PautaFiscalizacaoTecnico();
				pautaFiscalizacaoTecnico.setPautaFiscalizacao(model);
				pautaFiscalizacaoTecnico.setTecnico(tecnico);
				fiscaisListModel.add(pautaFiscalizacaoTecnico);
			}
		}

		if(!this.municipioList.isEmpty()){
			List<PautaFiscalizacaoMunicipio> listMunicipioModel = this.model.getMunicipios();

			for (Municipio municipio : this.municipioList){
				PautaFiscalizacaoMunicipio pautaFiscalizacaoMunicipio = new PautaFiscalizacaoMunicipio();
				pautaFiscalizacaoMunicipio.setMunicipio(municipio);
				pautaFiscalizacaoMunicipio.setPautaFiscalizacao(model);
				listMunicipioModel.add(pautaFiscalizacaoMunicipio);
			}
		}

		List<PautaFiscalizacaoItem> itemList = this.model.getItensPautaFiscalizacao();

		for(Pessoa pessoaFiscalizada : pessoaFiscalizadaList) {

			PautaFiscalizacaoItem item = new PautaFiscalizacaoItem();

			if(possuiItemAdicionadoPauta(pessoaFiscalizada)){

				adicionarCarsAoItemDaPauta(pessoaFiscalizada, item);
				adicionarCeurhAoItemDaPauta(pessoaFiscalizada, item);
				adicionarLaudoAoItemDaPauta(pessoaFiscalizada, item);
				adicionarLicencasAoItemDaPauta(pessoaFiscalizada, item);
				adicionarAutosInfracaoAoItemDaPauta(pessoaFiscalizada, item);
				pautaNotificacaoService.adicionarNotificacaoAoItemDaPauta(pessoaFiscalizada, item);
                adicionarObservacaoAoItemDaPauta(pessoaFiscalizada, item);
                adicionarAnexoAoItemDaPauta(pessoaFiscalizada, item);

			}else{
				List<PautaFiscalizacaoItemAnexo> anexoSelecionadosList= pessoaAnexoListMap.get(pessoaFiscalizada);
				if(anexoSelecionadosList != null){
					for (PautaFiscalizacaoItemAnexo pautaAnexo : anexoSelecionadosList) {
						uploadMB.removeFile(pautaAnexo.getArquivo());
					}
				}
			}
			item.setPautaFiscalizacao(model);
			item.setResponsavel(pessoaFiscalizada);
			item.setSituacao(SituacaoItemPauta.AGUARDANDO_REALIZACAO);
			item.setTecnico((PessoaFisica) model.getResponsavel());
			itemList.add(item);

        }
        this.pessoaFiscalizada = null;
	}

	private void adicionarObservacaoAoItemDaPauta(Pessoa pessoaFiscalizada, PautaFiscalizacaoItem item){
		if(pessoaFiscalizada.getObservacaoItemPauta() != ""){
			item.setObservacao(pessoaFiscalizada.getObservacaoItemPauta());
		}
	}

	private void limpaAtributosDaPauta() {
		this.model.getItensPautaFiscalizacao().clear();
		this.model.getMunicipios().clear();
		this.model.getFiscais().clear();
	}

	private void adicionarLaudoAoItemDaPauta(Pessoa pessoaFiscalizada, PautaFiscalizacaoItem item) {
		List<LaudoConstatacao> laudoSelecionadosList= pessoaLaudoListMapSelecionadas.get(pessoaFiscalizada);

		if(laudoSelecionadosList !=null){
			List<PautaFiscalizacaoItemLaudoConstatacao> itemLaudoConstatacaoList = item.getLaudoConstatacaoList();
			for (LaudoConstatacao laudoConstatacao : laudoSelecionadosList) {
				PautaFiscalizacaoItemLaudoConstatacao itemLaudo = new PautaFiscalizacaoItemLaudoConstatacao();
				itemLaudo.setLaudoConstatacao(laudoConstatacao);
				itemLaudo.setPautaFiscalizacaoItem(item);
				itemLaudoConstatacaoList.add(itemLaudo);
			}
		}
	}

	private void adicionarCarsAoItemDaPauta(Pessoa pessoaFiscalizada, PautaFiscalizacaoItem item) {
		List<CAR> cars = pessoaCarListMapSelecionadas.get(pessoaFiscalizada);

		if(cars != null){
			List<PautaFiscalizacaoItemCAR> itemCARList = item.getCarList();
			for (CAR car : cars) {
				PautaFiscalizacaoItemCAR pautaCar = new PautaFiscalizacaoItemCAR();
				pautaCar.setCar(car);
				pautaCar.setPautaFiscalizacaoItem(item);
				itemCARList.add(pautaCar);
			}
		}
	}

	private void adicionarCeurhAoItemDaPauta(Pessoa pessoaFiscalizada, PautaFiscalizacaoItem item) {
		List<DeclaracaoUso> declaracaoUsoList = pessoaCeurhListMapSelecionadas.get(pessoaFiscalizada);

		if(declaracaoUsoList != null){
			List<PautaFiscalizacaoItemDeclaracaoUso> itemDeclaracaoUsos = item.getDurhList();
			for (DeclaracaoUso declaracaoUso : declaracaoUsoList) {
				PautaFiscalizacaoItemDeclaracaoUso pautaDeurh = new PautaFiscalizacaoItemDeclaracaoUso();
				pautaDeurh.setDeclaracaoUso(declaracaoUso);
				pautaDeurh.setPautaFiscalizacaoItem(item);
				itemDeclaracaoUsos.add(pautaDeurh);
			}
		}
	}
	private void adicionarLicencasAoItemDaPauta(Pessoa pessoaFiscalizada, PautaFiscalizacaoItem item) {
		List<Licenca> licencas = pessoaLicencaListMapSelecionadas.get(pessoaFiscalizada);
		if(licencas != null){
			List<PautaFiscalizacaoItemProcessoLicenca> itemLicencaList = item.getProcessoAmbientalList();
			for (Licenca licenca : licencas) {
				PautaFiscalizacaoItemProcessoLicenca pautaLicenca = new PautaFiscalizacaoItemProcessoLicenca();
				pautaLicenca.setProcesso(licenca.getProcesso());
				pautaLicenca.setPautaFiscalizacaoItem(item);
				itemLicencaList.add(pautaLicenca);
			}
		}
	}
	private void adicionarAutosInfracaoAoItemDaPauta(Pessoa pessoaFiscalizada, PautaFiscalizacaoItem item) {
		List<AutoInfracao> autos = pessoaAutoInfracaoListMapSelecionadas.get(pessoaFiscalizada);
		if(autos != null){
			List<PautaFiscalizacaoItemAutoInfracao> itemAutoInfracaoList = item.getAutoInfracaoList();
			for (AutoInfracao autoInfracao : autos) {
				PautaFiscalizacaoItemAutoInfracao pautaAutoInfracao = new PautaFiscalizacaoItemAutoInfracao();
				pautaAutoInfracao.setAutoInfracao(autoInfracao);
				pautaAutoInfracao.setPautaFiscalizacaoItem(item);
				itemAutoInfracaoList.add(pautaAutoInfracao);
			}
		}
	}
	private void adicionarAnexoAoItemDaPauta(Pessoa pessoaFiscalizada, PautaFiscalizacaoItem item) {

		List<PautaFiscalizacaoItemAnexo> anexoSelecionadosList= pessoaAnexoListMap.get(pessoaFiscalizada);

        if(anexoSelecionadosList !=null){
            List<PautaFiscalizacaoItemAnexo> itemAnexoList = item.getAnexoList();
            for (PautaFiscalizacaoItemAnexo pautaAnexo : anexoSelecionadosList) {
                pautaAnexo.setPautaFiscalizacaoItem(item);
                itemAnexoList.add(pautaAnexo);
            }
        }


	}

	public String save() {
		try {
			pautaFiscalizacaoBO.save(model);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		}
		return viewDefaultRedirect();
	}

	public void validarExclusao() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		}
		else if (!SituacaoPauta.EM_ELABORACAO.equals(model.getSituacao())) {

			this.facesUtil
					.addWarningMessage(
							null,
							"A pauta de fiscalização não pode ser excluída pois não está mais em elaboração.");

		}
	}

	@Override
	public String delete() {
		try {
			pautaFiscalizacaoBO.delete(model);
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
		list = pautaFiscalizacaoBO.findAll();

		FacesUtil.getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return "default";
	}

	public void cancelar() {
		beginConversation();
		try {
			pautaFiscalizacaoBO.cancelar(model);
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
			return "detail?faces-redirect=true";
		}
	}

	@Override
	public String search() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				if(searchPessoaMB.getAutoCompleteSelected() != null){
					filters.put("responsavel",
							searchPessoaMB.getAutoCompleteSelected());
				}

				if (centroInformacaoMB.getCentroInformacao() != null) {
					filters.put("centroInformacaoEmissor", centroInformacaoMB.getCentroInformacao());
				}

				list = pautaFiscalizacaoBO.findFiltered(filters);
				isPesquisa = true;
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		} else {
			list = pautaFiscalizacaoBO.getOrderedList();
		}
		return "default";
	}

	public void clearFilters() {
		if (filters != null) {
			searchPessoaMB.setAutoCompleteSelected(null);
			centroInformacaoMB.setCentroInformacao(null);
			super.clearFilters();
		}
	}

	public boolean renderedClearFilters() {
		if (filters.size() > 1) {
			return true;
		} else {
			return false;
		}
	}


	public void validarCancelar() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
		} else if (model.getSituacao().equals("CANCELADO")) {
			this.facesUtil
					.addWarningMessage(
							null,
							"Pauta de Fiscalização já Cancelada. Favor selecionar outro item para essa operação.");
		}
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

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			filters.put("pautaFiscalizacao.fiscalizacao.pessoaFiscalizada", searchPessoaMB.getAutoCompleteSelected());
			removeDuplicateFilter();
			lazyList = new FilteredLazyDataModel(PautaFiscalizacao.class, pautaFiscalizacaoBO, filters);
		}
	}

	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<PautaFiscalizacao>() {
			private static final long serialVersionUID = 1L;

			@Override
			public List<PautaFiscalizacao> load(int startingAt, int maxPerPage,
					String sortField, SortOrder sortOrder,
					Map<String, String> filterss) {
				try {
					datasource = pautaFiscalizacaoBO.findAllPagination(false,
							new DefaultPaging(startingAt, maxPerPage));

					if (getRowCount() == 0) {
						setRowCount(pautaFiscalizacaoBO.getRowCountFiltered(filters,
								PautaFiscalizacao.class).intValue());
					}
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}

				setPageSize(maxPerPage);

				return datasource;
			}
		};
	}

	public boolean isNovoCadastro(){
		if(model != null){
			if(model.getSituacao() == null){
				return true;
			}
		}
		return false;
	}

	//movido para classe PautaFiscalizacao
	@Deprecated
	public String getPorcentagemConcluida(){
		PautaFiscalizacao pauta = getLazyList().getRowData();
		Double itensFinalizados=0.0;
		for (PautaFiscalizacaoItem item : pauta.getItensPautaFiscalizacao()){
			if(item.getSituacao().equals(SituacaoItemPauta.REALIZADA)){
				itensFinalizados += 1;
			}
		}
		if(itensFinalizados == 0) return "0%";

		Integer totalItens = pauta.getItensPautaFiscalizacao().size();
		return  String.format("%.2f", (itensFinalizados * 100/totalItens)).concat("%");
	}

	//movido para classe PautaFiscalizacao
	@Deprecated
	public String getListPessoasFiscalizadas(){
		PautaFiscalizacao pauta = getLazyList().getRowData();
		String listPessoas="";
		for (PautaFiscalizacaoItem item: pauta.getItensPautaFiscalizacao()){
			listPessoas += item.getPessoaFiscalizada();
		}
		return listPessoas;
	}

	//movido para classe PautaFiscalizacao
	@Deprecated
	public String getListFiscais(){
		PautaFiscalizacao pauta = getLazyList().getRowData();
		String listFiscais="";
		for (PautaFiscalizacaoTecnico tecnico: pauta.getFiscais()){
			listFiscais += tecnico.getTecnico().getNome()+"\r\n";
		}
		return listFiscais;
	}

	//movido para classe PautaFiscalizacao
	@Deprecated
	public String getListMunicipios(){
		PautaFiscalizacao pauta = getLazyList().getRowData();
		String listMunicipios="";
		for (PautaFiscalizacaoMunicipio municipio: pauta.getMunicipios()){
			listMunicipios += municipio.getMunicipio().getNome()+"\r\n";
		}
		return listMunicipios;
	}

	//movido para classe PautaFiscalizacao
	@Deprecated
	public boolean possuiLaudoConstatacao(){
		PautaFiscalizacao pauta = getLazyList().getRowData();
		boolean result = false;
		for (PautaFiscalizacaoItem item: pauta.getItensPautaFiscalizacao()){
			if(item.getLaudoConstatacaoList().size() > 0){
				result = true;
				break;
			}
		}
		return result;
	}

	public List<Municipio> getListMunicipiosDoMS() {
		if( municipiosDoMsList.isEmpty() ){
			municipiosDoMsList = municiopioBO.findAllByEstadoUf("ms");
		}
		return municipiosDoMsList;
	}

	public List<PessoaFisica> listaDeTecnicos() {
		if (fiscaisList.isEmpty()) {
			fiscaisList = tecnicoBO.findAllTecnicosAtivos();
		}
		return fiscaisList;
	}

	//Método refatorado pelo método initListaMapCar();
	@Deprecated
	public void listaDeCar(Pessoa pessoaFiscalizada) {
		if(pessoaFiscalizada != null){
			List<CAR> carList =  pautaCarService.getByPessoa(pessoaFiscalizada, carBO);

			this.pessoaCarListMap.put(pessoaFiscalizada, carList);
		}
	}

	//Método refatorado pelo método getListaNotificacaoMap();
	@Deprecated
	public List<NotificacaoFiscal> listaDeNotificacao(Pessoa pessoaFiscalizada) {
		List<NotificacaoFiscal> notificacaoList = Collections.EMPTY_LIST;
		if(pessoaFiscalizada != null) {
			notificacaoList = pautaNotificacaoService.getByPessoaFiscalizada(pessoaFiscalizada, notificacaoBO);
		}
		return null;
	}

	//Método refatorado pelo método initMapLaudo();
	@Deprecated
	public void listaDeLaudoConstatacao(Pessoa pessoaFiscalizada) {
		if(pessoaFiscalizada != null){
			this.pessoaLaudoListMap.put(pessoaFiscalizada,laudoConstatacaoBO.findAllByPessoaFiscalizada(pessoaFiscalizada));
		}
	}

	//Método refatorado pelo método initMapLicenca();
	@Deprecated
	public void listaDeLicenca(Pessoa pessoaFiscalizada) {

	}

	public void listaDeAutoInfracao(Pessoa pessoaFiscalizada) {
		if(pessoaFiscalizada != null){
			List<AutoInfracao> autoInfracaoList =  pautaAutoInfracaoService.getByPessoa(pessoaFiscalizada, autoInfracaoBO);

			this.pessoaAutoInfracaoListMap.put(pessoaFiscalizada, autoInfracaoList);
		}
	}

	public List<Licenca> initListaLicencaAtivaMap(Pessoa pessoaFiscalizada) {
		List<Licenca> listLicencaBO =licencaBO.findAllByRequerente(pessoaFiscalizada);

		List<Licenca> listLicencaAtivos = new ArrayList<>();
		for(Licenca licensa: listLicencaBO){
			if(Processo.StatusProcesso.Ativo.equals(licensa.getProcesso().getStatusProcesso())){
				listLicencaAtivos.add(licensa);
			}
		}
		return listLicencaAtivos;
	}

	//Método refatorado pelo método getListaLicencaMap();
	@Deprecated
	public List<Licenca> listaLicenciamentoAmbiental(Pessoa pessoaFiscalizada) {
		List<Licenca> listLicenca = pessoaLicencaListMap.get(pessoaFiscalizada);

		if(municipioList.isEmpty())
			return listLicenca;


		return filtraLicensaAmbientalMunicipio(listLicenca);
	}

	public List<CAR> getListaCarMap(Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){
			List<CAR> listCar = pessoaCarListMap.get(pessoaFiscalizada);

			if(municipioList.isEmpty())
				return listCar;
			else
				return filtraCarMunicipio(listCar);

		}
		return null;
	}

	public List<DeclaracaoUso> getListaCeurhMap(Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){

			List<DeclaracaoUso> listCeurh = pessoaCeurhListMap.get(pessoaFiscalizada);

			if(municipioList.isEmpty())
				return listCeurh;
			else
				return filtraCeurhMunicipio(listCeurh);

		}
		return null;
	}
	public List<Licenca> getListaLicencaMap(Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){

			List<Licenca> listLicenca = pessoaLicencaListMap.get(pessoaFiscalizada);

			if(municipioList.isEmpty())
				return listLicenca;
			else
				return filtraLicensaAmbientalMunicipio(listLicenca);

		}
		return null;

	}
	public List<LaudoConstatacao> getListaLaudoMap(Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){

			List<LaudoConstatacao> listLaudo = pessoaLaudoListMap.get(pessoaFiscalizada);

			if(municipioList.isEmpty())
				return listLaudo;
			else
				return filtraLaudoMunicipio(listLaudo);

		}
		return null;
	}
	public List<NotificacaoFiscal> getListaNotificacaoMap(Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){

			List<NotificacaoFiscal> listNotificacao = pautaNotificacaoService.getListaNotificacaoMap(pessoaFiscalizada);

			if(municipioList.isEmpty())
				return listNotificacao;
			else
				return pautaNotificacaoService.filtraNotificacaoMunicipio(municipioList, listNotificacao);

		}
		return null;
	}

	public List<AutoInfracao> getListaAutoInfracao(Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){

			List<AutoInfracao> listAuto = pessoaAutoInfracaoListMap.get(pessoaFiscalizada);

			if(municipioList.isEmpty())
				return listAuto;
			else
				return filtraAutoInfracaoMunicipio(listAuto);

		}
		return null;
	}

	public String formatedUnidade(String unidade) {
		if (unidade.toUpperCase().equals("REAL")) {
			return "R$ ";
		} else {
			return unidade + " ";
		}
	}

	private List<CAR> filtraCarMunicipio(List<CAR> listCar) {
		List<CAR> listFiltroMunicipio = new ArrayList<>();

		if(listCar != null){
			for(Municipio municipio : municipioList){
				for(CAR car : listCar)
					if(municipio.equals(car.getImovel().getMunicipio())){
						listFiltroMunicipio.add(car);
					}
			}
		}
		return listFiltroMunicipio;
	}

	private List<DeclaracaoUso> filtraCeurhMunicipio(List<DeclaracaoUso> listCeurh) {
		List<DeclaracaoUso> listFiltroMunicipio = new ArrayList<>();

		if(listCeurh != null){
			for(Municipio municipio : municipioList){
				for(DeclaracaoUso declaracaoUso : listCeurh) {
					if (municipio.equals(declaracaoUso.getPontoInterferencia().getMunicipioPonto())) {
						listFiltroMunicipio.add(declaracaoUso);
					}
				}
			}
		}
		return listFiltroMunicipio;
	}

	private List<Licenca> filtraLicensaAmbientalMunicipio (List<Licenca> licencaList){
		List<Licenca> listFiltroMunicipio = new ArrayList<>();

		if(licencaList != null){
			for(Municipio municipio : municipioList){
				for(Licenca licenca : licencaList){
					if(licenca.getProcesso().getEmpreendimento().getEmpreendimentoMunicipios().size() > 0){
						Municipio municipioEmpreendimento = licenca.getProcesso().getEmpreendimento().getEmpreendimentoMunicipios().get(0).getMunicipio();
						if(municipio.equals(municipioEmpreendimento)){
							listFiltroMunicipio.add(licenca);
						}
					}
				}
			}
		}
		return listFiltroMunicipio;
	}

	private List<LaudoConstatacao> filtraLaudoMunicipio(List<LaudoConstatacao> listLaudo) {
		List<LaudoConstatacao> listFiltroMunicipio = new ArrayList<>();

		if(listLaudo != null){
			for(Municipio municipio : municipioList){
				for(LaudoConstatacao laudoConstatacao : listLaudo) {
					if (laudoConstatacao.getFiscalizacao() != null && laudoConstatacao.getFiscalizacao().getMunicipio() != null
							&& municipio.equals(laudoConstatacao.getFiscalizacao().getMunicipio())) {
						listFiltroMunicipio.add(laudoConstatacao);
					}
				}
			}
		}
		return listFiltroMunicipio;
	}

	private List<AutoInfracao> filtraAutoInfracaoMunicipio(List<AutoInfracao> listAutoInfracao) {
		List<AutoInfracao> listFiltroMunicipio = new ArrayList<>();

		if(listAutoInfracao != null){
			for(Municipio municipio : municipioList){
				for(AutoInfracao autoInfracao : listAutoInfracao) {
					if (municipio.equals(autoInfracao.getMunicipioLavratura())){
						listFiltroMunicipio.add(autoInfracao);
					}
				}
			}
		}
		return listFiltroMunicipio;
	}

	//Método refatorado pelo método initMapCeurh();
	@Deprecated
    public List<DeclaracaoUso> listaDeCeurh(Pessoa pessoaFiscalizada) {
        List<DeclaracaoUso> listSituacaoCeurh = new ArrayList<>();
        if (pessoaFiscalizada != null) {
            List<DeclaracaoUso> listDeclaracaoUso = ceurhBO.findAllExterno(pessoaFiscalizada);
            for (DeclaracaoUso declaracaoUso : listDeclaracaoUso) {
                if (declaracaoUso.sitacaoDeclaracaoDeUsoValida()) {
                    listSituacaoCeurh.add(declaracaoUso);
                }
            }
            if (municipioList.isEmpty())
                return listSituacaoCeurh;
        }
        return filtraCeurhMunicipio(listSituacaoCeurh);
    }

    //movido para DeclaracaoUso
    @Deprecated
	public boolean sitacaoDeclaracaoDeUsoValida(DeclaracaoUso declaracaoUso) {
		return SituacaoDeclaracaoUso.ENVIADA.equals(declaracaoUso.getSituacao())
                || SituacaoDeclaracaoUso.EM_SOLICITACAO.equals(declaracaoUso.getSituacao())
                || SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA.equals(declaracaoUso.getSituacao())
                || SituacaoDeclaracaoUso.OUTORGADO.equals(declaracaoUso.getSituacao())
                || SituacaoDeclaracaoUso.VALIDADA.equals(declaracaoUso.getSituacao())
                || SituacaoDeclaracaoUso.PENDENTE.equals(declaracaoUso.getSituacao())
                || SituacaoDeclaracaoUso.EM_RETIFICACAO.equals(declaracaoUso.getSituacao());
	}

	//Método refatorado pelo método getListaLaudoMap();
	@Deprecated
	public List<LaudoConstatacao> listaLaudoConstatacao (Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){

			List<LaudoConstatacao> listLaudo = pessoaLaudoListMap.get(pessoaFiscalizada);

			if(municipioList.isEmpty())
				return listLaudo;
			else
				return filtraLaudoMunicipio(listLaudo);

		}
		return null;
	}

	public Municipio getMunicipio() {
		return municipio;
	}

	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}

	public Set<Municipio> getMunicipioList() {
		return municipioList;
	}

	public void setMunicipioList(Set<Municipio> municipioList) {
		this.municipioList = municipioList;
	}

	public void addMunicipioToList(Municipio municipio) {
		if(municipio != null && this.municipioList.size() < MAX_MUNICIPIOS_NA_PAUTA){
			this.municipioList.add(municipio);
		}
	}


	//Refatorado: Foi criado função que retorna lista para cada TAB verificando a lista de municio, caso tenho ja realiza a filtragem.
	@Deprecated
	public void addMunicipioToListAndFiltraItemPauta(Municipio municipio) {
        if (municipio != null) {
			if (municipioList.size() < MAX_MUNICIPIOS_NA_PAUTA) {
                this.municipioList.add(municipio);
                List<PautaFiscalizacaoMunicipio> pautaFiscalizacaoMunicipios = this.model.getMunicipios();
                PautaFiscalizacaoMunicipio pautaFiscalizacaoMunicipio = new PautaFiscalizacaoMunicipio();
                pautaFiscalizacaoMunicipio.setMunicipio(municipio);
                pautaFiscalizacaoMunicipio.setPautaFiscalizacao(model);
                pautaFiscalizacaoMunicipios.add(pautaFiscalizacaoMunicipio);
                filtraCarPorMunicipio();
				filtraCeurhPorMunicipio();
				filtraLaudoPorMunicipio();

				pautaNotificacaoService.filtraNotificacaoPorMunicipio(this.municipioList, this.notificacaoBO);
            } else {
                this.facesUtil.addWarningMessage(null, "Não é possível adicionar mais municípios, quantidade máxima de 10 municípios por pauta");
            }
            this.municipio = null;
        }
    }

    //Refatorado: Criado função que retorna LISTA de CAR e verifica a LISTA de Municipio, fazendo a filtragem caso necessario.
    @Deprecated
	private void filtraCarPorMunicipio() {
		for(Map.Entry<Pessoa, List<CAR>> pessoasListCar : pessoaCarListMap.entrySet()) {
			this.carsSelecionadosList = new ArrayList<>();
			Pessoa pessoa = pessoasListCar.getKey();
			List<CAR> carList = pessoasListCar.getValue();

			if(this.municipioList.isEmpty()) {
				this.carsSelecionadosList = this.pautaCarService.getByPessoa(pessoa, carBO);
			} else {
				for(CAR car : carList){
					for(Municipio municipio : this.municipioList) {
						if(car.getImovel() != null && car.getImovel().getMunicipio() != null
								&& car.getImovel().getMunicipio().equals(municipio)){
							this.carsSelecionadosList.add(car);
						}
					}
				}
			}
			this.pessoaCarListMap.put(pessoa, this.carsSelecionadosList);
		}
	}

	//Refatorado: Criado função que retorna LISTA de CEURH e verifica a LISTA de Municipio, fazendo a filtragem caso necessario.
	@Deprecated
	private void filtraCeurhPorMunicipio() {
		for(Map.Entry<Pessoa, List<DeclaracaoUso>> pessoaLisCeurh : pessoaCeurhListMap.entrySet()) {
			Pessoa pessoa = pessoaLisCeurh.getKey();

			this.ceurhSelecionadosList = new ArrayList<>();
			this.ceurhSelecionadosList = this.listaDeCeurh(pessoa);

			this.pessoaCeurhListMap.put(pessoa, this.ceurhSelecionadosList);
		}
	}

	//Refatorado: Criado função que retorna LISTA de LAUDO e verifica a LISTA de Municipio, fazendo a filtragem caso necessario.
	@Deprecated
	public void filtraLaudoPorMunicipio (){
		for(Map.Entry<Pessoa, List<LaudoConstatacao>> pessoaLaudoMap : pessoaLaudoListMap.entrySet()) {
			this.laudoSelecionadosList= new ArrayList<>();
			Pessoa pessoa = pessoaLaudoMap.getKey();
			List<LaudoConstatacao> laudoList = pessoaLaudoMap.getValue();

			if(this.municipioList.isEmpty()) {
				this.laudoSelecionadosList = laudoConstatacaoBO.findAllByPessoaFiscalizada(pessoa);
			} else {
				for(LaudoConstatacao laudoConstatacao : laudoList){
					for(Municipio municipio : this.municipioList) {
						if(laudoConstatacao.getFiscalizacao() != null && laudoConstatacao.getFiscalizacao().getMunicipio() != null
								&& laudoConstatacao.getFiscalizacao().getMunicipio().equals(municipio)){
							this.laudoSelecionadosList.add(laudoConstatacao);
						}
					}
				}
			}
			this.pessoaLaudoListMap.put(pessoa, this.laudoSelecionadosList
			);
		}
	}

	public void removeMunicipioFromList(Municipio municipio) {
		if (municipio != null && municipioList.size() > 0) {
			this.municipioList.remove(municipio);
		}

		/**
		 * Chamada de Função comentada, pois foi refatorado as filtragem por municipio (EM TESTE...)
		 * this.filtraCarPorMunicipio();
		 * this.filtraCeurhPorMunicipio();
		 */
	}

	public void addTecnicoToList(PessoaFisica tecnico) {
		if (tecnico != null) {
			this.tecnicoSet.add(tecnico);
			this.tecnico = null;
		}
	}

	public void removeTecnicoFromList(PessoaFisica tecnico) {
		if (tecnico != null && tecnicoSet.size() > 0) {
			this.tecnicoSet.remove(tecnico);
		}
	}

	public void addPessoaToList(Pessoa pessoaFiscalizada) {
		if (pessoaFiscalizada != null && !this.pessoaFiscalizadaList.contains(pessoaFiscalizada)) {
			this.pessoaFiscalizadaList.add(pessoaFiscalizada);
			this.pessoaCarListMap.put(pessoaFiscalizada, new ArrayList<CAR>());
			this.pessoaCeurhListMap.put(pessoaFiscalizada, new ArrayList<DeclaracaoUso>());
			this.pessoaLaudoListMap.put(pessoaFiscalizada, new ArrayList<LaudoConstatacao>());
		}
	}

	public void removePessoaFiscalizadaFromList() {
		Pessoa pessoaFiscalizada = indexAcordionPessoa != -1? getPessoaFiscalizadaList().get(indexAcordionPessoa)  : null;
		if (pessoaFiscalizada != null && pessoaFiscalizadaList.size() > 0) {
			removeItensMapSelecionadoPorPessoa(pessoaFiscalizada);
			this.pessoaFiscalizadaList.remove(pessoaFiscalizada);
			this.indexAcordionPessoa = -1;
			this.pessoaFiscalizada = null;
		}
	}
	public void cancelaRemocaoPessoaFiscalizada(){
		this.pessoaFiscalizada = null;
	}

	public Set<PessoaFisica> getTecnicoSet() {
		return tecnicoSet;
	}

	public void setTecnicoSet(Set<PessoaFisica> tecnicoSet) {
		this.tecnicoSet = tecnicoSet;
	}

	public PessoaFisica getTecnico() {
		return tecnico;
	}

	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}

	public Pessoa getPessoaFiscalizada() {
		if(indexAcordionPessoa != -1 )
			return pessoaFiscalizadaList.get(indexAcordionPessoa);

		return null;
	}

	public void setPessoaFiscalizada(Pessoa pessoaFiscalizada) {
		this.pessoaFiscalizada = pessoaFiscalizada;
		this.addPessoaToList(pessoaFiscalizada);
		//this.listaDeCar(pessoaFiscalizada);
		//this.listaDeLaudoConstatacao(pessoaFiscalizada);
		List<DeclaracaoUso> declaracaoUsos = this.listaDeCeurh(pessoaFiscalizada);
		//this.pessoaCeurhListMap.put(pessoaFiscalizada,declaracaoUsos);
		//this.listaDeLicenca(pessoaFiscalizada);
		this.listaDeAutoInfracao(pessoaFiscalizada);

		this.initTodosMapsPessoaFiscalizada(pessoaFiscalizada);
		this.pessoaFiscalizada.getObservacaoItemPauta();
		this.pessoaFiscalizada = null;
	}
	public void initTodosMapsPessoaFiscalizada(Pessoa pessoaFiscalizada){
		initListaMapCar(pessoaFiscalizada);
		initMapCeurh(pessoaFiscalizada);
		initMapLicenca(pessoaFiscalizada);
		initMapLaudo(pessoaFiscalizada);
		initMapNotificacao(pessoaFiscalizada);
	}
	public void initListaMapCar(Pessoa pessoaFiscalizada) {
		if(pessoaFiscalizada != null){
			List<CAR> carList =  pautaCarService.getByPessoa(pessoaFiscalizada, carBO);

			this.pessoaCarListMap.put(pessoaFiscalizada, carList);
		}
	}
	public void initMapCeurh(Pessoa pessoaFiscalizada) {

		if (pessoaFiscalizada != null) {

			List<DeclaracaoUso> listSituacaoCeurh = new ArrayList<>();
			List<DeclaracaoUso> listDeclaracaoUso = ceurhBO.findAllExterno(pessoaFiscalizada);

			for (DeclaracaoUso declaracaoUso : listDeclaracaoUso) {
				if (declaracaoUso.sitacaoDeclaracaoDeUsoValida()) {
					listSituacaoCeurh.add(declaracaoUso);
				}
			}
			this.pessoaCeurhListMap.put(pessoaFiscalizada,listSituacaoCeurh);
		}
	}
	public void initMapLicenca(Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){

			List<Licenca> listLicencaBO =licencaBO.findAllByRequerente(pessoaFiscalizada);
			List<Licenca> listLicencaAtivos = new ArrayList<>();

			for(Licenca licensa: listLicencaBO){
				if(Processo.StatusProcesso.Ativo.equals(licensa.getProcesso().getStatusProcesso())){
					listLicencaAtivos.add(licensa);
				}
			}
			this.pessoaLicencaListMap.put(pessoaFiscalizada,listLicencaAtivos);
		}
	}

	public void initMapLaudo(Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){
			this.pessoaLaudoListMap.put(pessoaFiscalizada,laudoConstatacaoBO.findAllByPessoaFiscalizada(pessoaFiscalizada));
		}
	}

	public void initMapNotificacao(Pessoa pessoaFiscalizada) {

		if(pessoaFiscalizada != null){
			this.pautaNotificacaoService.initMapPessoaFiscalizada(pessoaFiscalizada, notificacaoBO);
		}
	}

	public void setPessoaSerRemovida(Pessoa pessoaFiscalizada) {
		this.pessoaFiscalizada = pessoaFiscalizada;
	}

	public List<Pessoa> getPessoaFiscalizadaList() {
		List<Pessoa> tempList = new ArrayList<>();
		tempList.addAll(pessoaFiscalizadaList);
		return tempList;
	}

	public String formatTipoEmpreendimento(String tipoEmpreendimento){
		if(tipoEmpreendimento.length() > MAX_LETRA_TIPO_EMPREENDIMENTO){
			return tipoEmpreendimento.substring(0,MAX_LETRA_TIPO_EMPREENDIMENTO);
		}
		return tipoEmpreendimento;
	}

	public boolean isViewEdit() {
		return this.viewEdit;
	}

	public boolean getIsPesquisa() {
		return isPesquisa;
	}

	public void setPesquisa(boolean isPesquisa) {
		this.isPesquisa = isPesquisa;
	}

	public Pessoa getPessoaLoggedIn() {
		return (Pessoa) pessoaLoggedIn;
	}

	private DeclaracaoUso declaracaoUso = new DeclaracaoUso();

	public DeclaracaoUso getDeclaracaoUso() {
		return declaracaoUso;
	}

	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}

	public void adicionarItensAPauta() {
		this.adicionarCarAPauta();
		this.adicionarCeurhAPauta();
        this.adicionarLicencaAPauta();
        this.adicionarLaudoAPauta();
		this.adicionarAutoInfracaoAPauta();
		this.pautaNotificacaoService.adicionarNotificacaoAPauta();
	}

	private void adicionarCeurhAPauta() {
		for(Map.Entry<Pessoa, List<DeclaracaoUso>> pessoasListCeurrh : pessoaCeurhListMap.entrySet()) {
			this.ceurhSelecionadosList = new ArrayList<>();
			Pessoa pessoa = pessoasListCeurrh.getKey();
			List<DeclaracaoUso> declaracaoUsoList = pessoasListCeurrh.getValue();

			for(DeclaracaoUso declaracaoUso : declaracaoUsoList){
				if(declaracaoUso.isAdicionadoAPauta() && !this.ceurhSelecionadosList.contains(declaracaoUso)){
					this.ceurhSelecionadosList.add(declaracaoUso);
				}
			}
			if(!this.ceurhSelecionadosList.isEmpty())
				this.pessoaCeurhListMapSelecionadas.put(pessoa, this.ceurhSelecionadosList);
			else
				this.pessoaCeurhListMapSelecionadas.remove(pessoa);
		}
	}

	private void adicionarLaudoAPauta() {

		for(Map.Entry<Pessoa, List<LaudoConstatacao>> pessoasListLaudo : pessoaLaudoListMap.entrySet()) {
			Pessoa pessoa = pessoasListLaudo.getKey();
			List<LaudoConstatacao> laudoList = pessoasListLaudo.getValue();

			List<LaudoConstatacao> laudosSelecionado = new ArrayList<>();
			for(LaudoConstatacao laudoConstatacao : laudoList){
				if(laudoConstatacao.isAdicionadoAPauta() && !this.laudoSelecionadosList.contains(laudoConstatacao)){
					laudosSelecionado.add(laudoConstatacao);
				}
			}
			if(!laudosSelecionado.isEmpty())
				this.pessoaLaudoListMapSelecionadas.put(pessoa, laudosSelecionado);
			else
				this.pessoaLaudoListMapSelecionadas.remove(pessoa);
		}
	}

	private void adicionarCarAPauta() {
		for(Map.Entry<Pessoa, List<CAR>> pessoasListCar : pessoaCarListMap.entrySet()) {
			this.carsSelecionadosList = new ArrayList<>();
			Pessoa pessoa = pessoasListCar.getKey();
			List<CAR> carList = pessoasListCar.getValue();

			this.pessoaCarListMapSelecionadas.remove(pessoa);

			for(CAR car : carList){
				if(car.isAdicionadoAPauta() && !this.carsSelecionadosList.contains(car)){
					this.carsSelecionadosList.add(car);
				}
			}
			if(!this.carsSelecionadosList.isEmpty())
				this.pessoaCarListMapSelecionadas.put(pessoa, this.carsSelecionadosList);


		}
	}
	public void adicionarLicencaAPauta() {
		for(Map.Entry<Pessoa, List<Licenca>> pessoasListLicenca : pessoaLicencaListMap.entrySet()) {

			Pessoa pessoa = pessoasListLicenca.getKey();
			List<Licenca> licencaList = pessoasListLicenca.getValue();

			List<Licenca> licencasSelecionadasList = new ArrayList<>();
			for(Licenca licenca : licencaList){
				if(licenca.isAdicionadoAPauta() ){
					licencasSelecionadasList.add(licenca);
				}
			}
			if(!licencasSelecionadasList.isEmpty())
				this.pessoaLicencaListMapSelecionadas.put(pessoa, licencasSelecionadasList);
			else
				this.pessoaLicencaListMapSelecionadas.remove(pessoa);
		}
	}
	public void adicionarAutoInfracaoAPauta() {
		for(Map.Entry<Pessoa, List<AutoInfracao>> pessoasListAutoInfracao : pessoaAutoInfracaoListMap.entrySet()) {

			Pessoa pessoa = pessoasListAutoInfracao.getKey();
			List<AutoInfracao> autoInfracaoList = pessoasListAutoInfracao.getValue();

			List<AutoInfracao> autosSelecionadasList = new ArrayList<>();
			for(AutoInfracao auto : autoInfracaoList){
				if(auto.isAdicionadoAPauta() ){
					autosSelecionadasList.add(auto);
				}
			}
			if(!autosSelecionadasList.isEmpty())
				this.pessoaAutoInfracaoListMapSelecionadas.put(pessoa, autosSelecionadasList);
			else
				this.pessoaAutoInfracaoListMapSelecionadas.remove(pessoa);
		}
	}
	/*
	Função para auxiliar no nome do botão se: 'Adicionar' ou: 'Atualizar'
	 */
	public boolean possuiItemAdicionadoPauta(){

		if(pessoaCarListMapSelecionadas != null && !pessoaCarListMapSelecionadas.isEmpty())
			return true;

		if(pessoaLicencaListMapSelecionadas != null && !pessoaLicencaListMapSelecionadas.isEmpty())
			return true;

		if(pessoaLaudoListMapSelecionadas != null && !pessoaLaudoListMapSelecionadas.isEmpty())
			return true;

		if(pessoaCeurhListMapSelecionadas != null && !pessoaCeurhListMapSelecionadas.isEmpty())
			return true;

		if(pessoaAutoInfracaoListMapSelecionadas != null && !pessoaAutoInfracaoListMapSelecionadas.isEmpty())
			return true;

		if(pautaNotificacaoService.existeItemAdicionadoAPauta())
			return true;

		if(verificaObservacao())
			return true;

		return false;
	}
	/*
	Função para auxiliar na img que mostra se tem item adicionado na pauta da pessoa
	 */
	public boolean possuiItemAdicionadoPauta(Pessoa pessoa){
		if(pessoa != null){
			List<CAR>listCarSelecionados = pessoaCarListMapSelecionadas.get(pessoa);
			List<Licenca>listLicencaSelecionados = pessoaLicencaListMapSelecionadas.get(pessoa);
			List<DeclaracaoUso>listDeclaracaoUsoSelecionados = pessoaCeurhListMapSelecionadas.get(pessoa);
			List<LaudoConstatacao>listLaudosSelecionados = pessoaLaudoListMapSelecionadas.get(pessoa);
			List<AutoInfracao>listAutoInfracaoSelecionados = pessoaAutoInfracaoListMapSelecionadas.get(pessoa);

			if(listCarSelecionados != null && !listCarSelecionados.isEmpty() )
				return true;

			if(listLicencaSelecionados != null && !listLicencaSelecionados.isEmpty() )
				return true;

			if(listDeclaracaoUsoSelecionados != null && !listDeclaracaoUsoSelecionados.isEmpty() )
				return true;

			if(listLaudosSelecionados != null && !listLaudosSelecionados.isEmpty() )
				return true;

			if(this.pautaNotificacaoService.existeItemAdicionadoAPautaNaPessoaFiscalizada(pessoa))
				return true;

			if(listAutoInfracaoSelecionados != null && !listAutoInfracaoSelecionados.isEmpty() )
				return true;

			if(pessoa != null && pessoa.getObservacaoItemPauta() !="")
				return true;

			return false;
		}
		return false;
	}

	public Map<Pessoa, List<CAR>> getPessoaCarListMap() {
		return pessoaCarListMap;
	}

	public void setPessoaCarListMap(Map<Pessoa, List<CAR>> pessoaCarListMap) {
		this.pessoaCarListMap = pessoaCarListMap;
	}

	public Map<Pessoa, List<CAR>> getPessoaCarListMapSelecionadas() {
		return pessoaCarListMapSelecionadas;
	}

	public void setPessoaCarListMapSelecionadas(Map<Pessoa, List<CAR>> pessoaCarListMapSelecionadas) {
		this.pessoaCarListMapSelecionadas = pessoaCarListMapSelecionadas;
	}

	public Map<Pessoa, List<DeclaracaoUso>> getPessoaCeurhListMap() {
		return pessoaCeurhListMap;
	}

	public void setPessoaCeurhListMap(Map<Pessoa, List<DeclaracaoUso>> pessoaCeurhListMap) {
		this.pessoaCeurhListMap = pessoaCeurhListMap;
	}

	public Map<Pessoa, List<DeclaracaoUso>> getPessoaCeurhListMapSelecionadas() {
		return pessoaCeurhListMapSelecionadas;
	}

	public void setPessoaCeurhListMapSelecionadas(Map<Pessoa, List<DeclaracaoUso>> pessoaCeurhListMapSelecionadas) {
		this.pessoaCeurhListMapSelecionadas = pessoaCeurhListMapSelecionadas;
	}

	public Map<Pessoa, List<LaudoConstatacao>> getPessoaLaudoListMap() {
		return pessoaLaudoListMap;
	}

	public void setPessoaLaudoListMap(Map<Pessoa, List<LaudoConstatacao>> pessoaLaudoListMap) {
		this.pessoaLaudoListMap = pessoaLaudoListMap;
	}

	public Map<Pessoa, List<LaudoConstatacao>> getPessoaLaudoListMapSelecionadas() {
		return pessoaLaudoListMapSelecionadas;
	}

	public void setPessoaLaudoListMapSelecionadas(Map<Pessoa, List<LaudoConstatacao>> pessoaLaudoListMapSelecionadas) {
		this.pessoaLaudoListMapSelecionadas = pessoaLaudoListMapSelecionadas;
	}

	//movido para AutoInfracao
	@Deprecated
	public Double getValorTotalMulta(AutoInfracao autoInfracao) {
		if (autoInfracao != null && autoInfracao.getValorMultaAtual() != null
				&& autoInfracao.getValorMultaAtual() > 0.00) {
			return autoInfracao.getValorMultaAtual();
		} else
			return autoInfracao.getValorMulta();
	}

	public Map<Pessoa, List<NotificacaoFiscal>> getPessoaNotificacaoListMap() {
		return pautaNotificacaoService.getPessoaNotificacaoListMap();
	}

	public boolean verificaObservacao(){
		for(Pessoa pessoa : pessoaFiscalizadaList){
			if(pessoa.getObservacaoItemPauta() != ""){
				return true;
			}
		}
		return false;
	}
	public Map<Pessoa, List<PautaFiscalizacaoItemAnexo>> getPessoaAnexoListMap() {
		return pessoaAnexoListMap;
	}

	public PautaFiscalizacaoItemAnexo getAnexoSelecionado() {
		return anexoSelecionado;
	}

	public void setAnexoSelecionado(PautaFiscalizacaoItemAnexo anexoSelecionado) {
		this.anexoSelecionado = anexoSelecionado;
	}

	public void removeUploadedFile() throws SGIException {
		Pessoa pessoa = this.getPessoaFiscalizadaList().get(indexAcordionPessoa);
		if (anexoSelecionado != null
				&& this.pessoaAnexoListMap.get(pessoa).contains(anexoSelecionado)) {

			uploadMB.removeFile(anexoSelecionado.getArquivo());

			this.pessoaAnexoListMap.get(pessoa).remove(anexoSelecionado);
			List<PautaFiscalizacaoItemAnexo> listAnexo = this.pessoaAnexoListMap.get(pessoa);
			if(!listAnexo.isEmpty())
				this.pessoaAnexoListMap.put(pessoa, listAnexo);
			else
				this.pessoaAnexoListMap.remove(pessoa);

		}
	}
	public void uploadArquivos(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			if (this.pessoaAnexoListMap != null) {
				Pessoa pessoa = this.getPessoaFiscalizadaList().get(indexAcordionPessoa);
				List<PautaFiscalizacaoItemAnexo> anexosItemPauta = this.pessoaAnexoListMap.get(pessoa);

				if(anexosItemPauta == null)
					anexosItemPauta = new ArrayList<>();

				PautaFiscalizacaoItemAnexo newAnexoItemPauta = new PautaFiscalizacaoItemAnexo();
				newAnexoItemPauta.setNomeArquivo(event.getFile().getFileName());
				newAnexoItemPauta.setArquivo(uploadMB.doUpload(event));
				anexosItemPauta.add(newAnexoItemPauta);
				this.pessoaAnexoListMap.put(pessoa, anexosItemPauta);
			}
		}
	}
	public void dialogUploadView(PautaFiscalizacaoItemAnexo anexo) {
		this.anexoSelecionado = anexo;
	}
	public List<PautaFiscalizacaoItemAnexo> getListaAnexos(Pessoa pessoaFiscalizada){
		return pessoaAnexoListMap.get(pessoaFiscalizada);
	}
	public int getIndexAcordionPessoa() {
		// Codigo foi comentado e não retirado, pois pode ser necessário posteriormente (EM TESTE)
//		if (indexAcordionPessoa > -1) {
//			RequestContext.getCurrentInstance().execute("principal:atualizarTodosProcessos");
//		}
		return indexAcordionPessoa;
	}

	public void setIndexAcordionPessoa(int indexAcordionPessoa) {
		this.indexAcordionPessoa = indexAcordionPessoa;
	}

	public void validarEnvioPautaMovel() {
		if (model == null || !model.isPersistent()) {

			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");

		} else if (!SituacaoPauta.EM_ELABORACAO.equals(model.getSituacao())
				&& !SituacaoPauta.AGUARDANDO_RECEBIMENTO_NA_FISCALIZACAO_MOVEL.equals(this.model.getSituacao())) {

			this.facesUtil
					.addWarningMessage(
							null,
							"Situação da Pauta não permitida enviar para a fiscalização móvel.");

		}else {
			if(SituacaoPauta.AGUARDANDO_RECEBIMENTO_NA_FISCALIZACAO_MOVEL.equals(this.model.getSituacao()))
				model.setSituacao(SituacaoPauta.EM_ELABORACAO);
			else
				model.setSituacao(SituacaoPauta.AGUARDANDO_RECEBIMENTO_NA_FISCALIZACAO_MOVEL);

			atualizaEnvioPautaMovel();
		}
	}
	public String verificaNomeEnvioPauta(){
		if(this.model != null && SituacaoPauta.AGUARDANDO_RECEBIMENTO_NA_FISCALIZACAO_MOVEL.equals(this.model.getSituacao())){
			return "Cancelar o envio para a Fiscalização Móvel";
		}
		return "Enviar para Fiscalização Móvel";
	}
	public void atualizaEnvioPautaMovel(){
		try {
			pautaFiscalizacaoBO.save(model);
			exibeMsgAposEnvio();
			this.model = null;
		}catch (Exception e){
			this.facesUtil.addErrorMessage(null, e.getMessage());
		}
	}

	public void exibeMsgAposEnvio(){
		String message = "Envio da pauta para a fiscalização móvel cancelada com sucesso.";

		if(SituacaoPauta.AGUARDANDO_RECEBIMENTO_NA_FISCALIZACAO_MOVEL.equals(this.model.getSituacao()))
			message = "Pauta enviada para a fiscalização móvel com sucesso.";

		this.facesUtil.addInfoMessage(null, message);
	}
	public void onTabAccordionClose(){
		this.indexAcordionPessoa = -1;
		this.pessoaFiscalizada = null;
	}

	public Pessoa getResponsavel() {
		return responsavel;
	}

	public void setResponsavel(Pessoa responsavel) {
		this.responsavel = responsavel;
	}

	public void clearCache() {
		cache.clearCache();
	}
}