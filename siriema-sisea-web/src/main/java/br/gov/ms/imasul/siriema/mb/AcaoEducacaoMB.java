package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IAcaoEducacaoBO;
import br.gov.ms.imasul.siriema.domain.DirecionamentoAcao;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.AcaoEducacao;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoArquivo;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoAtividade;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoDirecionamento;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoParceiro;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoParceria;
import br.gov.ms.imasul.siriema.entity.Bacia;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.MotivacaoAcao;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.PublicoAcao;
import br.gov.ms.imasul.siriema.entity.TematicaAcao;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;

/**
 *
 */
@Named
@ConversationScoped
public class AcaoEducacaoMB extends BaseMB<AcaoEducacao> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@EJB
	private IAcaoEducacaoBO acaoEducacaoBO;

	@EJB
	private IBaseBO<Bacia> baciaBO;

	@EJB
	private IBaseBO<Bioma> biomaBO;

	@EJB
	private IBaseBO<MotivacaoAcao> motivacaoBO;

	@EJB
	private IBaseBO<PublicoAcao> publicoAcaoBO;

	@EJB
	private IBaseBO<TematicaAcao> tematicaAcaoBO;

	//Arquivos
	private String arquivo = new String();
	private AcaoEducacaoArquivo arquivoSelecionado = null;
	private List<AcaoEducacaoArquivo> acaoEducacaoArquivos = new ArrayList<AcaoEducacaoArquivo>();

	//Lista de Atividades
	private AcaoEducacaoAtividade acaoEducacaoAtividade = new AcaoEducacaoAtividade();
	private List<AcaoEducacaoAtividade> acaoEducacaoAtividades = new ArrayList<AcaoEducacaoAtividade>();

	//Lista de Parcerias
	private PessoaJuridica acaoEducacaoParceiro = new PessoaJuridica();
	private AcaoEducacaoParceria acaoEducacaoParceria = new AcaoEducacaoParceria();
	private List<AcaoEducacaoParceria> acaoEducacaoParcerias = new ArrayList<AcaoEducacaoParceria>(); 

	//Listas de Bacias
	private DualListModel<Bacia> baciaDualList = new DualListModel<Bacia>();
	private List<Bacia> baciaSourceList = new ArrayList<Bacia>();
	private List<Bacia> baciaTargetList = new ArrayList<Bacia>();

	//Listas de Bioma
	private DualListModel<Bioma> biomaDualList = new DualListModel<Bioma>();
	private List<Bioma> biomaSourceList = new ArrayList<Bioma>();
	private List<Bioma> biomaTargetList = new ArrayList<Bioma>();

	private DualListModel<MotivacaoAcao> motivacaoDualList = new DualListModel<MotivacaoAcao>();
	private List<MotivacaoAcao> motivacaoSourceList = new ArrayList<MotivacaoAcao>();
	private List<MotivacaoAcao> motivacaoTargetList = new ArrayList<MotivacaoAcao>();

	private DualListModel<PublicoAcao> publicoDualList = new DualListModel<PublicoAcao>();
	private List<PublicoAcao> publicoSourceList = new ArrayList<PublicoAcao>();
	private List<PublicoAcao> publicoTargetList = new ArrayList<PublicoAcao>();

	private DualListModel<TematicaAcao> tematicaDualList = new DualListModel<TematicaAcao>();
	private List<TematicaAcao> tematicaSourceList = new ArrayList<TematicaAcao>();
	private List<TematicaAcao> tematicaTargetList = new ArrayList<TematicaAcao>();

	private PessoaFisica pessoaFisica;

	private PessoaJuridica pessoaJuridica;
	
	private TipoIdentificacaoPessoa tipoIdentificacaoPessoa;
	
	@Inject
	private SearchPessoaMB searchPessoaMB;

	@Inject 
	private PessoaMB pessoaMB;
	
	@Inject
	private UploadMB uploadMB;
	
	@Inject
	private DirecionamentoAcaoMB direcionamentoAcaoMB;
	
	@Inject SecurityMB security;
	
	private DualListModel<DirecionamentoAcao> direcionamentoAcaoDualList = new DualListModel<DirecionamentoAcao>();
	private List<DirecionamentoAcao> direcionamentoAcaoSourceList = new ArrayList<DirecionamentoAcao>();
	private List<DirecionamentoAcao> direcionamentoAcaoTargetList = new ArrayList<DirecionamentoAcao>();
	
	private AcaoEducacaoParceiro acaoEducacaoOutroParceiro = new AcaoEducacaoParceiro();
	private List<AcaoEducacaoParceiro> acaoEducacaoOutrosParceiros = new ArrayList<AcaoEducacaoParceiro>();

	@Override
	public String viewDefault() {
		return viewDefault(true);
	}
	
	@Override
	public String viewDefault(Boolean endConversation) {
		try {
			if (!super.getConversation().isTransient() && endConversation) {
				endConversation();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return "default?faces-redirect=true";
	}
	
	@Override
	public String viewNew() {
		String retorno = super.viewNew();
		beginConversation();
		setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF);
		populateDualLists();
		return retorno;
	}
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			beginConversation();
			if ( model.getProponente().getTipo().equals(TipoPessoa.FISICA) || model.getProponente().getTipo().equals(TipoPessoa.TECNICO) ) {
				setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF);
				setPessoaFisica((PessoaFisica) model.getProponente());
			} else {
				setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CNPJ);
				setPessoaJuridica((PessoaJuridica) model.getProponente());
			}	
			populateDualLists();
			populateLists();
			return "edit?faces-redirect=true";
		}
		
	}
	
	@Override
	public String viewDetail() {
		populateDualLists();
		populateLists();
		return super.viewDetail();
	}
	
	@Override
	public String delete() {
		List<AcaoEducacaoArquivo> arquivos = getModel().getAcaoEducacaoArquivos();
		String retorno = super.delete();
		//Caso tenha deletado com sucesso, remove os arquivos em anexo
		if(model == null){
			for (AcaoEducacaoArquivo item : arquivos) {
				uploadMB.removeFile(item.getArquivo());
			}
		}
		return retorno;
	}

	public String viewLocalizar() {
		if (super.getConversation().isTransient()) {
			super.getConversation().begin();
		}

		return "localizar?faces-redirect=true";
	}

	@Override
	public String save(Boolean endConversation) {
		try {
			if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
				this.getModel().setProponente(this.getProponente());
			}
			
			acaoEducacaoBO.saveAllLists(
				model,
				acaoEducacaoAtividades,
				acaoEducacaoArquivos,
				acaoEducacaoParcerias,
				publicoDualList.getTarget(),
				motivacaoDualList.getTarget(),
				tematicaDualList.getTarget(),
				baciaDualList.getTarget(),
				biomaDualList.getTarget(),
				extractDirecionamentoAcaoDualList(direcionamentoAcaoDualList),
				acaoEducacaoOutrosParceiros
			);
			if (!getConversation().isTransient() && endConversation) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}



	public void uploadArquivos(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
	        event.setPhaseId(PhaseId.INVOKE_APPLICATION);
	        event.queue();
	    } else {
	    	AcaoEducacaoArquivo acaoEducacaoArquivo = new AcaoEducacaoArquivo();
	    	acaoEducacaoArquivo.setAcaoEducacao(this.model);
	    	acaoEducacaoArquivo.setDataArquivo(new Date());
	    	acaoEducacaoArquivo.setArquivo(uploadMB.doUpload(event));
	    	acaoEducacaoArquivos.add(acaoEducacaoArquivo);
	    }
    }

	public void removeUploadedFile() throws SGIException {
		if (arquivoSelecionado != null && acaoEducacaoArquivos.contains(arquivoSelecionado)) {
			acaoEducacaoBO.deleteAcaoEducacaoArquivo(this.model, arquivoSelecionado);
			acaoEducacaoArquivos.remove(arquivoSelecionado);
			uploadMB.removeFile(arquivoSelecionado.getArquivo());
		}
	}

	public void addAtividade() {
		acaoEducacaoAtividade.setResponsavel((Pessoa)searchPessoaMB.getAutoCompleteSelected());
		if (!validacaoUtil
			.assertRequired(acaoEducacaoAtividade.getNome(), "Nome da Atividade - Preenchimento obrigatório")
			.assertRequired(acaoEducacaoAtividade.getResponsavel(), "Responsável - Preenchimento obrigatório")
			.assertRequired(acaoEducacaoAtividade.getDetalhe(), "Detalhes - Preenchimento obrigatório")
			.assertRequired(acaoEducacaoAtividade.getDataInicial(), "Data Inicial - Preenchimento obrigatório")
			.assertRequired(acaoEducacaoAtividade.getDataFinal(), "Data Final - Preenchimento obrigatório")
		.isValid()) return;

		try{
			acaoEducacaoBO.validaDataAcaoDeEducacao(acaoEducacaoAtividade);
			acaoEducacaoAtividades.add(acaoEducacaoAtividade);
			acaoEducacaoAtividade = new AcaoEducacaoAtividade();
			searchPessoaMB.setAutoCompleteSelected(null);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void deleteAtividade(AcaoEducacaoAtividade atividade) {
		acaoEducacaoAtividades.remove(atividade);
	}


	public void addParceiro() {
		acaoEducacaoParceria.setPessoaJuridica(acaoEducacaoParceiro);
		validacaoUtil.assertRequired(acaoEducacaoParceria.getPessoaJuridica().getCnpj(), "CNPJ - Preenchimento obrigatório");
		if (!validacaoUtil.isValid()) {
			return;
		}

		try{
			acaoEducacaoParcerias.add(acaoEducacaoParceria);
			acaoEducacaoParceria = new AcaoEducacaoParceria();
			acaoEducacaoParceiro = new PessoaJuridica();
		} catch (SGIException e) {
		}
	}
	
	public void testParcerias(){
		RequestContext context = RequestContext.getCurrentInstance();
		if(model.getParceria() == false && 
				((acaoEducacaoParcerias != null && acaoEducacaoParcerias.size() > 0) || (acaoEducacaoOutrosParceiros != null && acaoEducacaoOutrosParceiros.size() > 0))){
			context.addCallbackParam("confirma", true);
		}else{
			context.addCallbackParam("confirma", false);
		}
	}

	public void deleteParceiro(AcaoEducacaoParceria parceria) {
		acaoEducacaoParcerias.remove(parceria);
	}

	public void handleSelectParceiro(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			acaoEducacaoParceiro = (PessoaJuridica) event.getObject();
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar o parceiro.");
		}
	}

	public void handleSelectProponente(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			this.getModel().setProponente((Pessoa) event.getObject());
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar o proponente.");
		}
	}

	private void populateLists(){
		if(this.model != null){
			populateArquivos();
			populateAtividades();
			populateParceiros();
			populateOutrosParceiros();
		}
	}
	
	private void populateDualLists(){
		populateBaciaDualList();
		populateBiomaDualList();
		populateMotivacaoDualList();
		populatePublicoDualList();
		populateTematicaDualList();
		populateDirecionamentoAcaoDualList();
	}

	private void populateArquivos(){
		acaoEducacaoArquivos.addAll(acaoEducacaoBO.getAcaoEducacaoArquivos(this.model));
	}

	private void populateAtividades(){
		acaoEducacaoAtividades.addAll(acaoEducacaoBO.getAcaoEducacaoAtividades(this.model));
	}

	private void populateParceiros(){
		acaoEducacaoParcerias.addAll(acaoEducacaoBO.getAcaoEducacaoParcerias(this.model));
	}

	private void populateBaciaDualList() {
		try {
			baciaSourceList = baciaBO.findAll(Bacia.class, "nome");
			if(this.getModel() != null){
				baciaTargetList = acaoEducacaoBO.getBacias(this.getModel());
			}
			baciaSourceList.removeAll(baciaTargetList);
			baciaDualList = new DualListModel<Bacia>(baciaSourceList, baciaTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Bacia em AcaoEducacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Bacia em AcaoEducacaoMB");
		}
	}

	private void populateBiomaDualList() {
		try {
			biomaSourceList = biomaBO.findAll(Bioma.class, "nome");
			if(this.getModel() != null){
				biomaTargetList = acaoEducacaoBO.getBiomas(this.getModel());
			}
			biomaSourceList.removeAll(biomaTargetList);
			biomaDualList = new DualListModel<Bioma>(biomaSourceList, biomaTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Bioma em AcaoEducacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Bioma em AcaoEducacaoMB");
		}
	}

	private void populateMotivacaoDualList() {
		try {
			motivacaoSourceList = motivacaoBO.findAll(MotivacaoAcao.class, "nome");
			if(this.getModel() != null){
				motivacaoTargetList = acaoEducacaoBO.getMotivacoesAcao(this.getModel());
			}
			motivacaoSourceList.removeAll(motivacaoTargetList);
			motivacaoDualList = new DualListModel<MotivacaoAcao>(motivacaoSourceList, motivacaoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de MotivacaoAcao em AcaoEducacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de MotivacaoAcao em AcaoEducacaoMB");
		}
	}

	private void populatePublicoDualList() {
		try {
			publicoSourceList = publicoAcaoBO.findAll(PublicoAcao.class, "nome");
			if(this.getModel() != null){
				publicoTargetList = acaoEducacaoBO.getPublicosAcao(this.getModel());
			}
			publicoSourceList.removeAll(publicoTargetList);
			publicoDualList = new DualListModel<PublicoAcao>(publicoSourceList, publicoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de PublicoAcao em AcaoEducacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de PublicoAcao em AcaoEducacaoMB");
		}
	}

	private void populateTematicaDualList() {
		try {
			tematicaSourceList = tematicaAcaoBO.findAll(TematicaAcao.class, "nome");
			if(this.getModel() != null){
				tematicaTargetList = acaoEducacaoBO.getTematicasAcao(this.getModel());
			}
			tematicaSourceList.removeAll(tematicaTargetList);
			tematicaDualList = new DualListModel<TematicaAcao>(tematicaSourceList, tematicaTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de TematicaAcao em AcaoEducacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de TematicaAcao em AcaoEducacaoMB");
		}
	}
	
	public Pessoa getProponente(){
		if(pessoaMB.getSessionPessoa() instanceof PessoaJuridica){
			return (PessoaJuridica) pessoaMB.getSessionPessoa();
		}else{
			return (PessoaFisica) pessoaMB.getSessionPessoa();
		}
	}
	
	/**
	 * @return the listExterno
	 * @throws SGIException 
	 */
	public List<AcaoEducacao> getListExterno() throws SGIException {
		try {
			if (list == null) {
//				if(pessoaMB.getSessionPessoa() instanceof PessoaJuridica) {
//				}
				
				list = acaoEducacaoBO.findAllExterno(pessoaMB.getSessionPessoa());
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		
		return list;
	}

	public List<AcaoEducacao> getListInterno() throws Exception{
		try {
			if (list == null) {

				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}

				if (motivacaoDualList != null && motivacaoDualList.getTarget().size() > 0) {
					filters.put( "motivacoes", motivacaoDualList.getTarget() );
				}
				if (publicoDualList != null && publicoDualList.getTarget().size() > 0) {
					filters.put( "publicosAlvo", publicoDualList.getTarget() );
				}
				if (tematicaDualList != null && tematicaDualList.getTarget().size() > 0) {
					filters.put( "tematicas", tematicaDualList.getTarget() );
				}
				if (searchPessoaMB.getAutoCompleteSelected() != null) {
					filters.put( "envolvido", searchPessoaMB.getAutoCompleteSelected() );
				}

				list = acaoEducacaoBO.findFiltered( (Class<AcaoEducacao>) getModelInstance().getClass(), filters );
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	/**
	 * @return the baciaDualList
	 */
	public DualListModel<Bacia> getBaciaDualList() {
		return baciaDualList;
	}

	/**
	 * @param baciaDualList the baciaDualList to set
	 */
	public void setBaciaDualList(DualListModel<Bacia> baciaDualList) {
		this.baciaDualList = baciaDualList;
	}

	/**
	 * @return the biomaDualList
	 */
	public DualListModel<Bioma> getBiomaDualList() {
		return biomaDualList;
	}

	/**
	 * @param biomaDualList the biomaDualList to set
	 */
	public void setBiomaDualList(DualListModel<Bioma> biomaDualList) {
		this.biomaDualList = biomaDualList;
	}

	/**
	 * @return the motivacaoDualList
	 */
	public DualListModel<MotivacaoAcao> getMotivacaoDualList() {
		return motivacaoDualList;
	}

	/**
	 * @param motivacaoDualList the motivacaoDualList to set
	 */
	public void setMotivacaoDualList(DualListModel<MotivacaoAcao> motivacaoDualList) {
		this.motivacaoDualList = motivacaoDualList;
	}

	/**
	 * @return the publicoDualList
	 */
	public DualListModel<PublicoAcao> getPublicoDualList() {
		return publicoDualList;
	}

	/**
	 * @param publicoDualList the publicoDualList to set
	 */
	public void setPublicoDualList(DualListModel<PublicoAcao> publicoDualList) {
		this.publicoDualList = publicoDualList;
	}

	/**
	 * @return the tematicaDualList
	 */
	public DualListModel<TematicaAcao> getTematicaDualList() {
		return tematicaDualList;
	}

	/**
	 * @param tematicaDualList the tematicaDualList to set
	 */
	public void setTematicaDualList(DualListModel<TematicaAcao> tematicaDualList) {
		this.tematicaDualList = tematicaDualList;
	}

	/**
	 * @return the acaoEducacaoParceria
	 */
	public AcaoEducacaoParceria getAcaoEducacaoParceria() {
		return acaoEducacaoParceria;
	}

	/**
	 * @param acaoEducacaoParceria the acaoEducacaoParceria to set
	 */
	public void setAcaoEducacaoParceria(AcaoEducacaoParceria acaoEducacaoParceria) {
		this.acaoEducacaoParceria = acaoEducacaoParceria;
	}

	/**
	 * @return the acaoEducacaoParceiro
	 */
	public PessoaJuridica getAcaoEducacaoParceiro() {
		return acaoEducacaoParceiro;
	}

	/**
	 * @param acaoEducacaoParceiro the acaoEducacaoParceiro to set
	 */
	public void setAcaoEducacaoParceiro(PessoaJuridica acaoEducacaoParceiro) {
		this.acaoEducacaoParceiro = acaoEducacaoParceiro;
	}

	/**
	 * @return the arquivo
	 */
	public String getArquivo() {
		return arquivo;
	}

	/**
	 * @param arquivo the arquivo to set
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	/**
	 * @return the arquivoSelecionado
	 */
	public AcaoEducacaoArquivo getArquivoSelecionado() {
		return arquivoSelecionado;
	}

	/**
	 * @param arquivoSelecionado the arquivoSelecionado to set
	 */
	public void setArquivoSelecionado(AcaoEducacaoArquivo arquivoSelecionado) {
		this.arquivoSelecionado = arquivoSelecionado;
	}

	/**
	 * @return the acaoEducacaoAtividade
	 */
	public AcaoEducacaoAtividade getAcaoEducacaoAtividade() {
		return acaoEducacaoAtividade;
	}

	/**
	 * @param acaoEducacaoAtividade the acaoEducacaoAtividade to set
	 */
	public void setAcaoEducacaoAtividade(AcaoEducacaoAtividade acaoEducacaoAtividade) {
		this.acaoEducacaoAtividade = acaoEducacaoAtividade;
	}

	public List<AcaoEducacaoParceria> getAcaoEducacaoParcerias() {
		return acaoEducacaoParcerias;
	}

	public void setAcaoEducacaoParcerias(
			List<AcaoEducacaoParceria> acaoEducacaoParcerias) {
		this.acaoEducacaoParcerias = acaoEducacaoParcerias;
	}

	public List<AcaoEducacaoAtividade> getAcaoEducacaoAtividades() {
		return acaoEducacaoAtividades;
	}

	public void setAcaoEducacaoAtividades(
			List<AcaoEducacaoAtividade> acaoEducacaoAtividades) {
		this.acaoEducacaoAtividades = acaoEducacaoAtividades;
	}

	/**
	 * @return the acaoEducacaoArquivos
	 */
	public List<AcaoEducacaoArquivo> getAcaoEducacaoArquivos() {
		return acaoEducacaoArquivos;
	}

	/**
	 * @param acaoEducacaoArquivos the acaoEducacaoArquivos to set
	 */
	public void setAcaoEducacaoArquivos(List<AcaoEducacaoArquivo> acaoEducacaoArquivos) {
		this.acaoEducacaoArquivos = acaoEducacaoArquivos;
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
	public void setTipoIdentificacaoPessoa(
			TipoIdentificacaoPessoa tipoIdentificacaoPessoa) {
		this.tipoIdentificacaoPessoa = tipoIdentificacaoPessoa;
	}

	/**
	 * @return the pessoaFisica
	 */
	public PessoaFisica getPessoaFisica() {
		return pessoaFisica;
	}

	/**
	 * @param pessoaFisica the pessoaFisica to set
	 */
	public void setPessoaFisica(PessoaFisica pessoaFisica) {
		this.pessoaFisica = pessoaFisica;
	}

	/**
	 * @return the pessoaJuridica
	 */
	public PessoaJuridica getPessoaJuridica() {
		return pessoaJuridica;
	}

	/**
	 * @param pessoaJuridica the pessoaJuridica to set
	 */
	public void setPessoaJuridica(PessoaJuridica pessoaJuridica) {
		this.pessoaJuridica = pessoaJuridica;
	}

	private void populateDirecionamentoAcaoDualList() {
		try {
			for(DirecionamentoAcao dir : direcionamentoAcaoMB.getList()){
				direcionamentoAcaoSourceList.add(dir);
			}
			if(this.getModel() != null){
				direcionamentoAcaoTargetList = acaoEducacaoBO.getDirecionamentoAcoes(this.getModel());
			}
			direcionamentoAcaoSourceList.removeAll(direcionamentoAcaoTargetList);
			direcionamentoAcaoDualList = new DualListModel<DirecionamentoAcao>(direcionamentoAcaoSourceList, direcionamentoAcaoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de DirecionamentoAcao em acaoEducacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de DirecionamentoAcao em acaoEducacaoMB");
		}
	}

	private List<AcaoEducacaoDirecionamento> extractDirecionamentoAcaoDualList(DualListModel<DirecionamentoAcao> dualList) {
		List<AcaoEducacaoDirecionamento> list = new ArrayList<AcaoEducacaoDirecionamento>();
		for (DirecionamentoAcao reference : dualList.getTarget()) {
			AcaoEducacaoDirecionamento item = new AcaoEducacaoDirecionamento();
			item.setDirecionamentoAcao(reference);
			item.setAcaoEducacao(model);
			list.add(item);
		}
		return list;
	}

	public DualListModel<DirecionamentoAcao> getDirecionamentoAcaoDualList() {
		return direcionamentoAcaoDualList;
	}

	public void setDirecionamentoAcaoDualList(
			DualListModel<DirecionamentoAcao> direcionamentoAcaoDualList) {
		this.direcionamentoAcaoDualList = direcionamentoAcaoDualList;
	}

	private void populateOutrosParceiros(){
		acaoEducacaoOutrosParceiros.addAll(acaoEducacaoBO.getAcaoEducacaoParceiros(this.model));
	}

	public void addOutroParceiro() {
		if (!validacaoUtil.assertRequired(acaoEducacaoOutroParceiro.getNome(), "Nome - Preenchimento obrigatório").isValid())
			return;
		try{
			acaoEducacaoOutrosParceiros.add(acaoEducacaoOutroParceiro);
			acaoEducacaoOutroParceiro = new AcaoEducacaoParceiro();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public void deleteOutroParceiro(AcaoEducacaoParceiro parceiro) {
		if(acaoEducacaoOutrosParceiros.contains(parceiro))
			acaoEducacaoOutrosParceiros.remove(parceiro);
	}

	public AcaoEducacaoParceiro getAcaoEducacaoOutroParceiro() {
		return acaoEducacaoOutroParceiro;
	}

	public void setAcaoEducacaoOutroParceiro(
			AcaoEducacaoParceiro acaoEducacaoOutroParceiro) {
		this.acaoEducacaoOutroParceiro = acaoEducacaoOutroParceiro;
	}

	public List<AcaoEducacaoParceiro> getAcaoEducacaoOutrosParceiros() {
		return acaoEducacaoOutrosParceiros;
	}

	public void setAcaoEducacaoOutrosParceiros(
			List<AcaoEducacaoParceiro> acaoEducacaoOutrosParceiros) {
		this.acaoEducacaoOutrosParceiros = acaoEducacaoOutrosParceiros;
	}
}