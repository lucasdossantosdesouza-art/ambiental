
package br.gov.ms.imasul.siriema.mb;

import java.util.Iterator;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaFisicaBO;
import br.gov.ms.imasul.siriema.domain.TipoRelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.RelacaoPessoa;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.UploadUtil;

/**
 * 
 */
@Named
@ConversationScoped
public class RelacaoPessoaMB extends BaseMB<RelacaoPessoa> {

	@Inject @PessoaLoggedIn
	private IPessoa pessoa;
	
	@EJB IPessoaBO pessoaBO;
	
	@EJB IPessoaFisicaBO pessoaFisicaBO;
	
	@Inject UploadUtil uploadUtil;
	
	private UploadedFile arquivo;
	
	private String arquivoSelected;
	
	private String cpfRepresentante;
	
	public void setArquivoSelected(String arquivoSelected) {
		this.arquivoSelected = arquivoSelected;
	}
	
	public String getArquivoSelected() {
		return arquivoSelected;
	}
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	public IPessoa getPessoa() {
		return pessoa;
	}
	
	public void setPessoa(IPessoa pessoa) {
		this.pessoa = pessoa;
	}
	
	public UploadedFile getArquivo() {
		return arquivo;
	}
	
	public void setArquivo(UploadedFile arquivo) {
		this.arquivo = arquivo;
	}
	
	@Override
	public void loadList() {
		list = pessoaBO.getRelacaoPessoaByPessoaAndTipoProcurador((Pessoa)getPessoa());
	}
	
	@Override
	public String save() {
		
		try{
			
			if(model.getRepresentante() == null){
				System.out.println("REPRESENTANTE"+model.getRepresentante());
				this.facesUtil.addErrorMessage(null, "Pessoa - Preenchimento obrigatório");
				return null;
			}
			if(model.getRepresentante().equals((Pessoa)this.getPessoa())){
				this.facesUtil.addErrorMessage(null, "Você não pode ser escolhido como procurador");
				return null;
			}
			if(model.getArquivo() == null){
				this.facesUtil.addErrorMessage(null, "Arquivo - Campo Obrigatório.");
				return null;
			}
			
			if(!model.isPersistent()){
				List<RelacaoPessoa> listRelacaoPessoa = pessoaBO.getRelacaoPessoaByPessoaAndTipoProcurador((Pessoa)this.getPessoa());
				Iterator<RelacaoPessoa> it = listRelacaoPessoa.iterator();
				while(it.hasNext()){
					if(it.next().getRepresentante().equals(model.getRepresentante())){
						this.facesUtil.addErrorMessage(null, "Essa pessoa já está na sua lista de procuradores.");
						return null;
					}
				}
			}
			
			model.setRepresentado((Pessoa)this.getPessoa());
			model.setTipoRelacaoPessoa(TipoRelacaoPessoa.PROCURADOR);
			model = bo.save(model);
			endConversation();
			
			return viewDefaultRedirect();
			
		}catch(SGIErrorException e){
			this.facesUtil.addMessage(e);
			return null;
		}
	}
	
	public void handleSelectPessoaFisica(SelectEvent event){
		if(event.getObject() != null && event.getObject() instanceof Pessoa){
			model.setRepresentante((Pessoa)event.getObject());
			System.out.println("representante"+ model.getRepresentante() );
		}else{
			this.facesUtil.addWarningMessage(null, "Não foi possível associar pessoa");
		}
	}
	
	/**
	 * 
	 */
	public void autoCompleteRepresentante() {
		if (cpfRepresentante == null) {
			model.setRepresentante(null);
		} else {
			try {
				PessoaFisica pessoa = pessoaFisicaBO.findByCPF(cpfRepresentante);
				if (pessoa != null) {
					model.setRepresentante(pessoa);
					cpfRepresentante = null;
				} else {
					facesUtil.addWarningMessage(null, "Nenhum cadastro encontrado para o CPF informado.");
				}
			} catch (SGIException e) {
				facesUtil.addMessage(e);
			}			
		}
	}
	
	public void handleUploadDocumento(FileUploadEvent event){
		if(event.getFile() != null){
			String path = uploadUtil.save(event.getFile());
			setArquivo(event.getFile());
			model.setArquivo(path);
			setArquivoSelected(path);
		}
	}
	
	public void removerArquivo(){
		try{
			uploadUtil.remove(model.getArquivo());
			setArquivo(null);
			setArquivoSelected(null);
			model.setArquivo(null);
		}catch(SGIException e){
			facesUtil.addMessage(e);
		}
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		return super.viewNew();
	}
	
	@Override
	public String viewEdit() {
		if(model != null){
			this.setArquivoSelected(model.getArquivo());
		}
		return super.viewEdit();
	}
	
	@Override
	public String cancel() {
		endConversation();
		return super.cancel();
	}
	
	@Override
	public String viewDetail() {
		return super.viewDetail();
	}
	
	@Override
	public String delete() {
		try{
			pessoaBO.deleteParticipes(model.getRepresentante(), model.getRepresentado());
		}catch(SGIException e){
			e.printStackTrace();
			return null;
		}
		return super.delete();
	}

	public String getCpfRepresentante() {
		return cpfRepresentante;
	}

	public void setCpfRepresentante(String cpfRepresentante) {
		this.cpfRepresentante = cpfRepresentante;
	}
}
				