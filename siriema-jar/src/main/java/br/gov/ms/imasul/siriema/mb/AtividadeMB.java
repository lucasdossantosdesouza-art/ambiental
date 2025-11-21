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

import br.gov.ms.imasul.siriema.bo.IAtividadeBO;
import br.gov.ms.imasul.siriema.entity.Atividade;
import br.gov.ms.imasul.siriema.view.AtividadeNode;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

import com.google.common.collect.Lists;

/**
 *
 */
@Named
@ConversationScoped
public class AtividadeMB extends BaseMB<Atividade> {

	private static final long serialVersionUID = 1L;

	@Inject
	private SecurityMB securityMB;

	@EJB
	IAtividadeBO atividadeBO;

	private List<AtividadeNode> atividadeRoot;

	private AtividadeNode currentSelection;

	private Atividade atividade;

	private boolean actionNew = true;

	@Override
	public void preRenderView() {
		try {
			securityMB.check("MOD_ATIVIDADE", false, "VIEW");
			if (getConversation().isTransient()) {
				getConversation().begin();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}

	}

	@Override
	public String viewNew() {
		actionNew = true;
		if (currentSelection == null) {
			facesUtil
					.addInfoMessage(
							null,
							"Favor selecionar a Atividade Florestal superior para criar uma nova Atividade Florestal.");
			return viewDefault();
		} else {
			model = super.getModelInstance();
			model.setAtividade(currentSelection.getAtividade());
			if (super.getConversation().isTransient()) {
				super.getConversation().begin();
			}
			return "new?faces-redirect=true";
		}
	}

	@Override
	public String viewEdit() {
		actionNew = false;
		if (currentSelection != null) {
			model = currentSelection.getAtividade();
			atividade = model.getAtividade();
		} else {
			facesUtil
					.addWarningMessage(null,
							"É necessário selecionar uma Atividade Florestal na árvore.");
			return null;
		}
		return super.viewEdit();
	}

	@Override
	public String viewDetail() {
		if (currentSelection != null) {
			model = currentSelection.getAtividade();
			atividade = model.getAtividade();
		} else {
			facesUtil
					.addWarningMessage(null,
							"É necessário selecionar uma Atividade Florestal na árvore.");
			return null;
		}
		return super.viewDetail();
	}
	
	@Override
	public String viewDelete() {
		if (currentSelection != null) {
			model = currentSelection.getAtividade();
			atividade = model.getAtividade();
		} else {
			facesUtil
					.addWarningMessage(null,
							"É necessário selecionar uma Atividade Florestal na árvore.");
			return null;
		}
		return super.viewDelete();
	}


	@Override
	public String delete() {
		model = currentSelection.getAtividade();
		return super.delete() + "?faces-redirect=true";
	}

	public AtividadeNode getCurrentSelection() {
		return currentSelection;
	}

	@Override
	public List<Atividade> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}

	public List<AtividadeNode> getAtividadeRoot() {
		try {
			if (this.atividadeRoot == null) {
				atividadeRoot = Lists.newArrayList();
				List<Atividade> roots;

				roots = atividadeBO.getRootNodes();

				for (Atividade root : roots) {
					atividadeRoot.add(new AtividadeNode(root, "root"));
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return atividadeRoot;

	}

	public void setAtividadeRoot(List<AtividadeNode> atividadeRoot) {
		this.atividadeRoot = atividadeRoot;
	}

	public void selectionChangeListener(TreeSelectionChangeEvent event) {
		List<Object> selection = new ArrayList<Object>(event.getNewSelection());
		Object currentSelectionKey = selection.get(0);
		UITree tree = (UITree) event.getSource();
		Object storedKey = tree.getRowKey();
		tree.setRowKey(currentSelectionKey);
		currentSelection = (AtividadeNode) tree.getRowData();
		atividade = currentSelection.getAtividade();
		System.out.println(storedKey);
		tree.setRowKey(storedKey);
	}

	/**
	 * Método utilizado para setar o currentSelection para o atributo currentAtividade
	 */
	public void setCurrentAtividade() {
		setAtividade(getCurrentSelection().getAtividade());
	}

	public Atividade getAtividade() {
		return atividade;
	}

	public void setAtividade(Atividade atividade) {
		this.atividade = atividade;
	}

	public boolean isActionNew() {
		return actionNew;
	}

	public void setActionNew(boolean actionNew) {
		this.actionNew = actionNew;
	}

	@Override
	public String save() {
		model.setAtividade(atividade);
		return super.save();
	}

	public List<Atividade> getChildren(Atividade atividade) {
		try {
			return atividadeBO.getChildren(atividade);
		} catch (Exception e) {
			throw e;
		}
	}
}