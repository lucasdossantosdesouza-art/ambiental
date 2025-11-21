package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IDestinacaoBemApreendidoBO;
import br.gov.ms.imasul.siriema.domain.TipoDestinacaoBem;
import br.gov.ms.imasul.siriema.entity.DestinacaoBemApreendido;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class DestinacaoBemApreendidoMB extends BaseMB<DestinacaoBemApreendido> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private SearchPessoaMB searchPessoaMB;
	
	@EJB
	private IDestinacaoBemApreendidoBO destinacaoBemApreendidoBO;
	
	private Integer id = 0;
	
	public void setId(Integer id){
		this.id = id;
		this.model = destinacaoBemApreendidoBO.findById(DestinacaoBemApreendido.class, id);
	}

	public Integer getId(){
		return this.id;
	}
	
	@Override
	public String viewNew() {
		String retorno = super.viewNew();
		beginConversation();
		return retorno;
	}
	
	@Override
	public String viewEdit() {
		
		if(model != null){
			if(this.model.getValida() == false ){
				this.facesUtil.addWarningMessage(null, "Não é permitido editar uma destinação Cancelada.");
				return null;
			}
			if (this.model.getTipoDestinacao() != null && this.model.getTipoDestinacao().equals(TipoDestinacaoBem.DOACAO) && this.model.getDonatario() != null){
				searchPessoaMB.setAutoCompleteSelected(this.model.getDonatario());
			}
		}
		return super.viewEdit();
	}
	
	@SuppressWarnings("unchecked")
	public String search() {
		if (!filters.isEmpty()) {
			if(searchPessoaMB.getAutoCompleteSelected() != null){
				filters.put("donatario", searchPessoaMB.getAutoCompleteSelected());
			}
			
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				list = destinacaoBemApreendidoBO.findFiltered((Class<DestinacaoBemApreendido>)getModelInstance().getClass(), filters);
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}
	
	public String cancelarDestinacao() {
		try {
			if(this.model.getValida() == false){
				this.facesUtil.addWarningMessage(null, "Esta destinação já encontra-se Cancelada.");
				return null;
			}else{
				this.model = destinacaoBemApreendidoBO.cancelarDestinacao(this.model);
				endConversation();
				return viewDefaultRedirect();
				//return super.save();
			}
		} catch(Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		}
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#save(java.lang.Boolean)
	 */
	@Override
	public String save(Boolean endConversation) {
		try {
			if (this.model.getTipoDestinacao() != null && this.model.getTipoDestinacao().equals(TipoDestinacaoBem.DOACAO)){
				if(!validacaoUtil.assertRequired(searchPessoaMB.getAutoCompleteSelected(), "Donatário - Preenchimento obrigatório").isValid()){
					return null;
				}
				
				this.model.setDonatario((Pessoa)searchPessoaMB.getAutoCompleteSelected());
			}		
			
			destinacaoBemApreendidoBO.save(model);
			if (!getConversation().isTransient() && endConversation) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	@Override
	public List<DestinacaoBemApreendido> getList() {
		try {
			if (list == null) {
				list = destinacaoBemApreendidoBO.getOrderedList();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;		
	}
}