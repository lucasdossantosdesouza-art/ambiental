package br.gov.ms.imasul.siriema.view;

import java.io.Serializable;

import javax.enterprise.context.Conversation;
import javax.enterprise.context.SessionScoped;
import javax.faces.application.NavigationHandler;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.NodeCollapseEvent;
import org.primefaces.event.NodeExpandEvent;
import org.primefaces.event.NodeSelectEvent;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import br.com.nexen.xfweb.model.Module;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

@Named
@SessionScoped
public class MenuInterno implements Serializable {
	private static final long serialVersionUID = 1L;
	private TreeNode nodes;
	private TreeNode selectedNode;
	private String content;

	@Inject
	private SecurityMB security;

	@Inject
	protected FacesUtil facesUtil;
	
	@Inject
	private Conversation conversation;

	/**
	 * @return the selectedNode
	 */
	public TreeNode getSelectedNode() {
		return selectedNode;
	}

	/**
	 * @param selectedNode
	 *            the selectedNode to set
	 */
	public void setSelectedNode(TreeNode selectedNode) {
		this.selectedNode = selectedNode;
	}

	/**
	 * @return the content
	 */
	public String getContent() {
		return content;
	}

	/**
	 * @param content
	 *            the content to set
	 */
	public void setContent(String content) {
		this.content = content;
	}

	/**
	 * @return O módulo selecionado na árvore
	 */
	public Module getModule() {
		return (Module) this.selectedNode.getData();
	}

	/**
	 * Retorna a página raiz
	 */
	public String viewDefault() {
		return "/default.xhtml?faces-redirect=true";
	}

	/**
	 * Define a página utilizada para exibição do conteudo do modulo
	 */
	public String viewContent(Module module) {
		if (module.getIsLegado()) {
			content = FacesUtil.getContextPath() + "/"
					+ module.getSystem().getPath() + "?ModId="
					+ module.getPkModule() + "&title=" + module.getName();
			return "/jsp" + viewDefault();
		} else {
			content = "/" + module.getSystem().getPath() + "?ModId="
					+ module.getPkModule() + "&faces-redirect=true";
			return content;
		}
	}

	public String redirectJsfForJsp(String path, String moduleName) {
		content = FacesUtil.getContextPath() + "/"
				+ path + "?ModId="
				+ security.getContexto().getPkModule() + "&title="
				+ moduleName;
		return "/jsp" + viewDefault();
	}

	public String redirectJspForJsf(String path) {
		return content = "/" + path + "?ModId="
				+ security.getContexto().getPkModule() + "&faces-redirect=true";
	}

	/**
	 * @return A árvore de módulos
	 */
	public TreeNode getNodes() {
		if (nodes == null) {
			Module root = security.getContexto();
			this.nodes = new DefaultTreeNode(root, null);

			treeTraversal(root, nodes);
		}

		return nodes;
	}

	/**
	 * 
	 */
	public void setNodes(TreeNode nodes) {
		this.nodes = nodes;
	}

	/**
	 * Método recursivo para processamento dos filhos de um node 
	 */
	public void treeTraversal(Module module, TreeNode node) {
		if (!(module.getChildrenList().isEmpty())) {
			for (Module child : module.getChildrenList()) {
				if (security.hasUserPermissionInModule(child.getCode(), false,
						"VIEW")) {
					TreeNode tn = createNode(child, node);
					treeTraversal(child, tn);
				}
			}
		}
	}

	/**
	 * Cria um node baseado em seu tipo de exibição
	 */
	public TreeNode createNode(Module module, TreeNode node) {
		TreeNode tn;
		String path = module.getSystem().getPath();

		if (path == null || path.isEmpty()) {
			tn = new DefaultTreeNode("folder", module, node);
			tn.setSelectable(false);
		} else {
			if (module.getIsLegado()) {
				tn = new DefaultTreeNode("legado", module, node);
			} else {
				tn = new DefaultTreeNode("faces", module, node);
			}
		}

		return tn;
	}

	/**
	 * Evento select da árvore
	 */
	public void onNodeSelect(NodeSelectEvent event) {
		event.getTreeNode().setSelected(true);

		FacesContext context = FacesUtil.getFacesContext();
		Module module = (Module) event.getTreeNode().getData();
		String url = viewContent(module);
		
		if (!this.conversation.isTransient()) {
			conversation.end();
		}

		NavigationHandler handler = context.getApplication().getNavigationHandler();
		handler.handleNavigation(context, null, url);
	}

	/**
	 * Evento select da expand
	 */
	public void onNodeExpand(NodeExpandEvent event) {
		event.getTreeNode().setExpanded(true);
	}

	/**
	 * Evento select da collapse
	 */
	public void onNodeCollapse(NodeCollapseEvent event) {
		event.getTreeNode().setExpanded(false);
		// TODO Definir collapsed para todos os filhos
	}
}
