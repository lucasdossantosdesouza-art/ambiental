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

import br.gov.ms.imasul.siriema.bo.IBaciaBO;
import br.gov.ms.imasul.siriema.entity.Bacia;
import br.gov.ms.imasul.siriema.view.BaciaNode;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

import com.google.common.collect.Lists;

/**
 *
 */
@Named
@ConversationScoped
public class BaciaMB extends BaseMB<Bacia> {

	private static final long serialVersionUID = 1L;
	
	@Inject
	private SecurityMB securityMB;
	
	@EJB IBaciaBO baciaBO;

	private List<BaciaNode> baciaRoot;

	private BaciaNode currentSelection;

	private Bacia bacia;
	
	private boolean actionNew = true;
	
	@Override
	public void preRenderView() {
		try {
			securityMB.check("MOD_BACIA",false,"VIEW");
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
		model = super.getModelInstance();

		try {
			List<Bacia> roots = baciaBO.getRootNodes();

			if (roots.isEmpty()) {
				// Não há nenhuma Bacia raiz, cria livremente sem pai
				model.setBacia(null);
			} else {
				// Se o usuário não selecionou nada, vincula ao primeiro nó raiz
				if (currentSelection == null) {
					model.setBacia(roots.get(0));
				} else {
					model.setBacia(currentSelection.getBacia());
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
			model = currentSelection.getBacia();
			bacia = model.getBacia();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar uma Bacia Hidrográfica na árvore.");
			return null;
		}
		return super.viewEdit();
	}

	@Override
	public String viewDetail() {
		if (currentSelection != null) {
			model = currentSelection.getBacia();
			bacia = model.getBacia();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar uma Bacia Hidrográfica na árvore.");
			return null;
		}
		return super.viewDetail();
	}
	

	@Override
	public String delete() {
		if (currentSelection != null) {
			model = currentSelection.getBacia();
			bacia = model.getBacia();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar uma Bacia Hidrográfica na árvore.");
			return null;
		}
		return super.delete() + "?faces-redirect=true";
	}

	public BaciaNode getCurrentSelection() {
		return currentSelection;
	}

	@Override
	public List<Bacia> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}
	
	public List<BaciaNode> getBaciaRoot() {
		try {
			if (this.baciaRoot == null) {
				baciaRoot = Lists.newArrayList();
				List<Bacia> roots;

				roots = baciaBO.getRootNodes();

				for(Bacia root : roots) {
					baciaRoot.add(new BaciaNode(root, "root"));
				}
			}
		}
	    catch (SGIException e) {
	    	facesUtil.addMessage(e);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return baciaRoot;

	}

	public void setBaciaRoot(List<BaciaNode> baciaRoot) {
		this.baciaRoot = baciaRoot;
	}

	public void selectionChangeListener(TreeSelectionChangeEvent event) {
        List<Object> selection = new ArrayList<Object>(event.getNewSelection());
        Object currentSelectionKey = selection.get(0);
        UITree tree = (UITree) event.getSource();
        Object storedKey = tree.getRowKey();
        tree.setRowKey(currentSelectionKey);
        currentSelection = (BaciaNode) tree.getRowData();
        bacia = currentSelection.getBacia();
        tree.setRowKey(storedKey);
	}

	/**
	 * Método utilizado para setar o currentSelection para o atributo current Bacia
	 */
	public void setCurrentBacia() {
		setBacia(getCurrentSelection().getBacia());
//		baciaMB.setBacia(baciaMB.getCurrentSelection().getBacia());
	}
	
	public Bacia getBacia() {
		return bacia;
	}

	public void setBacia(Bacia bacia) {
		this.bacia = bacia;
	}

	public boolean isActionNew() {
		return actionNew;
	}

	public void setActionNew(boolean actionNew) {
		this.actionNew = actionNew;
	}

	@Override
	public String save() {
		model.setBacia(bacia);
		return super.save();
	}
	
	public List<Bacia> getChildren(Bacia bacia){
		try {
			return baciaBO.getChildren(bacia);
		} catch (Exception e) {
			throw e;
		}
	}
}