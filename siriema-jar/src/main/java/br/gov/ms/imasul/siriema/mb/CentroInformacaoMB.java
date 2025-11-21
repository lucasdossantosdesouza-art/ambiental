package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.naming.NamingException;

import org.primefaces.event.SelectEvent;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.DualListModel;
import org.primefaces.model.TreeNode;
import org.richfaces.component.UITree;
import org.richfaces.event.TreeSelectionChangeEvent;

import br.gov.ms.imasul.siriema.bo.GrupoBO;
import br.gov.ms.imasul.siriema.bo.ICentroInformacaoBO;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.CentroInformacaoVisibilidade;
import br.gov.ms.imasul.siriema.entity.Grupo;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.view.CentroInformacaoNode;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.annotation.Ucca;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

import com.google.common.collect.Lists;

/**
 *
 */
@Named
@ConversationScoped
public class CentroInformacaoMB extends BaseMB<CentroInformacao> {

	private static final long serialVersionUID = 1L;

	private TreeNode nodes;
	private TreeNode selected;

	@Inject @Ucca
	private CentroInformacao ucca;
	
	@Inject
	private SecurityMB securityMB;
	
	@Inject
	private GrupoBO grupoBO;
	
	@EJB ICentroInformacaoBO centroInformacaoBO;

	private List<CentroInformacaoNode> centroInformacaoRoot;

	private CentroInformacaoNode currentSelection;

	private CentroInformacao centroInformacao;
	
	private boolean actionNew = true;
	
	private DualListModel<Grupo> grupoDualList = new DualListModel<Grupo>();

	private List<Grupo> grupoSourceList = new ArrayList<Grupo>();
	
	private List<Grupo> grupoTargetList = new ArrayList<Grupo>();
	
	@Override
	public void preRenderView() {
		try {
			securityMB.check("MOD_CENTROINFORMACAO",false,"VIEW");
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
			List<CentroInformacao> roots = centroInformacaoBO.getRootNodes();

			if (roots.isEmpty()) {
				// Não há nenhum nó raiz, cria livremente
				model.setCentroInformacao(null);
			} else {
				// Se o usuário não selecionou nada, vincula ao primeiro nó raiz encontrado
				if (currentSelection == null) {
					model.setCentroInformacao(roots.get(0));  // Vincula ao primeiro root
				} else {
					model.setCentroInformacao(currentSelection.getCentroInformacao());
				}
			}

			populateGrupoDualList();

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
			model = currentSelection.getCentroInformacao();
			centroInformacao = model.getCentroInformacao();
			populateGrupoDualList();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar um Centro de Informação na árvore.");
			return null;
		}
		return super.viewEdit();
	}

	@Override
	public String viewDetail() {
		if (currentSelection != null) {
			model = currentSelection.getCentroInformacao();
			centroInformacao = model.getCentroInformacao();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar um Centro de Informação na árvore.");
			return null;
		}
		return super.viewEdit();
	}

	@Override
	public String delete() {
		if (currentSelection != null) {
			model = currentSelection.getCentroInformacao();
			centroInformacao = model.getCentroInformacao();
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar um Centro de Informação na árvore.");
			return null;
		}
		return super.delete() + "?faces-redirect=true";
	}

	public CentroInformacaoNode getCurrentSelection() {
		return currentSelection;
	}

	@Override
	public List<CentroInformacao> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}
	
	public void handleSelectGerente(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			this.getModel().setGerente((PessoaFisica) event.getObject());
		} else {
			this.facesUtil.addInfoMessage(null, "Não foi possivel associar o técnico.");
		}
	}

	public void setNodes(TreeNode nodes) {
		this.nodes = nodes;
	}

	public TreeNode getNodes() {
		try {
			if (nodes == null) {
				TreeNode root = new DefaultTreeNode();
				this.nodes = new DefaultTreeNode(root, null);
				List<CentroInformacao> lista = centroInformacaoBO.getRootNodes();
				for (CentroInformacao centroInformacao : lista) {
					treeTraversalOnlyLeavesSelectable(centroInformacao, nodes);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return nodes;
	}

	public void treeTraversalOnlyLeavesSelectable(CentroInformacao centroInformacao,
			TreeNode node) {
		try {
			TreeNode tn;
			tn = new DefaultTreeNode(centroInformacao, node);
			List<CentroInformacao> lista = centroInformacaoBO.getNodes(centroInformacao.getId());

			if (node.getParent() == null) {
				tn.setExpanded(true);
			}

			if (!(lista.isEmpty())) {
				tn.setSelectable(false);
				for (CentroInformacao child : lista) {
					treeTraversalOnlyLeavesSelectable(child, tn);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public TreeNode getSelected() {
		return selected;
	}

	public void setSelected(TreeNode selected) {
		this.selected = selected;
	}

	public List<CentroInformacaoNode> getCentroInformacaoRoot() {
		try {
			if (this.centroInformacaoRoot == null) {
				centroInformacaoRoot = Lists.newArrayList();
				List<CentroInformacao> roots;

				roots = centroInformacaoBO.getRootNodes();

				for(CentroInformacao root : roots) {
					centroInformacaoRoot.add(new CentroInformacaoNode(root, "root"));
				}
			}
		}
	    catch (SGIException e) {
	    	facesUtil.addMessage(e);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return centroInformacaoRoot;

	}

	public void setCentroInformacaoRoot(List<CentroInformacaoNode> centroInformacaoRoot) {
		this.centroInformacaoRoot = centroInformacaoRoot;
	}

	public void selectionChangeListener(TreeSelectionChangeEvent event) {
        List<Object> selection = new ArrayList<Object>(event.getNewSelection());
        Object currentSelectionKey = selection.get(0);
        UITree tree = (UITree) event.getSource();
        Object storedKey = tree.getRowKey();
        tree.setRowKey(currentSelectionKey);
        currentSelection = (CentroInformacaoNode) tree.getRowData();
        centroInformacao = currentSelection.getCentroInformacao();
        tree.setRowKey(storedKey);
	}
	
	/**
	 * Método para popular a DualList de Grupo
	 */
	private void populateGrupoDualList() {
		try {
			grupoSourceList = grupoBO.findAll(Grupo.class, "name");
			if(this.getModel() != null){
				grupoTargetList = centroInformacaoBO.getGrupos(this.getModel());
			}
			grupoSourceList.removeAll(grupoTargetList);
			grupoDualList = new DualListModel<Grupo>(grupoSourceList, grupoTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			log.error("Erro ao carregar DualList de Grupo em centroInformacaoMB");
		} catch (Exception e){
			log.error("Erro ao carregar DualList de Grupo em centroInformacaoMB");
		}
	}
	
	/**
	 * Método para extrair List de CentroInformacaoVisibilidade da DualList de Grupo
	 */	
	private List<CentroInformacaoVisibilidade> extractGrupoDualList(DualListModel<Grupo> dualList) {
		List<CentroInformacaoVisibilidade> list = new ArrayList<CentroInformacaoVisibilidade>();
		for (Grupo reference : dualList.getTarget()) {
			CentroInformacaoVisibilidade item = new CentroInformacaoVisibilidade();
			item.setGrupo(reference);
			item.setCentroInformacao(model);
			list.add(item);
		}
		return list;
	}
	
	/**
	 * 
	 */
	public DualListModel<Grupo> getGrupoDualList() {
		return grupoDualList;
	}
	
	/**
	 * 
	 */
	public void setGrupoDualList(DualListModel<Grupo> grupoDualList) {
		this.grupoDualList = grupoDualList;
	}
	
	/**
	 * Método utilizado para setar o currentSelection para o atributo centroInforamacao
	 */
	public void setCurrentCentroInformacao() {
		setCentroInformacao(getCurrentSelection().getCentroInformacao());
//		centroInformacaoMB.setCentroInformacao(centroInformacaoMB.getCurrentSelection().getCentroInformacao());
	}
	
	public CentroInformacao getCentroInformacao() {
		return centroInformacao;
	}

	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	public CentroInformacao getUcca() {
		return ucca;
	}

	public boolean isActionNew() {
		return actionNew;
	}

	public void setActionNew(boolean actionNew) {
		this.actionNew = actionNew;
	}

	@Override
	public String save() {
		model.setCentroInformacao(centroInformacao);
		centroInformacaoBO.save(model, extractGrupoDualList(grupoDualList));
		return viewDefaultRedirect();
	}
	
	public List<CentroInformacao> getChildren(CentroInformacao centroInformacao){
		try {
			return centroInformacaoBO.getChildren(centroInformacao);
		} catch (Exception e) {
			throw e;
		}
	}
}