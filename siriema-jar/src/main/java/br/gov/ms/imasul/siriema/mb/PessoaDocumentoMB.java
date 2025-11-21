
package br.gov.ms.imasul.siriema.mb;

import java.util.Date;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IDocumentoBO;
import org.primefaces.event.FileUploadEvent;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaDocumentoBO;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;

/**
 * 
 */
@Named
@ConversationScoped
public class PessoaDocumentoMB extends BaseMB<PessoaDocumento> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject UploadMB uploadMB;

	@Inject @PessoaLoggedIn IPessoa loggedIn;
	
	@EJB IPessoaDocumentoBO pessoaDocumentoBO;
	
	@EJB IPessoaBO pessoaBO;

	@EJB
	IDocumentoBO documentoBO;
	
	private PessoaDocumento pessoaDocumentoAlteracao;
	private PessoaDocumento pessoaDocumentoUpload;

	public void uploadDocumentoPessoaAlteracao(FileUploadEvent event){
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {	
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		}else{
			pessoaDocumentoAlteracao.setPessoaAlteracaoCadastral(pessoaDocumentoAlteracao.getPessoaAlteracaoCadastral());
			pessoaDocumentoAlteracao.setAtual(Boolean.TRUE);
			pessoaDocumentoAlteracao.setDataDocumento(new Date());
			
			String path = uploadMB.doUpload(event);
			
			pessoaDocumentoAlteracao.setArquivo(path);
		}

	}
	
	public List<PessoaDocumento> listPessoaDocumento(){
		return pessoaBO.getDocumentosAtuais((Pessoa)loggedIn);
	}
	
	public void savePessoaDocumento() {
		pessoaDocumentoAlteracao = pessoaDocumentoBO.save(pessoaDocumentoAlteracao);
	}

	public void preparaAlteracaoDocumento(PessoaDocumento pessoaDocumento){
		pessoaDocumentoAlteracao = pessoaDocumento;
	}
	
	public void viewDocumentoUploaded(PessoaDocumento pessoaDoc) {
		this.pessoaDocumentoUpload = pessoaDoc;
	}
	
	public void viewDocumentoUploaded() {
		String pessoaDocumentoID = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("pessoaDocumentoID");
		if(pessoaDocumentoID != null && !pessoaDocumentoID.isEmpty()){
			Integer id = Integer.valueOf(pessoaDocumentoID);
			pessoaDocumentoUpload = bo.findById(PessoaDocumento.class, id);
		}
	}	

	public PessoaDocumento getPessoaDocumentoAlteracao() {
		return pessoaDocumentoAlteracao;
	}

	public void setPessoaDocumentoAlteracao(PessoaDocumento pessoaDocumentoAlteracao) {
		this.pessoaDocumentoAlteracao = pessoaDocumentoAlteracao;
	}

	public PessoaDocumento getPessoaDocumentoUpload() {
		return pessoaDocumentoUpload;
	}

	public void setPessoaDocumentoUpload(PessoaDocumento pessoaDocumentoUpload) {
		this.pessoaDocumentoUpload = pessoaDocumentoUpload;
	}
	
	public List<PessoaDocumento> getDocumentosAtuaisByPessoa(Pessoa pessoa){
		return pessoaDocumentoBO.findAtuaisByPessoa(pessoa);
	}
}
				