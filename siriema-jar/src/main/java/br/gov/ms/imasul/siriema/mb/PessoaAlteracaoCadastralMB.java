
package br.gov.ms.imasul.siriema.mb;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

import org.apache.commons.lang.StringUtils;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.IPessoaAlteracaoCadastralBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaAlteracaoCadastral;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import br.gov.ms.sgi.crud.view.util.UploadUtil;
 
/**
 * 
 */
@Named
@ConversationScoped
public class PessoaAlteracaoCadastralMB extends BaseMB<PessoaAlteracaoCadastral> {
	
	/**
	 *  
	 */
	private static final long serialVersionUID = 1L;

	@Inject @PessoaLoggedIn
	private IPessoa pessoa;
	
	@Inject
	private SecurityMB securityMB;
	
	@Inject
	UploadUtil uploadUtil;
	
	@Inject
	UploadMB uploadMB;
	
	@Inject
	private DocumentoMB documentoMB;
	
	@EJB 
	IPessoaAlteracaoCadastralBO pessoaAlteracaoCadastralBO;
	
	@EJB
	IPessoaBO pessoaBO;
	
	@EJB IBaseBO<Documento> documentoBo;
	
	private String nome;
	
	private Documento documentoSelected;
	
	private UploadedFile documentoFile;
	
	private List<PessoaDocumento> pessoaDocumentos = new ArrayList<PessoaDocumento>();
	private PessoaDocumento pessoaDocumento;
	
	private List<PessoaAlteracaoCadastral> alteracoesCadastrais = new ArrayList<PessoaAlteracaoCadastral>();
	
	private int idView;
	
	public List<PessoaAlteracaoCadastral> listPessoaAlteracaoCadastrais(Pessoa pessoa){
		try{
			getModel();
			return pessoaBO.getPessoaAlteracaoCadastrais(pessoa);
		}catch(SGIException e){
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	@Override
	public String save() {
		if(validaSave()){			
			try {
				getModel();
				model.setPessoa(getPessoa());
				PessoaAlteracaoCadastral pessoaAlteracaoCadastralsave = pessoaAlteracaoCadastralBO.save(model, pessoaDocumentos, getNome());
				atualizarPessoaDaSessao(pessoaAlteracaoCadastralsave);
				endConversation();
			} catch (SGIException e) {
				facesUtil.addMessage(e);
				return null;
			} catch (Exception e) {
				log.error(e);
			}
			return "detail?faces-redirect=true";
		}
		return null;

	}
	
	public boolean validaSave(){
		
		int contadorErro = 0;
		
		for(PessoaDocumento pessoaDocumento : pessoaDocumentos){
			if(pessoaDocumento.getArquivo() == null){
				facesUtil.addErrorMessage(null, "É necessário adicionar todos os documentos comprobatórios");
				contadorErro += 1;
				
				break;
			}
		}
		
		if(pessoa.getNomePessoa().trim().equals(nome.trim())){
			
			if (securityMB.getProfile().equals(TipoPessoa.FISICA)){
				facesUtil.addErrorMessage(null, "Novo nome deve ser diferente do nome atual.");
				contadorErro += 1;
			}else if (securityMB.getProfile().equals(TipoPessoa.JURIDICA)){
				facesUtil.addErrorMessage(null, "Nova razão social deve ser diferente da razão social atual.");
				contadorErro += 1;
			}
			
		}
		
		if(contadorErro != 0){
			return false;
		}else{
			return true;
		}
	}
	
	private void atualizarPessoaDaSessao(PessoaAlteracaoCadastral pessoaAlteracaoCadastral){
		br.com.nexen.florestal.model.Pessoa pessoa;
		if (securityMB.getProfile().equals(TipoPessoa.FISICA)){
			pessoa = br.com.nexen.florestal.model.Pessoa.findByCpf(pessoaAlteracaoCadastral.getPessoa().getNumeroIdentificacao());			
		}else{
			pessoa = br.com.nexen.florestal.model.PessoaJuridica.findByIdentificacao(pessoaAlteracaoCadastral.getPessoa().getNumeroIdentificacao());
		}
		FacesUtil.getHttpSession().setAttribute("FLORESTAL.PESSOA", pessoa);
		securityMB.reload();
	}
	
	public void viewDocumentoUploaded(PessoaDocumento pessoaDoc) {
		this.pessoaDocumento = pessoaDoc;
	}
	
	public void removeDocumentoUploaded(PessoaDocumento pessoaDocumento){
		try{
			if (StringUtils.isNotEmpty(pessoaDocumento.getArquivo())) {
				uploadMB.removeFile(pessoaDocumento.getArquivo());
				pessoaDocumentos.remove(pessoaDocumento);
			}
		}catch(SGIException e){
			facesUtil.addMessage(e);
		}
	}

	@Override
	public String cancel() {
		endConversation();
		return "detail?faces-redirect=true";
	}
	
	public void imprimirComprovanteAlteracaoNome(Pessoa pessoa){
		alteracoesCadastrais = listPessoaAlteracaoCadastrais(pessoa);
		imprimirComprovanteAlteracaoNome();
	}
	
	public void imprimirComprovanteAlteracaoNome(){
		
		if(alteracoesCadastrais.isEmpty()){
			alteracoesCadastrais = listPessoaAlteracaoCadastrais(getPessoa());
		}
		
		this.model = alteracoesCadastrais.get(alteracoesCadastrais.size() - 1);
	
		if(this.model != null){
			
			ReportUtil reportUtil = new ReportUtil();
			Connection conn = reportUtil.getConnection();
			try{
				Map<String, Object> params = new HashMap<String, Object>();
				HttpServletRequest request = (HttpServletRequest)FacesContext.getCurrentInstance().getExternalContext().getRequest();
				Integer id = pessoaAlteracaoCadastralBO.findLastId(model);
				String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
				params.put("id", id);
				params.put("IMAGE_DIR",  imageDir);
				String report = reportUtil.getCaminhoArquivo() + "/" + "ComprovanteAlteracaoNome.jasper";
				JasperPrint print = JasperFillManager.fillReport(report, params, conn);
				String nome = "doc";
				if (securityMB.getProfile().equals(TipoPessoa.FISICA)){
					nome = "Comprovante_de_alteracao_de_Nome";
				}else if(securityMB.getProfile().equals(TipoPessoa.JURIDICA)){
					nome = "Comprovante_de_alteracao_de_Razaosocial";
				}
				reportUtil.imprimeRelatorio("application/pdf", nome, print);
			}catch(SGIException e){
				facesUtil.addMessage(e);
			} catch (JRException e) {
				e.printStackTrace();
			}finally{
				try{
					conn.close();
				}catch(SQLException e){
					facesUtil.addErrorMessage(null, e.getMessage());
				}
			}
		}
		else{
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
		}
	}
	
	public void uploadDocumentoComprobatorio(FileUploadEvent event) throws SGIException{
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {	
			event.setPhaseId(PhaseId.INVOKE_APPLICATION);
			event.queue();
		} else {
			Integer index = (Integer) event.getComponent().getAttributes().get("uploadAttribute");
			pessoaDocumentos.get(index).setPessoa(getPessoa());
			String path = uploadMB.doUpload(event);
			pessoaDocumentos.get(index).setArquivo(path);
		}
	}
	
	public void ajustarDocumento(Documento doc){
		if(pessoaDocumento != null){
			pessoaDocumento = new PessoaDocumento();			
		}
		this.documentoSelected = doc;
	}
	
	public void cleanPessoaDocumento(){
		if(pessoaDocumento != null){
			pessoaDocumento = new PessoaDocumento();
		}
	}
	
	public void cancelUploadDocumento(){
		if(pessoaDocumento != null){
			removeDocumentoUploaded(pessoaDocumento);
			
			if(pessoaDocumentos.contains(pessoaDocumento)){
				pessoaDocumentos.remove(pessoaDocumento);
			}
		}
	}
	
	public List<PessoaDocumento> getListDocumentoReferenteAPessoa(){
		List<Documento> docs = documentoMB.getListDocumentoReferenteAPessoa();
		if(pessoaDocumentos.isEmpty()){
			pessoaDocumentos = new ArrayList<PessoaDocumento>(docs.size());
			for(Documento doc: docs){
				pessoaDocumentos.add(new PessoaDocumento(doc));
			}
		}
		
		return pessoaDocumentos;
	}
	
	public List<PessoaDocumento> getPessoaDocumentos() {
		return pessoaDocumentos;
	}

	public void setPessoaDocumentos(List<PessoaDocumento> pessoaDocumentos) {
		this.pessoaDocumentos = pessoaDocumentos;
	}

	public UploadedFile getDocumentoFile() {
		return documentoFile;
	}

	public void setDocumentoFile(UploadedFile documentoFile) {
		this.documentoFile = documentoFile;
	}

	public Documento getDocumentoSelected() {
		return documentoSelected;
	}

	public void setDocumentoSelected(Documento documento) {
		this.documentoSelected = documento;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Pessoa getPessoa() {
		return (Pessoa)pessoa;
	}

	public PessoaDocumento getPessoaDocumentoUpload() {
		return pessoaDocumento;
	}

	public void setPessoaDocumentoUpload(PessoaDocumento pessoaDocumentoUpload) {
		this.pessoaDocumento = pessoaDocumentoUpload;
	}

	public int getIdView() {
		return idView;
	}

	public void setIdView(int idView) {
		this.idView = idView;
	}
}
				