
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.SortOrder;

import br.gov.ms.imasul.siriema.bo.IProcessoAdministrativoDocumentoBO;
import br.gov.ms.imasul.siriema.domain.SituacaoProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;

/**
 * 
 */
@Named
@ConversationScoped
public class ProcessoAdministrativoDocumentoMB extends BaseMB<ProcessoAdministrativoDocumento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB 
	IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO;
	
	@Inject UploadMB uploadMB;
	@Inject SecurityMB securityMB;
	
	private ProcessoAdministrativo processoAdministrativo = new ProcessoAdministrativo();
	private String caminhoArquivoVisualizador;
	
	private List<String> arquivosProcessosAdministrativos = new ArrayList<String>();
	
	@Override
	public String viewDefault() {
		return "/main/processoadministrativo/anexos/default?faces-redirect=true";
	}
	
	public String viewAnalise() {
		return "/car/analise/analise?faces-redirect=true";
	}
	
	public String viewDefaultAnalise() {
		return "/main/processoadministrativo/anexos/default?faces-redirect=true";
	}
	
	@Override
	public String refreshDefault() {
		return "/main/processoadministrativo/anexos/default?faces-redirect=true";
	}

	@Override
	public String cancel() {
		return viewDefault();
	}
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else if(!securityMB.getLoggedIn().equals(model.getPessoa())){
			this.facesUtil.addWarningMessage(null, "A ação não pode ser executada, pois somente o autor do Anexo pode alterá-lo.");
			return null;
		} else {
			return "edit?faces-redirect=true";
		}
	}

	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			return "detail?faces-redirect=true";
		}
	}
	
	public void validaExclusao(){
		if(this.model == null) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return;
		}
		
		if(!this.model.getPessoa().equals(securityMB.getLoggedIn())) {
			this.facesUtil.addWarningMessage(null, "A ação não pode ser executada, pois somente o autor no Anexo pode excluí-lo.");
			return;
		}
	}

	@Override
	public String save() {
		if(this.model.getArquivo() == null) {
			this.facesUtil.addWarningMessage(null, "Documento Digitalizado - Preenchimento obrigatório.");
			return null;
		}
		
		setupInformacoesDocumento();
		return super.save(false);
	}
	
	public void setupInformacoesDocumento() {
		this.model.setProcessoAdministrativo(processoAdministrativo);
		this.model.setDataAnalise(new Date());
		this.model.setTecnicoResponsavelAnalise((PessoaFisica) securityMB.getLoggedIn());
		this.model.setPessoa(securityMB.getLoggedIn());
		this.model.setSituacao(SituacaoProcessoAdministrativoDocumento.ACEITO);
		this.model.setObrigatorio(true);
		this.model.setAnexoAnalise(true);
	}

	public void uploadDocumento(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			if (this.model != null) {
				String path = this.model.getArquivo();
				if (path != null) {
					path = uploadMB.doUploadWithReplace(event, path);
				} else {
					path = uploadMB.doUpload(event);
				}
				this.model.setArquivo(path);
			}
		}
	}
	
	public List<String> getArquivosProcessosAdministrativos(){
		return arquivosProcessosAdministrativos;
	}
	
	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<ProcessoAdministrativoDocumento>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public List<ProcessoAdministrativoDocumento> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filterss) {
				try {
					datasource = processoAdministrativoDocumentoBO.findAllByProcessoAdministrativo(processoAdministrativo, 
																	new DefaultSorting().sort(sortField, sortOrder.name()), new DefaultPaging(startingAt, maxPerPage));


					setRowCount(processoAdministrativoDocumentoBO.getRowCount(processoAdministrativo).intValue());

				} catch (Exception e) {
					e.printStackTrace();
				}
				
				setPageSize(maxPerPage);
				
				arquivosProcessosAdministrativos.clear();
				for(ProcessoAdministrativoDocumento p: datasource){
					arquivosProcessosAdministrativos.add(p.getArquivo());
				}
				
				return datasource;
			}
		};
	}

	public ProcessoAdministrativo getProcessoAdministrativo() {
		return processoAdministrativo;
	}

	public void setProcessoAdministrativo(ProcessoAdministrativo processoAdministrativo) {
		this.processoAdministrativo = processoAdministrativo;
	}

	public String getCaminhoArquivoVisualizador() {
		return caminhoArquivoVisualizador;
	}

	public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
		this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
	}
}
				