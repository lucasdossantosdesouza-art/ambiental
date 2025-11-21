package br.gov.ms.imasul.siriema.mb;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.AreaImovelLicenciamentoBO;
import br.gov.ms.imasul.siriema.bo.ProjecaoBO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.FileSystemUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.IImovelBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.entity.CartorioImovel;
import br.gov.ms.imasul.siriema.entity.EmpreendimentoImovel;
import br.gov.ms.imasul.siriema.entity.Estado;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaImovel;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.UploadUtil;


/**
 *
 */
@Named
@ConversationScoped
public class ImovelMB extends BaseMB<Imovel> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private PessoaImovel pessoaImovel = new PessoaImovel();

	private List<PessoaImovel> pessoaImoveis = new ArrayList<PessoaImovel>();

	private CartorioImovel cartorioImovel = new CartorioImovel();

	private Estado cartorioEstado;

	private List<CartorioImovel> cartorioImoveis = new ArrayList<CartorioImovel>();

	private TipoIdentificacaoPessoa tipoPessoa;
	
	private EmpreendimentoImovel empreendimentoImovel = new EmpreendimentoImovel();

	private Imovel imovelSelected = new Imovel();

	private UploadedFile shapeFileSHP;
	private UploadedFile shapeFileDBF;
	private UploadedFile shapeFileSHX;
	
	private Integer id=0;

	private boolean validarShapeFile;

	private Map<ClasseAreaImovel, AreaImovelLicenciamento> feicoes = new HashMap<ClasseAreaImovel, AreaImovelLicenciamento>();

	private boolean terminouProcessamento;

	private boolean possuiClasseNoGrupoApp;

	private Integer imovelId;

	@EJB
	private IPessoaBO pessoaBO;

	@EJB
	private IImovelBO imovelBO;

	@Inject
	private SearchPessoaMB searchPessoaMB;

	private Pessoa proprietario;

	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;

	@Inject
	private SecurityMB security;

	@Inject
	private br.com.nexen.florestal.bo.ImovelBO imovelProxy;

	@Inject
	ProjecaoBO projecaoBO;

	@Inject
	UploadMB uploadMB;

	@Inject
	UploadUtil uploadUtil;

	@EJB
	private AreaImovelLicenciamentoBO areaImovelLicenciamentoBO;


	public ImovelMB() {
		orderListBy = "nome";
	}
	
	public void setId(Integer id){
		this.id = id;
		this.model = imovelBO.findById(Imovel.class, id);
		if(model != null && model.isPersistent()){
			setupModel();
		}
	}

	public Integer getId(){
		return this.id;
	}
	
	@Override
	public String viewNew() {
		endConversation();
		beginConversation();
		model = new Imovel();
		model.setVersao(1);
		resetPessoaImovel();
		return super.viewNew();
	}

	private void resetPessoaImovel(){
		if(pessoaImovel==null){
			pessoaImovel = new PessoaImovel();
		}
		// Define a pessoa logada como proprietário inicial do imóvel
		if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
			pessoaImovel.setPessoa((Pessoa)pessoaLoggedIn);
		}
	}
	
	@Override
	public String viewEdit() {
		if(model != null && model.isPersistent()){
			// verifica, caso esteja no ambiente externo, se o imovel pode ou nao ser editado
			if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
				String msg = imovelProxy.podeEditar(this.model.getId());
				if(msg!=null){
					facesUtil.addWarningMessage(null, msg);
					return null;
				}
			}
			setupModel();
		}
		return super.viewEdit();
	}

	@Override
	public String viewDetail() {
		if(model != null && model.isPersistent()){
			imovelId = model.getId();
			setupModel();
		}
		return super.viewDetail();
	}

	public Boolean isBrasil() {
		if (model.getPais() != null && model.getPais().getNome().equals("BRASIL")) {
			return true;
		}
		return false;
	}

	@Override
	public String save() {
		try {
			if(model.getPessoaImoveis().isEmpty()){
				validacaoUtil.assertRequired(pessoaImovel.getRelacaoPosse(), "Relação de Posse - Preenchimento obrigatório");
				resetPessoaImovel();
			} 
			if (!validacaoUtil.isValid()) return null;
			handleUpload();
			if(model.getId() !=null){
				try{
					processaGeorreferenciamento();
				}catch (Exception e){
					throw new SGIException(e.getMessage());
				}
			}
			model = imovelBO.save(model, pessoaImoveis, cartorioImoveis, feicoes.values());
			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}

	public void addPessoaImovel() {
		validacaoUtil
			.assertRequired(pessoaImovel.getPessoa(), "Proprietário - Preenchimento obrigatório")
			.assertRequired(pessoaImovel.getRelacaoPosse(), "Relação de Posse - Preenchimento obrigatório");
		if (!validacaoUtil.isValid()) {return;}
		
		try{
			imovelBO.validateAddPessoaImovel(pessoaImovel, model.getPessoaImoveis());
			model.getPessoaImoveis().add(pessoaImovel);
			pessoaImovel = new PessoaImovel();
			searchPessoaMB.setPessoaFisica(null);
			searchPessoaMB.setPessoaJuridica(null);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public void deletePessoaImovel(PessoaImovel pessoaImovel) {
		for (PessoaImovel pessoaImovel1: model.getPessoaImoveis()) {
			if(pessoaImovel1.equals( pessoaImovel )){
				pessoaImovel1.setDelete( true );
			}
		}

		resetPessoaImovel();
	}

	public void handleSelectProprietario(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			pessoaImovel.setPessoa((PessoaFisica) event.getObject());
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar o representante.");
		}
	}

	public void addCartorioImovel() {
		validacaoUtil
			.assertRequired(cartorioImovel.getTipoCartorio(), "Tipo de Cartório - Preenchimento obrigatório")
			.assertRequired(cartorioImovel.getCartorio(), "Nome do Cartório - Preenchimento obrigatório")
			.assertRequired(cartorioImovel.getMunicipioComarca(), "Município da Comarca - Preenchimento obrigatório")
			.assertRequired(cartorioImovel.getNumero(), "Matrícula/Registro - Preenchimento obrigatório")
			.assertRequired(cartorioImovel.getLivro(), "Livro - Preenchimento obrigatório")
			.assertRequired(cartorioImovel.getFolha(), "Folha - Preenchimento obrigatório")
			.assertRequired(cartorioImovel.getAreaTotalDocumentada(), "Área Total Documentada - Preenchimento obrigatório");

		if (!validacaoUtil.isValid()) return;

		model.getCartorioImoveis().add(cartorioImovel);
		cartorioImovel = new CartorioImovel();
	}

	public void deleteCartorioImovel(CartorioImovel cartorioImovel) {
		for (CartorioImovel cartorioImovel1: model.getCartorioImoveis()) {
			if(cartorioImovel1.equals( cartorioImovel )){
				cartorioImovel1.setDelete( true );
			}
		}
	}
	
	/**
	 * Método para a Edição de Notas
	 */
	public void editCartorioImovel(CartorioImovel cartorioImovel){
		this.cartorioImovel = cartorioImovel;
		cartorioEstado = cartorioImovel.getMunicipioComarca().getEstado();
	}
	
	public void novoCartorioImovel(){
		this.cartorioImovel = new CartorioImovel();
	}

	public PessoaImovel getPessoaImovel() {
		return pessoaImovel;
	}

	public void setPessoaImovel(PessoaImovel pessoaImovel) {
		this.pessoaImovel = pessoaImovel;
	}

	public List<PessoaImovel> getPessoaImoveis() {
		return pessoaImoveis;
	}

	public void setPessoaImoveis(List<PessoaImovel> pessoaImoveis) {
		this.pessoaImoveis = pessoaImoveis;
	}

	public CartorioImovel getCartorioImovel() {
		return cartorioImovel;
	}

	public void setCartorioImovel(CartorioImovel cartorioImovel) {
		this.cartorioImovel = cartorioImovel;
	}

	public List<CartorioImovel> getCartorioImoveis() {
		return cartorioImoveis;
	}

	public void setCartorioImoveis(List<CartorioImovel> cartorioImoveis) {
		this.cartorioImoveis = cartorioImoveis;
	}

	/**
	 * Método para inicialização das variáveis, carregando seus valores a partir do model.
	 */
	private void setupModel(){
		cartorioImoveis = imovelBO.getCartorioImoveis(model);
		pessoaImoveis = imovelBO.getPessoaImoveis(model);
		feicoes = areaImovelLicenciamentoBO.convertListAreaImovelLicenciamentoByImovelToMapClasseAndAreaImovelLicenciamento(model);
	}


	public UploadedFile getShapeFileSHP() {
		return shapeFileSHP;
	}

	public void setShapeFileSHP(UploadedFile shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	public UploadedFile getShapeFileDBF() {
		return shapeFileDBF;
	}

	public void setShapeFileDBF(UploadedFile shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	public UploadedFile getShapeFileSHX() {
		return shapeFileSHX;
	}

	public void setShapeFileSHX(UploadedFile shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	public TipoIdentificacaoPessoa getTipoPessoa() {
		return tipoPessoa;
	}

	public void setTipoPessoa(TipoIdentificacaoPessoa tipoPessoa) {
		this.tipoPessoa = tipoPessoa;
	}

	public EmpreendimentoImovel getEmpreendimentoImovel() {
		return empreendimentoImovel;
	}

	public void setEmpreendimentoImovel(EmpreendimentoImovel empreendimentoImovel) {
		this.empreendimentoImovel = empreendimentoImovel;
	}

	public Imovel getImovelSelected() {
		return imovelSelected;
	}

	public void setImovelSelected(Imovel imovelSelected) {
		this.imovelSelected = imovelSelected;
	}

	/**
	 * @return the cartorioEstado
	 */
	public Estado getCartorioEstado() {
		return cartorioEstado;
	}

	/**
	 * @param cartorioEstado the cartorioEstado to set
	 */
	public void setCartorioEstado(Estado cartorioEstado) {
		this.cartorioEstado = cartorioEstado;
	}
	
	@Override
	public void loadList() {
		if (security.getProfile().equals(TipoPessoa.TECNICO)) {
			list = imovelBO.findAllSemCAR();
		} else {
			list = imovelBO.findAllByPessoaSemCar((Pessoa)pessoaLoggedIn);
		}
	}
	
	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<Imovel>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<Imovel> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
				
				if (security.getProfile().equals(TipoPessoa.TECNICO)) {
					datasource = imovelBO.findAllSemCAR(
											new DefaultSorting().sort(sortField, sortOrder.name()),
											new DefaultPaging(startingAt, maxPerPage));
					if (getRowCount() == 0) {
						setRowCount(imovelBO.countAllSemCAR().intValue());
					}
				} else {
					datasource = imovelBO.findAllByPessoaSemCar((Pessoa)pessoaLoggedIn, new DefaultPaging(startingAt, maxPerPage));
					if (getRowCount() == 0) {
						setRowCount(imovelBO.countAllByPessoaSemCar((Pessoa)pessoaLoggedIn).intValue());
					}
				}
				
				setPageSize(maxPerPage);
				return datasource;
			}
		};
	}

	public IPessoa getPessoaLoggedIn() {
		return pessoaLoggedIn;
	}
	
	@Override
	public String viewFilter() {
		if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
			filters.put("pessoa:IN:PessoaImovel:imovel:pessoa", pessoaLoggedIn);
		}
		return super.viewFilter();
	}
	
	@Override
	public void clearFilters() {
		super.clearFilters();
		
		if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
			filters.put("pessoa:IN:PessoaImovel:imovel:pessoa", pessoaLoggedIn);
		}
	}
	
	public void searchListCAR() {
		if (!filters.isEmpty() ) {
			if (!filters.containsKey("documento")) {
				this.facesUtil.addWarningMessage("componentMessages", "Número de Identificação da Pessoa - Preenchimento Obrigatório.");
				return;
			} 
			
			Pessoa representado = pessoaBO.findByDocumento(filters.get("documento").toString());
			if (representado == null) {
				this.facesUtil.addWarningMessage("componentMessages", "A pessoa informada para a consulta não foi encontrada.");
				return;
			}
			
			List<Pessoa> representantes = pessoaBO.getRepresentantes(representado);
			if (!representantes.contains((Pessoa)pessoaLoggedIn)) {
				this.facesUtil.addWarningMessage("componentMessages", "Você não está identificado como Procurador ou Representante Legal desta Pessoa.");
				return;
			}

			try {
				list = listByProprietarioCAR(representado);
				filters.clear();
			} catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
			}
		}
	}
	
	@Override
	public void searchList() {
		if (!filters.isEmpty()) {
			try {
				list = imovelBO.findFiltered(Imovel.class, filters, orderListBy);
				filters.clear();
			} catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
			}
		}
	}

	public List<Imovel> getListByProprietario() {
		try {
			return imovelBO.findAllByPessoaSemCar(security.getLoggedIn());
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return null;
	}
	
	public List<Imovel> getListByProprietarioCAR() {
		return listByProprietarioCAR(security.getLoggedIn());
	}

	public List<Imovel> listByProprietarioCAR(Pessoa pessoa){
		try {
			//Alterado para trazer Imoveis que possuem CAR.
			//return imovelBO.findAllByPessoaSemCarSelecao(pessoa);
			return imovelBO.findAllByPessoa(pessoa);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return null;
	}
	
	@Override
	public String lazySearch() {
		if(searchPessoaMB.getAutoCompleteSelected() != null){
			filters.put("pessoa:IN:PessoaEmpreendimento:empreendimento:pessoa", searchPessoaMB.getAutoCompleteSelected());
		}
		return super.lazySearch();
	}
	
	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(Imovel.class, imovelBO, filters);
		}
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public String search() {
		if (!filters.isEmpty()) {
			beginConversation();

			try {
				list = imovelBO.findFiltered((Class<Imovel>) getModelInstance().getClass(), filters, orderListBy);
				if(FacesUtil.getFacesContext().getMessageList().size() != 0)
					return null;
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}

	public void preRenderViewDesenho() {
		if (!FacesUtil.isPostback()) {
			Map<String, String> params = FacesUtil.getRequestParameterMap();
			if (!(params.containsKey("munId") && params.containsKey("carId"))) {
				throw new IllegalArgumentException(
						"Não é possível carregar a visualização com os parâmetros informados.");
			}
		}
	}

	public void preRenderViewDesenhoImovel() {
		if (!FacesUtil.isPostback()) {
			Map<String, String> params = FacesUtil.getRequestParameterMap();
			if (!(params.containsKey("munId") && params.containsKey("id"))) {
				throw new IllegalArgumentException(
						"Não é possível carregar a visualização com os parâmetros informados.");
			}
		}
	}

	/**
	 * @return the proprietario
	 */
	public Pessoa getProprietario() {
		return proprietario;
	}

	/**
	 * @param proprietario the proprietario to set
	 */
	public void setProprietario(Pessoa proprietario) {
		this.proprietario = proprietario;
	}

	public void uploadArquivoGeorreferenciamento(FileUploadEvent event, boolean saveModel) throws SGIException, FileNotFoundException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			String url = model.getArquivoGeorreferenciamento();

			url = getPathFromUpload(event, url);

			// cuida de renomear o arquivo pra evitar sobrescrita.
			String newFileName = String.valueOf(new Date().getTime());
			File file = FileSystemUtil.getFileFromURL(url);
			String fileName = file.getName();
			String extension = fileName.substring(fileName.lastIndexOf("."), fileName.length());
			file.renameTo(new File(file.getParentFile(), newFileName + extension));
			file = new File(file.getParentFile(), newFileName + extension);
			String newURL = uploadUtil.getURLFromPath(file);
			this.model.setArquivoGeorreferenciamento(newURL);

			facesUtil.addInfoMessage(null, "O arquivo foi anexado com sucesso. Utilize o botão <em>Processar</em> para recuperação dos dados do arquivo do projeto.");
		}
	}

	private String getPathFromUpload(FileUploadEvent event, String path) {
		if (path != null) {
			path =  uploadUtil.save(event.getFile());
		} else {
			path = uploadMB.doUpload(event);
		}
		return path;
	}

	public void uploadArquivoGeorreferenciamento(FileUploadEvent event) throws SGIException, FileNotFoundException {
		if (validarShapeFile) {
			this.uploadArquivoGeorreferenciamento(event, false);
		} else {
			this.uploadArquivoGeorreferenciamento(event, true);
		}
	}


	public List<Projecao> getProjecoes() {
		try {
			List<Projecao> projecoes = projecaoBO.getAllNonDeprecate();
			if (model.isPersistent()
					&& model.getProjecaoGeorreferenciamento() != null
					&& !projecoes.contains(model.getProjecaoGeorreferenciamento())) {
				projecoes.add(model.getProjecaoGeorreferenciamento());
			}

			return projecoes;
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, "Não foi possível carregar a listagem de projeção.");
			return null;
		}

	}

	public boolean isShapeProcessado() {
		if (model == null) {
			return false;
		}

		if (!model.isPersistent()) {
			return !StringUtils.isEmpty(model.getArquivoGeorreferenciamento());
		}

		return ObjectUtil.allNotNull(model.getArquivoGeorreferenciamento(), model);
	}

	public void processaGeorreferenciamento() throws Exception {
		if (model.getArquivoGeorreferenciamento() == null) {
			facesUtil.addWarningMessage(null, "Não foi possível carregar seu arquivo shape, ele pode ter sido substituído" +
					" e não ter sido processado. É necessário anexá-lo novamente antes de um novo processamento.");
			return;
		}
		if (!validaZipEProjecao()) {
			return;
		}

		try{
			imovelBO.preProcessamentoArquivoGeorreferenciamento(model);

			feicoes = imovelBO.processaArquivoGeorreferenciamento(model);

			if(CollectionUtils.isNotEmpty((feicoes.values()))) {
				possuiClasseNoGrupoApp = verificaPossuiClasseNoGrupoApp(feicoes);
				terminouProcessamento = true;
			}
			facesUtil.addInfoMessage(null, "O arquivo do projeto foi processado com sucesso.");

		}catch (SGIErrorException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		} catch (SGIException e) {
			facesUtil.addMessage(e, System.getProperty("line.separator"));
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}
	}

	private boolean verificaPossuiClasseNoGrupoApp(Map<ClasseAreaImovel, AreaImovelLicenciamento> feicoes) {
		for(Map.Entry<ClasseAreaImovel, AreaImovelLicenciamento> entry: feicoes.entrySet()){
			if(GrupoAreaImovel.APP.equals(entry.getKey().getGrupo())){
				return true;
			}
		}
		return false;
	}

	private boolean validaZipEProjecao() {
		validacaoUtil.assertRequired(model.getArquivoGeorreferenciamento(), "Arquivo do Projeto (.zip) - Preenchimento obrigatório.")
				.assertRequired(model.getProjecaoGeorreferenciamento(), "Projeção - Preenchimento obrigatório.");

		if (!validacaoUtil.isValid()) {
			return false;
		}
		return true;

	}

	public Map<ClasseAreaImovel, AreaImovelLicenciamento> getFeicoes() {
		return feicoes;
	}

	public void setFeicoes(Map<ClasseAreaImovel, AreaImovelLicenciamento> feicoes) {
		this.feicoes = feicoes;
	}

	public boolean isTerminouProcessamento() {
		return terminouProcessamento;
	}

	public void setTerminouProcessamento(boolean terminouProcessamento) {
		this.terminouProcessamento = terminouProcessamento;
	}

	public boolean isPossuiClasseNoGrupoApp() {
		return possuiClasseNoGrupoApp;
	}

	public void setPossuiClasseNoGrupoApp(boolean possuiClasseNoGrupoApp) {
		this.possuiClasseNoGrupoApp = possuiClasseNoGrupoApp;
	}

	public List<AreaImovelLicenciamento>  getFeicoesListaAreaImovel(){
		List<AreaImovelLicenciamento> lista = new ArrayList<AreaImovelLicenciamento>(feicoes.values());

		Iterator iterator = lista.iterator();
		while(iterator.hasNext()){
			AreaImovelLicenciamento areaImovel = (AreaImovelLicenciamento) iterator.next();
			if(!areaImovel.getGrupo().getCodigo().equals(0)){
				iterator.remove();
			}
		}
		return lista;
	}

	public List<AreaImovelLicenciamento>  getFeicoesListaExcetoAreaImovel(){
		List<AreaImovelLicenciamento> lista = new ArrayList<AreaImovelLicenciamento>(feicoes.values());

		Iterator iterator = lista.iterator();
		while(iterator.hasNext()){
			AreaImovelLicenciamento areaImovel = (AreaImovelLicenciamento) iterator.next();
			if(areaImovel.getGrupo().getCodigo().equals(0)){
				iterator.remove();
			}
		}
		return lista;
	}

	public void viewDesenhoImovel() {
		model = imovelBO.findById(Imovel.class, imovelId);
		redirectJsf("/mapa/draw/mapImovel.xhtml?"
				+ "&id=" + model.getId()
				+ "&munId=" + model.getMunicipio().getPkMunicipio());
	}

	private void redirectJsf(String page) {
		ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
		try {
			ec.redirect(ec.getRequestContextPath() + "/" + page);
		} catch (IOException e) {
			log.error("Não foi possível redirecionar o Imoveel " + model.getNome() + " para mapa do imóvel", e);
		}
	}

}