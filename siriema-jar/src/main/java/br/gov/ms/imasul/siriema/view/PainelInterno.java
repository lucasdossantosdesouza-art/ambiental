package br.gov.ms.imasul.siriema.view;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import javax.enterprise.context.Conversation;
import javax.enterprise.context.SessionScoped;
import javax.faces.application.NavigationHandler;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.model.DashboardColumn;
import org.primefaces.model.DashboardModel;
import org.primefaces.model.DefaultDashboardColumn;
import org.primefaces.model.DefaultDashboardModel;

import br.com.nexen.xfweb.model.Module;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

@Named
@SessionScoped
public class PainelInterno implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject Conversation conversation;
	@Inject MenuInterno menuInterno;
	@Inject SecurityMB security;
	
	private DashboardModel model;
	private DashboardColumn column1 = new DefaultDashboardColumn();  
	private DashboardColumn column2 = new DefaultDashboardColumn();  
	private DashboardColumn column3 = new DefaultDashboardColumn();  
	
	private List<Module> listaModules = new ArrayList<Module>();

	/**
	 * Retorna a página raiz
	 */
	public String viewDefault() {
		return "/default.xhtml?faces-redirect=true";
	}
	
	public void setModel(DashboardModel model) {
		this.model = model;
	}
	
	/**
	 * @return A árvore de módulos
	 */
	public DashboardModel getModel() {
		if(model == null){
			Module painel = Module.findByCode("PAINEL");
			if (painel != null) {
				this.model = new DefaultDashboardModel();
				//comentado para ocultar item no dashboard painel do usuário
				//addColunasDashboard(painel, model);
				model.addColumn(column1);
				model.addColumn(column2);
				model.addColumn(column3);
			}
		}
		return model;
	}

	/**
	 * Método para adicionar módulos em colunas do dashboard
	 */
	public void addColunasDashboard(Module module, DashboardModel model) {
		if (!(module.getChildrenList().isEmpty())) {
			int col = 3;
			String componentId;
			for (Module child : module.getChildrenList()) {
					listaModules.add(child);
					componentId = "painel_module"+child.getPkModule();
					if(col == 3){
						column3.addWidget(componentId);
						col--;
					}
			}
		}
	}

	public List<Module> getListaModules() {
		getModel();
		return listaModules;
	}

	public void setListaModules(List<Module> listaModules) {
		this.listaModules = listaModules;
	}
	
	/**
	 * 
	 */
	public String viewContent(Module module) {
		String content;
		if (module.getIsLegado()) {
			content = FacesUtil.getContextPath() + "/" + parsePath(module);
			menuInterno.setContent(content);
			return "/jsp" + viewDefault();
		} else {
			content = "/" + module.getSystem().getPath() + "?ModId=" + module.getPkModule() + "&faces-redirect=true";
			menuInterno.setContent(content);
			return content;
		}
	}
	
	/**
	 * 
	 */
	public void view(Module module) {
		FacesContext context = FacesUtil.getFacesContext();
		String url = viewContent(module);
		
		if (!this.conversation.isTransient()) {
			conversation.end();
		}

		NavigationHandler handler = context.getApplication().getNavigationHandler();
		handler.handleNavigation(context, null, url);
	}
	
	/**
	 * 
	 */
	private String parsePath(Module module) {
		String path = module.getSystem().getPath();
		
		try {
			Pattern pattern = Pattern.compile("\\{(PESSOA|MODULE)(\\[(.+)\\])?\\}");
			Matcher matcher = pattern.matcher(path);
			while (matcher.find()) {
				if ("MODULE".equals(matcher.group(1))) {
					String modId = "";
					if (matcher.group(3) != null) {
						modId = Module.findByCode(matcher.group(3)).getPkModule().toString();
					}
					path = path.replace(matcher.group(), modId);
				}
				if ("PESSOA".equals(matcher.group(1))) {
					String pessoaId = security.getPessoa().getPkPessoa().toString();
					path = path.replace(matcher.group(), pessoaId);
				}
			}
		} catch (PatternSyntaxException e) {
			e.printStackTrace();
			return null;
		}
		
		return path;
	}
	
}
