package br.gov.ms.imasul.siriema.mb;

import java.util.*;
import java.io.Serializable;
import java.lang.reflect.Method;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.application.ConfigurableNavigationHandler;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.naming.NamingException;

import br.com.common.util.CollectionUtil;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.DualListModel;
import org.primefaces.model.TreeNode;
import org.primefaces.model.UploadedFile;
import org.richfaces.component.UITree;
import org.richfaces.event.TreeSelectionChangeEvent;

import br.gov.ms.imasul.siriema.bo.CorpoDaguaMunicipioBO;
import br.gov.ms.imasul.siriema.bo.ICorpoDaguaBO;
import br.gov.ms.imasul.siriema.bo.ITipoCorpoDaguaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.CorpoDaguaMunicipio;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.TipoCorpoDagua;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.view.CorpoDaguaNode;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

import com.google.common.collect.Lists;

@Named
@ConversationScoped
public class CorpoDaguaMB extends BaseMB<CorpoDagua> {

	private static final long serialVersionUID = 1L;

	private TreeNode nodes;
	private TreeNode selected;
	private TreeNode selectedPai;
	private DualListModel<Municipio> municipios;

	private List<CorpoDaguaMunicipio> corpoDaguaMunicipios = new ArrayList<CorpoDaguaMunicipio>();

	private CorpoDaguaMunicipio corpoDaguaMunicipio = new CorpoDaguaMunicipio();

	private UploadedFile shapeFileSHP;
	private UploadedFile shapeFileDBF;
	private UploadedFile shapeFileSHX;

	private boolean fromDeclaracao = false;

	private static final List<String> ORDEM_TIPOS =
			Arrays.asList("Fraturada", "Granular", "Fraturada-Granular");


	@Inject MunicipioBO municipioBO;

	@Inject CorpoDaguaMunicipioBO corpoDaguaMunicipioBO;

	@EJB
	private ICorpoDaguaBO corpoDaguaBO;

	@Inject
	private SecurityMB securityMB;

	@Inject
	private GeoUtil geoUtil;

	private List<CorpoDaguaNode> corpoDaguaRoot;

	private CorpoDaguaNode currentSelection;

	@EJB
	private ITipoCorpoDaguaBO tipoCorpoDaguaBO;

	private Integer id;

	private String jsessionid;
	public void setCorpoDaguaMunicipios(
			List<CorpoDaguaMunicipio> corpoDaguaMunicipios) {
		this.corpoDaguaMunicipios = corpoDaguaMunicipios;
	}
	// === NOVO: suporte à árvore Tipo -> Sigla -> Nome ===
	private List<TreeNodeItem> tipoRoots;

	public static class TreeNodeItem implements Serializable {
		private String type;          // "tipo", "sigla" ou "corpo"
		private String label;         // texto exibido no nó
		private Object payload;       // opcional: CorpoDagua ou outro
		private List<TreeNodeItem> children = new ArrayList<TreeNodeItem>();

		public TreeNodeItem() {}
		public TreeNodeItem(String type, String label) {
			this.type = type;
			this.label = label;
		}
		public TreeNodeItem(String type, String label, Object payload) {
			this.type = type;
			this.label = label;
			this.payload = payload;
		}
		public boolean isLeaf() { return children == null || children.isEmpty(); }

		public String getType() { return type; }
		public void setType(String type) { this.type = type; }
		public String getLabel() { return label; }
		public void setLabel(String label) { this.label = label; }
		public Object getPayload() { return payload; }
		public void setPayload(Object payload) { this.payload = payload; }
		public List<TreeNodeItem> getChildren() { return children; }
		public void setChildren(List<TreeNodeItem> children) { this.children = children; }
	}



	public synchronized List<CorpoDaguaNode> getCorpoDaguaRoot() {
		try {
			if (corpoDaguaRoot == null) {
				corpoDaguaRoot = Lists.newArrayList();
				List<CorpoDagua> roots;
				roots = corpoDaguaBO.getRootNodes();
				for (CorpoDagua root : roots) {
					corpoDaguaRoot.add(new CorpoDaguaNode(root, "root"));
				}
			}
		}
		catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return corpoDaguaRoot;
	}

	// ========= árvore existente (mantida) =========

	public TreeNode getTreeNodes() {
		try {
			if (nodes == null) {
				TreeNode root = new DefaultTreeNode();
				this.nodes = new DefaultTreeNode(root, null);
				List<CorpoDagua> lista = corpoDaguaBO.getRootNodes();

				for (CorpoDagua corpo : lista) {
					treeTraversal(corpo, nodes);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return nodes;
	}

	public void treeTraversal(CorpoDagua corpoDagua, TreeNode node) {
		TreeNode tn;
		tn = new DefaultTreeNode(corpoDagua, node);
		if (node.getParent() == null) {
			tn.setExpanded(true);
		}
		try {
			List<CorpoDagua> lista = corpoDaguaBO.getNodes(corpoDagua.getId());
			if (!(lista.isEmpty())) {
				for (CorpoDagua child : lista) {
					treeTraversal(child, tn);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public TreeNode getTreeNodesOnlyLeavesSelectable() {
		try {
			if (nodes == null) {
				TreeNode root = new DefaultTreeNode();
				this.nodes = new DefaultTreeNode(root, null);
				List<CorpoDagua> lista = corpoDaguaBO.getRootNodes();

				for (CorpoDagua corpo : lista) {
					treeTraversalOnlyLeavesSelectable(corpo, nodes);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return nodes;
	}

	public void treeTraversalOnlyLeavesSelectable(CorpoDagua corpoDagua, TreeNode node) {
		try {
			TreeNode tn;
			tn = new DefaultTreeNode(corpoDagua, node);
			List<CorpoDagua> lista = corpoDaguaBO.getNodes(corpoDagua.getId());

			if (node.getParent() == null) {
				tn.setExpanded(true);
			}

			if (!(lista.isEmpty())) {
				tn.setSelectable(false);
				for (CorpoDagua child : lista) {
					treeTraversalOnlyLeavesSelectable(child, tn);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public TreeNode getTreeNodesOnlyAquiferoLeavesSelectable() {
		try {
			if (nodes == null) {
				TreeNode root = new DefaultTreeNode();
				this.nodes = new DefaultTreeNode(root, null);
				List<CorpoDagua> lista = corpoDaguaBO.getRootNodes();

				for (CorpoDagua corpo : lista) {
					treeTraversalOnlyLeavesSelectableFiltroPorTipo(
							corpo, nodes,
							tipoCorpoDaguaBO.findTiposCorposDaguaBySlugs(Arrays.asList("aquifero"))
					);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return nodes;
	}

	public TreeNode getTreeNodesOnlyOutrosLeavesSelectable() {
		try {
			if (nodes == null) {
				TreeNode root = new DefaultTreeNode();
				this.nodes = new DefaultTreeNode(root, null);
				List<CorpoDagua> lista = corpoDaguaBO.getRootNodes();

				for (CorpoDagua corpo : lista) {
					treeTraversalOnlyLeavesSelectableFiltroPorTipo(
							corpo, nodes,
							tipoCorpoDaguaBO.findTiposCorposDaguaBySlugs(Arrays.asList("bacia", "trechoderio", "rio", "ribeirao", "corrego", "subbacia", "outros"))
					);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return nodes;
	}

	public void treeTraversalOnlyLeavesSelectableFiltroPorTipo(CorpoDagua corpoDagua, TreeNode node, List<TipoCorpoDagua> tipos) {
		try {
			TreeNode tn;
			List<CorpoDagua> lista = corpoDaguaBO.getNodes(corpoDagua.getId());

			if (lista.isEmpty()) {
				boolean isTipo = tipos.contains(corpoDagua.getTipoCorpoDagua());
				if (!isTipo) {
					return;
				}
			}
			tn = new DefaultTreeNode(corpoDagua, node);
			if (node.getParent() == null) {
				tn.setExpanded(true);
			}

			if (!(lista.isEmpty())) {
				tn.setSelectable(false);
				for (CorpoDagua child : lista) {
					treeTraversalOnlyLeavesSelectableFiltroPorTipo(child, tn, tipos);
				}
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public TreeNode getSelected() { return selected; }
	public void setSelected(TreeNode selected) {
		if (selected != null) {
			this.setModel((CorpoDagua) selected.getData());
			this.selected = selected;
		}
	}

	public TreeNode getSelectedPai() { return selectedPai; }
	public void setSelectedPai(TreeNode selectedPai) { this.selectedPai = selectedPai; }

	public DualListModel<Municipio> getMunicipios() {
		try {
			Integer id = 22; // RO
			List<Municipio> listaSource = municipioBO.findAllByEstadoId(id);
			List<CorpoDaguaMunicipio> listaMunicipios = corpoDaguaMunicipioBO.findAllByCorpoDagua(this.getModel());
			List<Municipio> listaTarget = new ArrayList<Municipio>();
			for (CorpoDaguaMunicipio cdm : listaMunicipios) {
				listaTarget.add(cdm.getMunicipio());
			}
			listaSource.removeAll(listaTarget);
			municipios = new DualListModel<Municipio>(listaSource, listaTarget);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return municipios;
	}

	public void setMunicipios(DualListModel<Municipio> municipios) { this.municipios = municipios; }

	public UploadedFile getShapeFileSHP() { return shapeFileSHP; }
	public void setShapeFileSHP(UploadedFile shapeFileSHP) { this.shapeFileSHP = shapeFileSHP; }

	public UploadedFile getShapeFileDBF() { return shapeFileDBF; }
	public void setShapeFileDBF(UploadedFile shapeFileDBF) { this.shapeFileDBF = shapeFileDBF; }

	public UploadedFile getShapeFileSHX() { return shapeFileSHX; }
	public void setShapeFileSHX(UploadedFile shapeFileSHX) { this.shapeFileSHX = shapeFileSHX; }

	@Override
	public String save() {
		try {
			handleUpload();

			if (!model.getTipoCorpoDagua().getSlug().equals("aquifero")) {
				setCorpoDaguaMunicipios(new ArrayList<CorpoDaguaMunicipio>());
				List<Municipio> listMunicipio = municipios.getTarget();
				for (Municipio municipio : listMunicipio) {
					CorpoDaguaMunicipio cdm = new CorpoDaguaMunicipio();
					cdm.setMunicipio(municipio);
					getCorpoDaguaMunicipios().add(cdm);
				}
			}

			model = corpoDaguaBO.save(model, getCorpoDaguaMunicipios());

			if (!getConversation().isTransient() && !isFromDeclaracao()) {
				getConversation().end();
			}
			if (isFromDeclaracao()) {
				setFromDeclaracao(false);
				return "/ceurh/declaracaouso/interno/default.xhtml?faces-redirect=true";
			} else {
				return viewDefaultRedirect();
			}

		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}

	@Override
	public String delete() {
		if (model != null) {
			try {
				if (model.getGeometry() != null)
					geoUtil.removerCorpoDagua(model.getId(), model.getGeometry());
				corpoDaguaRoot = null;
				return super.delete();
			} catch (SGIException e) {
				this.facesUtil.addMessage(e);
				return viewDefault();
			} catch (Exception e1) {
				SGIException sgiException = new SGIErrorException("Não foi possivel remover Corpo D'água");
				this.facesUtil.addMessage(sgiException);
				return viewDefault();
			}
		} else {
			return viewDefault();
		}
	}

	@Override
	public List<CorpoDagua> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}

	public List<CorpoDagua> getListAquiferos() {
		try {
			return corpoDaguaBO.findAllAquiferos();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}

	@Override
	public String viewNew() {
		try {
			List<CorpoDagua> roots = corpoDaguaBO.getRootNodes();
			model = super.getModelInstance();

			if (roots.isEmpty()) {
				model.setCorpoDaguaPai(null);
			} else {
				if (currentSelection == null) {
					model.setCorpoDaguaPai(roots.get(0));
				} else {
					model.setCorpoDaguaPai(currentSelection.getCorpoDagua());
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

	public String viewEdit(CorpoDagua corpoDagua) throws SGIErrorException {
		if (corpoDagua == null) {
			facesUtil.addErrorMessage(null, "Corpo D'água da Declaração de Uso inválida.");
			return null;
		}
		setFromDeclaracao(true);
		setModel(corpoDagua);
		return "/main/corpodagua/edit?faces-redirect=true";
	}

	public boolean isFromDeclaracao() { return fromDeclaracao; }
	public void setFromDeclaracao(boolean fromDeclaracao) { this.fromDeclaracao = fromDeclaracao; }

	public void addCorpoDaguaMunicipio() {
		validacaoUtil.assertRequired(getCorpoDaguaMunicipio().getMunicipio(), "Município - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(getCorpoDaguaMunicipio().getReservaExplotavel(), "Reserva Explotável - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(getCorpoDaguaMunicipio().getArea(), "Área - Preenchimento obrigatório.");

		for (CorpoDaguaMunicipio cdm : corpoDaguaMunicipios) {
			if (cdm.getMunicipio().equals(getCorpoDaguaMunicipio().getMunicipio())) {
				facesUtil.addErrorMessage(null, "Não é possível inserir um município já existente.");
				break;
			}
		}

		if (!validacaoUtil.isValid()) return;

		try {
			this.getCorpoDaguaMunicipio().setCorpoDagua(this.model);
			if (this.getCorpoDaguaMunicipio().getVolumeExplotavelAtualMunicipio() == null) {
				this.getCorpoDaguaMunicipio().setVolumeExplotavelAtualMunicipio(this.getCorpoDaguaMunicipio().getReservaExplotavel());
			}

			corpoDaguaMunicipios.add(getCorpoDaguaMunicipio());
			ordenaMunicipios();
			corpoDaguaMunicipio = new CorpoDaguaMunicipio();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	private void ordenaMunicipios() {
		Comparator<CorpoDaguaMunicipio> compareCDM = new Comparator<CorpoDaguaMunicipio>() {
			@Override
			public int compare(CorpoDaguaMunicipio o1, CorpoDaguaMunicipio o2) {
				return o1.getMunicipio().getNome().compareTo(o2.getMunicipio().getNome());
			}
		};
		Collections.sort(corpoDaguaMunicipios, compareCDM );
	}

	public void delCorpoDaguaMunicipio(CorpoDaguaMunicipio cdm) { corpoDaguaMunicipios.remove(cdm); }

	@Override
	public String cancel() {
		if (isFromDeclaracao()) {
			return "/ceurh/declaracaouso/interno/detail?faces-redirect=true";
		} else {
			return viewDefaultRedirect();
		}
	}

	@Override
	public String viewEdit() {
		if (currentSelection != null) {
			model = currentSelection.getCorpoDagua();
			corpoDaguaMunicipio = new CorpoDaguaMunicipio();
			this.corpoDaguaMunicipios = corpoDaguaMunicipioBO.findAllByCorpoDagua(this.getModel());
		} else {
			facesUtil.addWarningMessage(null, "É necessário selecionar um Corpo D'água na árvore.");
			return null;
		}
		return super.viewEdit();
	}

	@Override
	public void preRenderView() {
		try {
			securityMB.check("GERAL_CORPODAGUA", false, "VIEW");
			if (getConversation().isTransient()) {
				getConversation().begin();
			}
			// prepara as raízes da nova árvore
			if (this.tipoRoots == null) {
				buildTipoSiglaNomeRoots();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public List<CorpoDagua> autoComplete(String corpoDaguaAuto) {
		try {
			if (corpoDaguaAuto != null) {
				list = corpoDaguaBO.findAllAutoComplete(corpoDaguaAuto);
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		return list;
	}

	// === SELEÇÃO: árvore antiga (RichFaces com CorpoDaguaNode) ===
	public void selectionChangeListener(TreeSelectionChangeEvent event) {
		List<Object> selection = new ArrayList<Object>(event.getNewSelection());
		Object currentSelectionKey = selection.get(0);
		UITree tree = (UITree) event.getSource();
		Object storedKey = tree.getRowKey();
		tree.setRowKey(currentSelectionKey);
		currentSelection = (CorpoDaguaNode) tree.getRowData();
		tree.setRowKey(storedKey);
		if (model == null) {
			model = currentSelection.getCorpoDagua();
		}
	}

	public void selectionChangeListenerEdit(TreeSelectionChangeEvent event) {
		selectionChangeListener(event);
		model.setCorpoDaguaPai(currentSelection.getCorpoDagua());
	}

	// === NOVO: SELEÇÃO para a árvore Tipo->Sigla->Nome (usa TreeNodeItem) ===
	public void selectionChangeListenerTipos(TreeSelectionChangeEvent event) {
		// Caso você queira reagir à seleção de folhas (corpos) nessa árvore:
		// Aqui não temos UITree.getRowData() fácil como no CorpoDaguaNode,
		// mas normalmente a seleção é lida diretamente na página com var="node".
		// Se você for usar esse listener, mapeie a seleção no componente e
		// recupere o nó corrente conforme necessidade.
	}

	@Override
	public String viewDetail() {
		if (currentSelection != null) {
			setModel(currentSelection.getCorpoDagua());
			this.corpoDaguaMunicipios = corpoDaguaMunicipioBO.findAllByCorpoDagua(this.getModel());
		}
		return super.viewDetail();
	}

	public List<CorpoDagua> listSubBacias() {
		return corpoDaguaBO.findAllSubBacias();
	}

	public List<CorpoDaguaMunicipio> getCorpoDaguaMunicipios() { return corpoDaguaMunicipios; }


	public CorpoDaguaMunicipio getCorpoDaguaMunicipio() { return corpoDaguaMunicipio; }
	public void setCorpoDaguaMunicipio(CorpoDaguaMunicipio corpoDaguaMunicipio) { this.corpoDaguaMunicipio = corpoDaguaMunicipio; }

	public Integer getId() { return id; }
	public void setId(Integer id) {
		this.id = id;
		this.model = corpoDaguaBO.findById(CorpoDagua.class, id);
		viewDetail();
	}

	public String getJsessionid() { return jsessionid; }
	public void setJsessionid(String jsessionid) {
		this.jsessionid = jsessionid;
		String idSession = FacesUtil.getHttpSession().getId();
		FacesContext context = FacesUtil.getFacesContext();
		ConfigurableNavigationHandler handler = (ConfigurableNavigationHandler) context.getApplication().getNavigationHandler();

		if (!jsessionid.equals(idSession)) {
			handler.performNavigation("session_page");
		}
	}

	// === GETTER para o novo default.xhtml ===
	public List<TreeNodeItem> getTipoRoots() {
		if (this.tipoRoots == null) {
			buildTipoSiglaNomeRoots();
		}
		return this.tipoRoots;
	}

	// === MONTA Tipo -> Sigla -> Nome ===
	private void buildTipoSiglaNomeRoots() {
		try {
			// Foco em aquíferos; se quiser geral, troque para um findAll() adequado
			//List<CorpoDagua> todos = corpoDaguaBO.findAllAquiferos();
			List<CorpoDagua> todos = corpoDaguaBO.getRootNodes(); // força dados aparecerem
			Map<String, Map<String, List<CorpoDagua>>> agrupado = new HashMap<String, Map<String, List<CorpoDagua>>>();
			for (CorpoDagua cd : todos) {
				String tipo = normalizarTipo(cd);
				String sigla = safe(getSiglaSafe(cd));

				Map<String, List<CorpoDagua>> porSigla = agrupado.get(tipo);
				if (porSigla == null) {
					porSigla = new HashMap<String, List<CorpoDagua>>();
					agrupado.put(tipo, porSigla);
				}
				List<CorpoDagua> lista = porSigla.get(sigla);
				if (lista == null) {
					lista = new ArrayList<CorpoDagua>();
					porSigla.put(sigla, lista);
				}
				lista.add(cd);
			}

			List<String> tiposOrdenados = new ArrayList<String>(agrupado.keySet());
			Collections.sort(tiposOrdenados, new Comparator<String>() {
				@Override
				public int compare(String a, String b) {
					int ia = ORDEM_TIPOS .indexOf(a);
					int ib = ORDEM_TIPOS.indexOf(b);
					ia = ia >= 0 ? ia : Integer.MAX_VALUE;
					ib = ib >= 0 ? ib : Integer.MAX_VALUE;
					if (ia != ib) return ia - ib;
					return a.compareToIgnoreCase(b);
				}
			});

			List<TreeNodeItem> tipos = new ArrayList<TreeNodeItem>();

			for (String tipo : tiposOrdenados) {
				TreeNodeItem tipoNode = new TreeNodeItem("tipo", tipo);

				Map<String, List<CorpoDagua>> porSigla = agrupado.get(tipo);
				List<String> siglas = new ArrayList<String>(porSigla.keySet());
				Collections.sort(siglas, new Comparator<String>() {
					@Override
					public int compare(String a, String b) {
						String aa = (a == null || a.trim().isEmpty()) ? "ZZZ" : a;
						String bb = (b == null || b.trim().isEmpty()) ? "ZZZ" : b;
						return aa.compareToIgnoreCase(bb);
					}
				});

				for (String sigla : siglas) {
					String labelSigla = (sigla == null || sigla.trim().isEmpty()) ? "(Sem sigla)" : sigla;
					TreeNodeItem siglaNode = new TreeNodeItem("sigla", labelSigla);

					List<CorpoDagua> corpos = porSigla.get(sigla);
					Collections.sort(corpos, new Comparator<CorpoDagua>() {
						@Override
						public int compare(CorpoDagua o1, CorpoDagua o2) {
							return safe(o1.getNome()).compareToIgnoreCase(safe(o2.getNome()));
						}
					});

					for (CorpoDagua cd : corpos) {
						TreeNodeItem leaf = new TreeNodeItem("corpo", safe(cd.getNome()), cd);
						siglaNode.getChildren().add(leaf);

					}

					tipoNode.getChildren().add(siglaNode);
				}

				tipos.add(tipoNode);
			}

			this.tipoRoots = tipos;

		} catch (SGIException e) {
			facesUtil.addMessage(e);
			this.tipoRoots = Collections.<TreeNodeItem>emptyList();
		}
	}

	// normaliza o tipo (Fraturada | Granular | Fraturada-Granular | fallback)
	private String normalizarTipo(CorpoDagua cd) {
		String base = "";
		if (cd != null && cd.getTipoCorpoDagua() != null) {
			TipoCorpoDagua t = cd.getTipoCorpoDagua();
			if (t.getNome() != null) base = t.getNome();
			if ((base == null || base.trim().isEmpty()) && t.getSlug() != null) base = t.getSlug();
		}
		String t = safe(base).toLowerCase(Locale.ROOT);
		if (t.contains("fratur") && t.contains("granul")) return "Fraturada-Granular";
		if (t.contains("fratur")) return "Fraturada";
		if (t.contains("granul")) return "Granular";
		return (base == null || base.trim().isEmpty()) ? "(Sem tipo)" : base;
	}

	// tenta ?sigla? por reflection (ajuste para getters específicos se preferir)
	private String getSiglaSafe(CorpoDagua cd) {
		if (cd == null) return "";
		String[] candidates = new String[] {
				"getSigla", "getCodigo", "getCode", "getRotulo", "getAbreviacao",
				"getUheAfl", "getUHeAfl", "getUhe", "getUnidadeSigla"
		};
		Class<?> cls = cd.getClass();
		for (String mName : candidates) {
			try {
				java.lang.reflect.Method m = cls.getMethod(mName);
				Object val = m.invoke(cd);
				if (val != null) {
					String s = String.valueOf(val).trim();
					if (!s.isEmpty()) return s;
				}
			} catch (Exception ignore) { }
		}
		return "";
	}

	// nome do aquífero (3º nível) com fallbacks
	private String getNomeAquiferoSafe(CorpoDagua cd) {
		if (cd == null) return "";
		String[] candidates = new String[] {
				"getNomeAquifero", "getNomeUnida", "getNomeUnidade", "getNomeFormacao",
				"getNome", "getDescricao", "getDescricaoLonga"
		};
		Class<?> cls = cd.getClass();
		for (String mName : candidates) {
			try {
				java.lang.reflect.Method m = cls.getMethod(mName);
				Object val = m.invoke(cd);
				if (val != null) {
					String s = String.valueOf(val).trim();
					if (!s.isEmpty()) return s;
				}
			} catch (Exception ignore) { }
		}
		return "";
	}
	private String safe(String s) { return (s == null) ? "" : s.trim(); }



}