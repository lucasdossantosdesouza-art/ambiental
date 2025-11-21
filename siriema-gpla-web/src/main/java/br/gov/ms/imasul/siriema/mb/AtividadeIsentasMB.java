
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.ValueChangeEvent;
import javax.inject.Inject;
import javax.inject.Named;
import javax.naming.NamingException;

import org.richfaces.component.UITree;
import org.richfaces.event.TreeSelectionChangeEvent;

import br.gov.ms.imasul.siriema.bo.IAtividadeIsentaBO;
import br.gov.ms.imasul.siriema.entity.AtividadeIsentas;
import br.gov.ms.imasul.siriema.view.AtividadeIsentaNode;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

import com.google.common.collect.Lists;

/**
 * 
 */
@Named
@ConversationScoped
public class AtividadeIsentasMB extends BaseMB<AtividadeIsentas> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IAtividadeIsentaBO atividadeIsentaBO;
	@Inject SecurityMB securityMB;
	
	private AtividadeIsentaNode currentSelection;
	private List<AtividadeIsentaNode> atividadeIsentaRoot;
	
	private Boolean tipoFilho = true;
	
	public void selectionChangeListener(TreeSelectionChangeEvent event) {
        List<Object> selection = new ArrayList<Object>(event.getNewSelection());
        Object currentSelectionKey = selection.get(0);
        UITree tree = (UITree) event.getSource();
        Object storedKey = tree.getRowKey();
        tree.setRowKey(currentSelectionKey);
        currentSelection = (AtividadeIsentaNode) tree.getRowData();
        tree.setRowKey(storedKey);
        if(model == null){
        	model = currentSelection.getAtividadeIsenta();
        }
	}

	public synchronized List<AtividadeIsentaNode> getAtividadeIsentaRoot() {
		try {
			if (atividadeIsentaRoot == null) {
				atividadeIsentaRoot = Lists.newArrayList();
				List<AtividadeIsentas> roots;

				roots = atividadeIsentaBO.getRootNodes();

				for(AtividadeIsentas root : roots) {
					atividadeIsentaRoot.add(new AtividadeIsentaNode(root, "root"));
				}
			}
		}
	    catch (SGIException e) {
	    	facesUtil.addMessage(e);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return atividadeIsentaRoot;
   }
	
	@Override
	public String viewNew() {
		
		if (currentSelection == null) {
			facesUtil.addInfoMessage(null, "Favor selecionar a Atividade Isenta Pai para criar uma nova Atividade Isenta.");
			return viewDefault();
		}else{
			model = getModelInstance();

			if(model.getAtivo() == null){
				model.setAtivo(true);
			}

			model.setAtividadesIsentas(currentSelection.getAtividadeIsenta());
			if (super.getConversation().isTransient()) {
				beginConversation();
			}
			return "new?faces-redirect=true";
		}
	}
	
	@Override
	public String viewEdit() {
		if (currentSelection != null) {
			model = currentSelection.getAtividadeIsenta();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar uma Atividade Isenta na árvore.");
			return viewDefault();
		}
		
		return super.viewEdit();
	}
	
	public void selectionChangeListenerEdit(TreeSelectionChangeEvent event) {
		selectionChangeListener(event);
		model.setAtividadesIsentas(currentSelection.getAtividadeIsenta());
	}

	@Override
	public String viewDetail() {
		if (currentSelection != null) {
			setModel(currentSelection.getAtividadeIsenta());
		}
		return super.viewDetail();
	}
	
	@Override
	public void preRenderView() {
		try {
			securityMB.check("MOD_ATIVIDADEISENTAS",false,"VIEW");
			if (getConversation().isTransient()) {
				getConversation().begin();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}

	}
	
	public void toggleAtividadeIsenta(){
		if(currentSelection != null){
			model = currentSelection.getAtividadeIsenta();
			atividadeIsentaBO.toggle(model);
		}else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
		}
	}
	
	public void changeTreeNode(ValueChangeEvent event){
		tipoFilho = (Boolean) event.getNewValue();
	}

	public Boolean getTipoFilho() {
		return tipoFilho;
	}

	public void setTipoFilho(Boolean tipoFilho) {
		this.tipoFilho = tipoFilho;
	}

	public void validaAtivarOuDesativar(){
		if(currentSelection == null){
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
		}
	}
}
				