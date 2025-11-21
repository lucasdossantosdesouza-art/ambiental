package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.naming.NamingException;

import org.richfaces.component.UITree;
import org.richfaces.event.TreeSelectionChangeEvent;

import br.gov.ms.imasul.siriema.bo.IRamoAtividadeBO;
import br.gov.ms.imasul.siriema.entity.RamoAtividade;
import br.gov.ms.imasul.siriema.view.RamoAtividadeNode;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

import com.google.common.collect.Lists;

@Named
@ConversationScoped
public class RamoAtividadeMB extends BaseMB<RamoAtividade> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Inject
	private SecurityMB securityMB;
	
	@EJB IRamoAtividadeBO ramoAtividadeBO;

	private List<RamoAtividadeNode> ramoAtividadeRoot;

	private RamoAtividadeNode currentSelection;
	
	private boolean actionNew = true;

	private RamoAtividade ramoAtividade;
	@Override
	public List<RamoAtividade> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}
	
	@Override
	public void preRenderView() {
		try {
			securityMB.check("MOD_RAMOATIVIDADE",false,"VIEW");
			if (getConversation().isTransient()) {
				getConversation().begin();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}

	}

	public List<RamoAtividadeNode> getRamoAtividadeRoot() {
		try {
			if (ramoAtividadeRoot == null) {
				ramoAtividadeRoot = Lists.newArrayList();
				List<RamoAtividade> roots;

				roots = ramoAtividadeBO.getRootNodes();

				for(RamoAtividade root : roots) {
					ramoAtividadeRoot.add(new RamoAtividadeNode(root, "root"));
				}
			}
		}
	    catch (SGIException e) {
	    	facesUtil.addMessage(e);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return ramoAtividadeRoot;

	}

	public void setRamoAtividadeRoot(List<RamoAtividadeNode> ramoAtividadeRoot) {
		this.ramoAtividadeRoot = ramoAtividadeRoot;
	}

	public void selectionChangeListener(TreeSelectionChangeEvent event) {
        List<Object> selection = new ArrayList<Object>(event.getNewSelection());
        Object currentSelectionKey = selection.get(0);
        UITree tree = (UITree) event.getSource();
        Object storedKey = tree.getRowKey();
        tree.setRowKey(currentSelectionKey);
        currentSelection = (RamoAtividadeNode) tree.getRowData();
        ramoAtividade = currentSelection.getRamoAtividade();
        tree.setRowKey(storedKey);
	}

	@Override
	public String viewNew() {
		actionNew = true;
		model = super.getModelInstance();

		try {
			List<RamoAtividade> roots = ramoAtividadeBO.getRootNodes();

			if (roots.isEmpty()) {
				// Não há Ramo de Atividade raiz, cria sem vínculo.
				model.setRamoAtividade(null);
			} else {
				// Se o usuário não selecionou nada, vincula ao primeiro root.
				if (currentSelection == null) {
					model.setRamoAtividade(roots.get(0));
				} else {
					model.setRamoAtividade(currentSelection.getRamoAtividade());
				}
			}

			if (super.getConversation().isTransient()) {
				super.getConversation().begin();
			}

		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return viewDefault();
		}

		return "new?faces-redirect=true";
	}


	@Override
	public String viewEdit() {
		actionNew = false;
		if (currentSelection != null) {
			model = currentSelection.getRamoAtividade();
			ramoAtividade = model.getRamoAtividade();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar um Ramo de Atividade na árvore.");
			return null;
		}
		return super.viewEdit();
	}

	@Override
	public String viewDetail() {
		if (currentSelection != null) {
			model = currentSelection.getRamoAtividade();
			ramoAtividade = model.getRamoAtividade();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar um Ramo de Atividade na árvore.");
			return null;
		}
		return super.viewDetail();
	}

	@Override
	public String delete() {
		if (currentSelection != null) {
			model = currentSelection.getRamoAtividade();
			ramoAtividade = model.getRamoAtividade();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar um Ramo de Atividade na árvore.");
			return null;
		}
		return super.delete() + "?faces-redirect=true";
	}

	public RamoAtividade getRamoAtividade() {
		return ramoAtividade;
	}
	
	public boolean isActionNew() {
		return actionNew;
	}
	
	@Override
	public String save() {
		model.setRamoAtividade(ramoAtividade);
		return super.save();
	}

	public void setActionNew(boolean actionNew) {
		this.actionNew = actionNew;
	}

	public void setRamoAtividade(RamoAtividade ramoAtividade) {
		this.ramoAtividade = ramoAtividade;
	}

	public RamoAtividadeNode getCurrentSelection() {
		return currentSelection;
	}

	public void setCurrentSelection(RamoAtividadeNode currentSelection) {
		this.currentSelection = currentSelection;
	}
	
	
}