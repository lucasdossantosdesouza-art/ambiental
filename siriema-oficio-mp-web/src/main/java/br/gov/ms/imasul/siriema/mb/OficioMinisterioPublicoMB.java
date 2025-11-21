package br.gov.ms.imasul.siriema.mb;

import br.com.common.util.CollectionUtil;
import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.consumer.ConsumerDiligenciaOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.consumer.ConsumerDiligenciaOficioMinisterioPublicoExterno;
import br.gov.ms.imasul.siriema.consumer.ConsumerOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublicoDiligencia;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.domain.wrapper.DiligenciaWrapper;
import br.gov.ms.imasul.siriema.entity.Diligencia;
import br.gov.ms.imasul.siriema.entity.DocumentoOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.mb.util.DocumentoMbUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.LazyDataModelServices;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import org.primefaces.event.FileUploadEvent;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Named
@ConversationScoped
public class OficioMinisterioPublicoMB extends BaseCDIMB<OficioMinisterioPublico> implements Serializable{


	private static final long serialVersionUID = 1L;

	@Inject
	UploadMB uploadMB;

	@Inject
	SecurityMB securityMB;

	@Inject
	DetalhesAnaliseMB detalhesAnaliseMB;

	@Inject
	DocumentoMbUtil documentoMbUtil;

	@Inject
	private ConsumerOficioMinisterioPublico consumer;

	@Inject
	private ConsumerDiligenciaOficioMinisterioPublicoExterno consumerDiligencia;

	private String caminhoArquivoVisualizador;

	private DocumentoOficioMinisterioPublico documento;
	private SituacaoOficioMinisterioPublico situacaoOficio;
	public OficioMinisterioPublicoMB() {
		 this.documento = new DocumentoOficioMinisterioPublico();
	}

	@PostConstruct
	private void init() {
		model = new OficioMinisterioPublico();
		setBo(consumer);
	}

	@Override
	public LazyDataModelServices<OficioMinisterioPublico> getLazyList() {
		return super.getLazyList();
	}

	public String save(){
		if(existeDocumentosAdicionados()){
			try{
				registraRequerente();
				model = consumer.save(model);
			}catch (Exception e) {
				facesUtil.addErrorMessage(null, "Ocorreu um erro ao salvar o ofício.");
				e.printStackTrace();
			}

			return viewDefaultOficio();
		}
		beginConversation();
		facesUtil.addErrorMessage(null, "Adicione pelo menos um documento.");
		return "";
	}

	@Override
	public String save(Boolean endConversation) {
		return super.save(endConversation);
	}

	@EnableClientResponseInterceptor
	public String delete(){
		try {
			getBo().delete(model.getId());
		} catch (Exception e) {
			String defaultMessage = "Não foi possivel excluir o ofício selecionado.";
			String message = e.getMessage() == null ? defaultMessage : e.getMessage();
			this.facesUtil.addErrorMessage(null, message );
			e.printStackTrace();
			return viewDefault();
		}

		FacesUtil.getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return viewDefaultRedirect();
	}

	private boolean existeDocumentosAdicionados() {
		return model.getDocumentos() != null && !model.getDocumentos().isEmpty();

	}

	public void uploadArquivoDocumento(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			if (this.model != null) {
				String path = uploadMB.doUpload(event);
				this.documento.setArquivo(path);
			}
		}
	}


	@Override
	public void clearFilters() {
		this.situacaoOficio = null;
		super.clearFilters();
	}

	private void registraRequerente(){
		if(!model.isPersistent()){
			model.setRequerente(securityMB.getLoggedIn());
		}
	}

	public List<OficioMinisterioPublico> listaOficios() {
		return new ArrayList<OficioMinisterioPublico>();
	}

	public List<String> getArquivosParaGaleria() {
		List<String> arquivos = new ArrayList<String>();

		if (this.model.getDocumentos() != null) {
			for (DocumentoOficioMinisterioPublico documento : this.model.getDocumentos()) {
				arquivos.add(documento.getArquivo());
			}
		}

		return arquivos;
	}

	@Override
	@EnableClientResponseInterceptor
	public String lazySearch() {
		filters.put("ativo", true);
		if (!securityMB.getProfile().equals(TipoPessoa.TECNICO)) {
			 filters.put("participe", securityMB.getLoggedIn());
		}
		if (situacaoOficio != null) {
			filters.put("situacaoOficio", situacaoOficio);
		}
		return super.lazySearch();
	}

	public void removerDocumento(DocumentoOficioMinisterioPublico documentoParam) {
		try {
			removerDocumentoDeclaracaoUso(documentoParam);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar salvar o documento.");
		}
	}

	private void removerDocumentoDeclaracaoUso(DocumentoOficioMinisterioPublico documentoParam) {
		this.model.getDocumentos().remove(documentoParam);
	}

	public void addDocumento() {
		try {

			adicionarDocumento(this.documento.getArquivo(), this.documento.getDescricao(), this.model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao tentar salvar o documento.");
			e.printStackTrace();
		}
	}

	private void adicionarDocumento(String arquivo, String descricao, OficioMinisterioPublico oficio) {
		this.documento = new DocumentoOficioMinisterioPublico(arquivo, descricao);
		boolean existeNaLista = verificaExisteNaLista(this.documento, this.model.getDocumentos());

		if (!existeNaLista && nomeDocumentoPreenchido()) {
			this.model.getDocumentos().add(this.documento);
		} else {
			this.facesUtil.addErrorMessage(null, "Documento - Preenchimento obrigatório.");
		}

		// Reset object
		this.documento = new DocumentoOficioMinisterioPublico();
	}

	private boolean nomeDocumentoPreenchido() {
		return !nomeDocumentoNaoPreenchido();
	}

	private boolean nomeDocumentoNaoPreenchido() {
		return (this.documento == null || this.documento.getDescricao() == null) || ("".equals(this.documento.getDescricao().trim()))
				|| (this.documento.getArquivo() == null) || ("".equals(this.documento.getArquivo().trim()));
	}


	private boolean verificaExisteNaLista(DocumentoOficioMinisterioPublico documento,
			List<DocumentoOficioMinisterioPublico> lista) {

		for (DocumentoOficioMinisterioPublico doc : lista) {
			if (doc.getArquivo().equals(documento.getArquivo())) {
				return true;
			}
		}
		return false;
	}

	private void carregaDocumentosOficio(){
		model.setDocumentos(documentoMbUtil.carregaDocumentosOficio(model));
	}

	@EnableClientResponseInterceptor
	public void alteraSituacaoOficio (OficioMinisterioPublico oficio)  {
		try {
			model = consumer.getOficioSituacaoEmRetificacao(model);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@EnableClientResponseInterceptor
	public String cancelarEdicaoOficio() throws Exception {
		if(model != null && model.getId() != null){
			model = consumer.setSituacaoCriadoAfterCancel(model);
		}
			return viewDefaultOficio();
	}

	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} if (!SituacaoOficioMinisterioPublico.CRIADO.equals(model.getSituacaoOficio()) &&
				(!SituacaoOficioMinisterioPublico.EM_RETIFICACAO.equals(model.getSituacaoOficio()))) {
			this.facesUtil.addWarningMessage(null, "Não é possível editar ofícios fora da situação CRIADO.");
			return null;
		}
			beginConversation();
			alteraSituacaoOficio(model);
			carregaDocumentosOficio();


		return facesUtil.redirectToPage("edit.xhtml");
	}

	@Override
	public String cancel(){
		try {
			cancelarEdicaoOficio();
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao cancelar a edição do ofício");
		}
		return super.cancel();
	}

	@Override
	public String viewNew() {
		endConversation();
		beginConversation();
		model = new OficioMinisterioPublico();
		return "new?faces-redirect=true";
	}

	public String viewDefaultOficio() {
		endConversation();
		return facesUtil.redirectToPage("default.xhtml");
	}

	@Override
	public String viewFilter(){
		return super.viewFilter();
	}

	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			return detalhesAnaliseMB.viewDetalhesExterno(model);
		}
	}

	public Boolean esteOficioPossuiDiligenciaParaSerConfirmada(OficioMinisterioPublico oficioMinisterioPublico){
		if(SituacaoOficioMinisterioPublico.EM_DILIGENCIA.equals(oficioMinisterioPublico.getSituacaoOficio()) ) {
			for (DiligenciaWrapper diligenciaWrapper : consumerDiligencia.findDiligenciaByOficio(oficioMinisterioPublico.getId())) {
				switch (diligenciaWrapper.getSituacaoOficioMinisterioPublicoDiligencia()) {
					case ENVIADA:
					case EM_APROVACAO:
						return true;
				}
			}
		}
		return false;
	}

	@Override
	public String viewDelete() {
		return super.viewDelete();
	}

	public List<SituacaoOficioMinisterioPublico> getListSituacaoOficioMp(){
		return Arrays.asList(SituacaoOficioMinisterioPublico.values());
	}

	public String getCaminhoArquivoVisualizador() {
		return caminhoArquivoVisualizador;
	}

	public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
		this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
	}

	public DocumentoOficioMinisterioPublico getDocumento() {
		return documento;
	}

	public void setDocumento(DocumentoOficioMinisterioPublico documento) {
		this.documento = documento;
	}

	public SituacaoOficioMinisterioPublico getSituacaoOficio() {
		return situacaoOficio;
	}

	public void setSituacaoOficio(SituacaoOficioMinisterioPublico situacaoOficio) {
		this.situacaoOficio = situacaoOficio;
	}

	public String analiseExternaDeDiligencias() {

		if(model==null){
			this.facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
			return null;

		} else if(CollectionUtil.ehNuloOuVazio(consumerDiligencia.findDiligenciaByOficio(model.getId()))) {
			facesUtil.addErrorMessage(null, "O ofício selecionado não possui diligências.");
			return null;

		}

		return viewDiligencias();
	}

	public String viewDiligencias() {
		return "diligencias.xhtml?faces-redirect=true";
	}

}
