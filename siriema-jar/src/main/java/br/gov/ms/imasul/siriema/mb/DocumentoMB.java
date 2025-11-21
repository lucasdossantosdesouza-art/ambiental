package br.gov.ms.imasul.siriema.mb;

import java.util.*;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.bo.IDocumentoBO;
import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.DocumentoTipoArquivo;
import br.gov.ms.imasul.siriema.entity.ReferenciaDocumento;
import br.gov.ms.imasul.siriema.entity.TipoArquivo;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;

/**
 * 
 */
@Named
@ConversationScoped
public class DocumentoMB extends BaseMB<Documento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private UploadedFile arquivoModelo;

	@EJB IDocumentoBO documentoBO;
	/**
	 * Atributos para manipular a DualList de TipoArquivo
	 */
	@EJB IBaseBO<TipoArquivo> tipoArquivoBO;
	
	@Inject
	private SecurityMB securityMB;
	
	@Inject UploadMB uploadMB;
	
	private DualListModel<TipoArquivo> tipoArquivoDualList = new DualListModel<TipoArquivo>();
	
	private List<TipoArquivo> tipoArquivoSourceList = new ArrayList<TipoArquivo>();
	
	private List<TipoArquivo> tipoArquivoTargetList = new ArrayList<TipoArquivo>();
	
	private String arquivoSelected;
	
	private DualListModel<DocumentoReferente> documentoReferenteDualList = new DualListModel<DocumentoReferente>();
	private List<DocumentoReferente> documentoReferenteSourceList = new ArrayList<DocumentoReferente>();
	private List<DocumentoReferente> documentoReferenteTargetList = new ArrayList<DocumentoReferente>();
	
	private DocumentoReferente docRefNaturezaJuridica;
	
	public String getArquivoSelected() {
		return arquivoSelected;
	}

	public void setArquivoSelected(String arquivoSelected) {
		this.arquivoSelected = arquivoSelected;
	}

	/**
	 * 
	 */
	public DocumentoMB() {
		orderListBy = "nome";
	}

	/**
	 * @return the arquivoModelo
	 */
	public UploadedFile getArquivoModelo() {
		return arquivoModelo;
	}

	/**
	 * @param arquivoModelo the arquivoModelo to set
	 */
	public void setArquivoModelo(UploadedFile arquivoModelo) {
		this.arquivoModelo = arquivoModelo;
	}

	/**
	 * Método para popular a DualList de TipoArquivo
	 */
	private void populateTipoArquivoDualList() {
		try {
			tipoArquivoSourceList = tipoArquivoBO.findAll(TipoArquivo.class, "nome");
			if(this.getModel() != null){
				tipoArquivoTargetList = documentoBO.getTipoArquivos(this.getModel());
			}
			tipoArquivoSourceList.removeAll(tipoArquivoTargetList);
			tipoArquivoDualList = new DualListModel<TipoArquivo>(tipoArquivoSourceList, tipoArquivoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de TipoArquivo em documentoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de TipoArquivo em documentoMB");
		}
	}
	
	/**
	 * Método para extrair List de DocumentoTipoArquivo da DualList de TipoArquivo
	 */	
	private List<DocumentoTipoArquivo> extractTipoArquivoDualList(DualListModel<TipoArquivo> dualList) {
		List<DocumentoTipoArquivo> list = new ArrayList<DocumentoTipoArquivo>();
		for (TipoArquivo reference : dualList.getTarget()) {
			DocumentoTipoArquivo item = new DocumentoTipoArquivo();
			item.setTipoArquivo(reference);
			item.setDocumento(model);
			list.add(item);
		}
		return list;
	}
	
	/**
	 * 
	 */
	public DualListModel<TipoArquivo> getTipoArquivoDualList() {
		return tipoArquivoDualList;
	}
	
	/**
	 * 
	 */
	public void setTipoArquivoDualList(DualListModel<TipoArquivo> tipoArquivoDualList) {
		this.tipoArquivoDualList = tipoArquivoDualList;
	}

	@Override
	public String viewNew() {
		beginConversation();
		populateTipoArquivoDualList();
		populateDocumentoReferenteDualList();
		return super.viewNew();
	}

	@Override
	public String viewEdit() {
		if(model == null || !model.isPersistent()){
			facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}else{
			beginConversation();
			populateTipoArquivoDualList();
			populateDocumentoReferenteDualList();
		}
		return super.viewEdit();
	}

	@Override
	public String save() {
		try {
//			handleUpload();
			if(documentoReferenteDualList.getTarget().isEmpty()){
				facesUtil.addErrorMessage(null, "Referente a - Preenchimento Obrigatório");
				return null;
			}
			preparaDocumentoReferenteList();
			model = documentoBO.save(model, extractTipoArquivoDualList(tipoArquivoDualList));
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	private void preparaDocumentoReferenteList(){
		
		List<ReferenciaDocumento> referenteSelecionadaTela = extractDocumentoReferenteDualList(documentoReferenteDualList);
		
		List<ReferenciaDocumento> referenciaDocumentosDoModelo = model.getReferenciaDocumentos();
		
		List<DocumentoReferente> documentoReferenteDoModelo = new ArrayList<>();

		removeReferenciaDocumento(referenteSelecionadaTela);

		for (ReferenciaDocumento referenciaDocumento : referenciaDocumentosDoModelo) {
			documentoReferenteDoModelo.add(referenciaDocumento.getDocumentoReferente());
		}

		for (ReferenciaDocumento refSelecionada : referenteSelecionadaTela) {
			if(!documentoReferenteDoModelo.contains(refSelecionada.getDocumentoReferente())){
				refSelecionada.setDocumento(this.model);
				this.model.getReferenciaDocumentos().add(refSelecionada);
			}
		}
		
	}

	private void removeReferenciaDocumento(List<ReferenciaDocumento> referenteSelecionadaTela) {
		List<DocumentoReferente> documentoReferenteDaTela = new ArrayList<>();
		for (ReferenciaDocumento referenciaDocumento : referenteSelecionadaTela) {
			documentoReferenteDaTela.add(referenciaDocumento.getDocumentoReferente());
		}

//		Remover do banco de dados aquele que foi removido em tela
		Iterator<ReferenciaDocumento> iterator = model.getReferenciaDocumentos().iterator();
		while (iterator.hasNext()) {
			ReferenciaDocumento refARemoverBancoDados = iterator.next();
			if(!documentoReferenteDaTela.contains(refARemoverBancoDados.getDocumentoReferente())){
				iterator.remove();
			}
		}
	}

	public List<Documento> getListDocumentoReferenteAPessoa(){
		List<DocumentoReferente> documentosReferentes = new ArrayList<>();
		documentosReferentes.add(DocumentoReferente.MUDANCA_DE_NOME_RAZAO_SOCIAL);
		filters.put("listReferencias", documentosReferentes);
		if (securityMB.getProfile().equals(TipoPessoa.FISICA)){
			filters.put("requeridoPF", Boolean.TRUE);
		}else if(securityMB.getProfile().equals(TipoPessoa.JURIDICA)){
			filters.put("requeridoPJ", Boolean.TRUE);
		}
		
		List<Documento> documentos = new ArrayList<>();
		
		try {
			documentos =  documentoBO.findFilteredDocumento(filters);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		return documentos;
	}
	
	public List<Documento> listByReferente(DocumentoReferente referenteA) {
		filters.put("documentoReferente", referenteA);
		try {
			return bo.findFiltered(Documento.class, filters, "nome");
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch(Exception ex){
			log.error(ex);
		}
		return null;
	}
	
	public List<Documento> getListReferenteAPessoa(){
		return listByReferente(DocumentoReferente.PESSOA);
		
	}

	public void uploadArquivoDocumento(FileUploadEvent event) throws SGIException {	
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			if (this.model != null) {
				String path = model.getArquivoModelo();
				if (path != null) {
					path = uploadMB.doUploadWithReplace(event, path);
				} else {
					path = uploadMB.doUpload(event);
				}
				model.setArquivoModelo(path);
			}
		}
	}
	
	public void povoarListaDeDocumentosReferentes(){
		populateDocumentoReferenteDualList();
	}
	
	@SuppressWarnings("unchecked")
	public void onElementDualListTransfer(TransferEvent event) {
		
		List<DocumentoReferente> docReferenteSelecionados = (List<DocumentoReferente>) event.getItems();
		
		for(DocumentoReferente doc : docReferenteSelecionados){
			if(event.isAdd()){
				if(doc.equals(DocumentoReferente.PESSOA)){
					docRefNaturezaJuridica = doc;
				}
			}else if(event.isRemove()){
				if(doc.equals(DocumentoReferente.PESSOA)){
					docRefNaturezaJuridica = null;
				}
			}
		}
	}
	
	/**
	 * Método para popular a DualList de DocumentoReferente
	 */
	private void populateDocumentoReferenteDualList() {
		try {
			documentoReferenteSourceList = new ArrayList<>(Arrays.asList(DocumentoReferente.values()));
			if(this.getModel() != null){
				documentoReferenteTargetList = documentoBO.getDocumentoReferentePorDocumento(this.getModel());
			}
			documentoReferenteSourceList.removeAll(documentoReferenteTargetList);
			documentoReferenteDualList = new DualListModel<DocumentoReferente>(documentoReferenteSourceList, documentoReferenteTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de DocumentoReferente em documentoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de DocumentoReferente em documentoMB");
			log.error(e);
			e.printStackTrace();
		}
	}
	
	/**
	 * Método para extrair List de ReferenciaDocumento da DualList de DocumentoReferente
	 */	
	private List<ReferenciaDocumento> extractDocumentoReferenteDualList(DualListModel<DocumentoReferente> dualList) {
		List<ReferenciaDocumento> list = new ArrayList<ReferenciaDocumento>();
		for (DocumentoReferente reference : dualList.getTarget()) {
			ReferenciaDocumento item = new ReferenciaDocumento();
			item.setDocumentoReferente(reference);
			item.setDocumento(model);
			list.add(item);
		}
		return list;
	}
	
	/**
	 * 
	 */
	public DualListModel<DocumentoReferente> getDocumentoReferenteDualList() {
		return documentoReferenteDualList;
	}
	
	/**
	 * 
	 */
	public void setDocumentoReferenteDualList(DualListModel<DocumentoReferente> documentoReferenteDualList) {
		this.documentoReferenteDualList = documentoReferenteDualList;
	}

	@Override
	public String lazySearch() {
		
		if(!this.documentoReferenteDualList.getTarget().isEmpty()) {
			EnumSet<DocumentoReferente> documentoReferentes = EnumSet.copyOf(this.documentoReferenteDualList.getTarget());
			
			filters.put("documentoReferente", documentoReferentes);
		}
		
		return super.lazySearch();
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(Documento.class, documentoBO, filters);
		}
	}
	
	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<Documento>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<Documento> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filterss) {
				try {
					datasource = documentoBO.findFiltered(Documento.class, startingAt, maxPerPage, filters, getSortOrder(sortOrder), sortField);
					
					if (getRowCount() == 0) {
						setRowCount(documentoBO.getRowCountFiltered(filters, Documento.class).intValue());
					}
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}
				
				setPageSize(maxPerPage);
				
				return datasource;
			}
		};
	}

	public DocumentoReferente getDocRefNaturezaJuridica() {
		return docRefNaturezaJuridica;
	}

	public void setDocRefNaturezaJuridica(DocumentoReferente docRefNaturezaJuridica) {
		this.docRefNaturezaJuridica = docRefNaturezaJuridica;
	}
	
	public List<Documento> buscaDocumentosDeProcessos(){
		return this.documentoBO.getDocumentosProcessos();
	}
}
