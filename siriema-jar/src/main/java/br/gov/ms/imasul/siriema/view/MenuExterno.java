package br.gov.ms.imasul.siriema.view;

import java.io.IOException;
import java.io.Serializable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import javax.ejb.EJB;
import javax.enterprise.context.Conversation;
import javax.enterprise.context.SessionScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.component.accordionpanel.AccordionPanel;
import org.primefaces.context.RequestContext;
import org.primefaces.event.TabChangeEvent;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.model.Module;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.domain.PorteEmpresa;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.PessoaRamoAtividade;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * @author dqmota
 * 
 */
@Named
@SessionScoped
public class MenuExterno implements Serializable {
	private static final long serialVersionUID = 1L;
	private Module selected;
	private String content;
	private String activeIndex = "";
	private final String MOD_LICENCIAMENTO = "MOD_LICENCIAMENTO_AMBIENTAL";
	public static Properties prop = new Properties();

	private static final List<String> ativaComCAF = Arrays.asList(
			"EXT_ITEM_SIT", "EXT_ITEM_PRO", "EXT_ITEM_TMF", "EXT_ITEM_TMF_DES");

	private static final List<String> desativaComCAF = Arrays
			.asList("EXT_ITEM_CAF");
	
	private static final List<String> atividadesTFRM = Arrays.asList("EXTRAÇÃO DE MINÉRIO DE FERRO",
			"EXTRAÇÃO DE MINERAIS METÁLICOS NÃO-FERROSOS", "EXTRAÇÃO DE PEDRA, AREIA E ARGILA", "EXTRAÇÃO DE OUTROS MINERAIS NÃO-METÁLICOS");
	
	private static final List<PorteEmpresa> portesTFRMExterno = Arrays.asList(PorteEmpresa.DEMAIS, PorteEmpresa.EMPRESADEMEDIOPORTE, PorteEmpresa.EMPRESADEGRANDEPORTE);

	@Inject
	private SecurityMB security;
	
	@Inject
	private Conversation conversation;
	
	@EJB
	private IPessoaBO pessoaBO;
	
	private List<Module> secoes;

	/**
	 * @return the selected
	 */
	public Module getSelected() {
		return selected;
	}

	/**
	 * @param selected
	 *            the selected to set
	 */
	public void setSelected(Module selected) {
		this.selected = selected;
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
	 * @return the activeIndex
	 */
	public String getActiveIndex() {
		return activeIndex;
	}

	/**
	 * @param activeIndex
	 *            the activeIndex to set
	 */
	public void setActiveIndex(String activeIndex) {
		this.activeIndex = activeIndex;
	}

	/**
	 * 
	 */
	public String viewDefault() {
		return "/externo.xhtml?faces-redirect=true";
	}

	/**
	 * 
	 */
	public String viewContent(Module module) {
		//Verifica se é um sistema externo
		if (module.getSystem().getName().toUpperCase().startsWith("SYS_EXT")){
			try {
				String urlDestino = module.getSystem().getPath();
				if (MOD_LICENCIAMENTO.equals(module.getCode())){
					String login = security.getLogin().getUser().getLogin();
					urlDestino += "&login=" + login;
				}
				String script = "window.open('" + urlDestino + "', '_blank');";
				RequestContext.getCurrentInstance().execute(script);
			}catch (Exception e){
				e.printStackTrace();
			}
			return null;
		}else if (module.getIsLegado()) {
			content = FacesUtil.getContextPath() + "/"
					+ module.getSystem().getPath() + "?ModId="
					+ security.getContexto().getPkModule() + "&title="
					+ module.getName();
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

	/**
	 * Lista dos módulos agregadores no menu. Normalmente estes módulos serão
	 * apenas Pastas (sem uma página associada). O grupo do usuário precisa
	 * possuir permissão VIEW para que um módulo faça parte da lista.
	 */
	public List<Module> getSecoes() {
		if (secoes == null) {
			secoes = new ArrayList<Module>();
			Module module = Module.findByCode("EXT_MENU");

			if (module != null && !module.getChildrenList().isEmpty()) {

				for (Module child : module.getChildrenList()) {
					if (security.hasUserPermissionInModule(child.getCode(),
							false, "VIEW")) {
						secoes.add(child);
					}
				}
			}

		}

		return secoes;
	}

	/**
	 * Lista dos módulos filhos de um módulo agregador. O grupo do usuário
	 * precisa possuir permissão VIEW para que um módulo faça parte da lista.
	 * Demais permissões devem ser tratadas diretamente na página que módulo
	 * esteja associado.
	 */
	public List<Module> subitens(Module module) {
		List<Module> itens = new ArrayList<Module>();

		if (module != null && !module.getChildrenList().isEmpty()) {

			for (Module child : module.getChildrenList()) {
				boolean adiciona = false;

				if (security.hasUserPermissionInModule(child.getCode(), false,
						"VIEW")) {
					adiciona = true;

					/* Validação de subitens que requerem CAF */
					if (ativaComCAF.contains(child.getCode()) && !hasCAF()) {
						adiciona = false;
					}
					/* Validação de subitens que são desativados com CAF */
					if (desativaComCAF.contains(child.getCode()) && hasCAF()) {
						adiciona = false;
					}
					
					if (child.getCode().equals("MOD_EXT_DECLARACAOTFRM") && !validaTFRM()) {
						adiciona = false;
					}
				}

				if (adiciona) {
					itens.add(child);
				}
			}
		}

		return itens;
	}

	private boolean hasCAF() {
		Pessoa pessoa = security.getPessoa();
		if (pessoa != null) {
			Caf caf = pessoa.getCaf();
			if (caf != null && caf.getStatus() == Caf.ATIVO) {
				return true;
			}
		}
		return false;
	}
	
	private boolean validaTFRM() {
		br.gov.ms.imasul.siriema.entity.Pessoa pessoaNovo = security.getLoggedIn();
		
		if(!pessoaNovo.isJuridica()){
			return false;
		}
		
		if (((PessoaJuridica)pessoaNovo).getPorteEmpresa() == null || portesTFRMExterno.contains(((PessoaJuridica)pessoaNovo).getPorteEmpresa())) {
			List<PessoaRamoAtividade> pessoaRamoAtividades = pessoaBO.getPessoaRamoAtividades(pessoaNovo);
			for (PessoaRamoAtividade pessoaRamoAtividade : pessoaRamoAtividades) {
				if (atividadesTFRM.contains(pessoaRamoAtividade.getRamoAtividade().getNome())) {
					return true;
				}
			}
		}
		
		return false;
	}

	public void onTabChange(TabChangeEvent event) {
		String index = ((AccordionPanel) event.getComponent()).getActiveIndex();
		activeIndex = index;
	}
	
	public void endConversation()  {
		if (!this.conversation.isTransient()) {
			this.conversation.end();
		}
	}
}
