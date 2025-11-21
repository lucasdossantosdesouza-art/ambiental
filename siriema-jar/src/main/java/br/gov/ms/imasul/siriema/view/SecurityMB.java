package br.gov.ms.imasul.siriema.view;

import java.io.IOException;
import java.io.Serializable;
import java.util.StringTokenizer;

import javax.enterprise.context.SessionScoped;
import javax.enterprise.inject.Instance;
import javax.inject.Inject;
import javax.inject.Named;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.model.Module;
import br.com.nexen.xfweb.security.Login;
import br.com.nexen.xfweb.util.SecurityUtil;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.controller.SecurityController;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

/**
 * @author dqmota
 * 
 */
@Named
@SessionScoped
public class SecurityMB implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String SESSION_ATTRIBUTE_LOGIN = "XFWEB_LOGIN";
	private static final String SESSION_ATTRIBUTE_PESSOA = "FLORESTAL.PESSOA";

	private Login login;
	private Pessoa pessoa;
	private Module contexto;
	private String codigo;
	private TipoPessoa profile;
	
	@Inject Instance<SecurityController> controller;
	
	@Inject protected FacesUtil facesUtil;

	public SecurityMB() {
		reload();
	}

	public static Object getSessionLogin() {
		return FacesUtil.getHttpSession().getAttribute(SESSION_ATTRIBUTE_LOGIN);
	}

	public static Object getSessionPessoa() {
		return FacesUtil.getHttpSession().getAttribute(SESSION_ATTRIBUTE_PESSOA);
	}

	public Login getLogin() {
		return login;
	}

	public void setLogin(Login login) {
		this.login = login;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Module getContexto() {
		if(this.login.isExterno()){
			return Module.findByCode(XContext.VariableModule.getVariableByName("FLORESTAL.CONTEXTO.PF"));
		}
		return contexto;
	}

	public void setContexto(Module contexto) {
		this.contexto = contexto;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public boolean isAuthenticated() {
		if (login != null) {
			return true;
		}
		return false;
	}

	public String getUserName() {
		if (isAuthenticated()) {
			return login.getUser().getName();
		}
		return null;
	}

	public String getUserLogin() {
		if (isAuthenticated()) {
			return login.getUser().getLogin();
		}
		return null;
	}
	
	public String getHome() {
		if (isAuthenticated()) {
			String ctx = FacesUtil.getContextPath();
			String home = (ctx.endsWith("/") ? ctx : ctx + "/")
					+ getContexto().getSystem().getPath();
			return home;
		}
		return FacesUtil.getContextPath();
	}
	
	public void toHome() {
		try {
			FacesUtil.getHttpServletResponse().sendRedirect(getHome());
		} catch (IOException e) {
			e.printStackTrace();
		}		
	}
	
	public TipoPessoa getProfile(){
		return profile;
	}
	
	private void setProfile() {
		if (pessoa != null) {
			this.profile = TipoPessoa.values()[pessoa.getTipo()];
		} else {
			this.profile = null;
		}
	}
	
	/**
	 * Valida se o login possui autorização para as certas ações de um módulo
	 * implícito na view
	 * 
	 * @param inclusive
	 *            (requerido) Determina se as permissões passadas devem ser
	 *            todas inclusivas
	 * @param permissions
	 *            (requerido) String de ações do sistema separadas por vírgula
	 * @return <tt>true</tt> somente se o login possuir as permissões para o
	 *         módulo
	 */
	public boolean hasUserPermission(boolean inclusive, String permissions) {
		Boolean granted = false;
		Integer moduleId = new Integer(FacesUtil.getHttpServletRequest().getParameter("ModId"));

		if (isAuthenticated()) {
			if (moduleId != null) {
				Module module = Module.findByPrimaryKey(moduleId);
				StringTokenizer tPermissions = new StringTokenizer(permissions, ",");

				while (tPermissions.hasMoreTokens()) {
					String sPermission = tPermissions.nextToken();

					granted = SecurityUtil.checkPermission(module, login, sPermission);

					if ((inclusive) && (!granted)) {
						break;
					}
					if ((!inclusive) && (granted)) {
						break;
					}
				}
			}
		}
		return granted;
	}

	/**
	 * Valida se o login possui autorização para as certas ações de um módulo
	 * específico
	 * 
	 * @param code
	 *            (requerido) Código do módulo desejado
	 * @param inclusive
	 *            (requerido) Determina se as permissões passadas devem ser
	 *            todas inclusivas
	 * @param permissions
	 *            (requerido) String de ações do sistema separadas por vírgula
	 * @return <tt>true</tt> somente se o login possuir as permissões para o
	 *         módulo
	 */
	public boolean hasUserPermissionInModule(String code, boolean inclusive, String permissions) {
		Boolean granted = false;
		String moduleCode = code;

		if (isAuthenticated()) {
			if (moduleCode != null) {
				Module module = Module.findByCode(moduleCode);
				StringTokenizer tPermissions = new StringTokenizer(permissions, ",");

				while (tPermissions.hasMoreTokens()) {
					String sPermission = tPermissions.nextToken().trim();

					granted = SecurityUtil.checkPermission(module, login, sPermission);

					if ((inclusive) && (!granted)) {
						break;
					}
					if ((!inclusive) && (granted)) {
						break;
					}
				}
			}
		}
		return granted;
	}
	
	public void check(String code, boolean inclusive, String permissions) throws SGIException {
		if (isAuthenticated()) {

			boolean check = hasUserPermissionInModule(code, inclusive, permissions);

			if (check) {
				codigo = code;
			} else {
				toHome();
			}
		}
	}
	
	public void reload() {
		this.login = (Login) getSessionLogin();
		this.pessoa = (Pessoa) getSessionPessoa();
		this.contexto = (getLogin() != null ? getLogin().getUser().getModule() : null);
		setProfile();
	}
	
	public br.gov.ms.imasul.siriema.entity.Pessoa getLoggedIn() {
		return (br.gov.ms.imasul.siriema.entity.Pessoa) controller.get().getLoggedIn();
	}
	
	public void setProfileInterno() {
		if (pessoa.isTecnico()) {
			this.profile = TipoPessoa.TECNICO;			
		}
	}
	
	public void setProfileExterno() {
		if (pessoa.isTecnico()) {
			this.profile = TipoPessoa.FISICA;
		} else {
			setProfile();
		}
	}
	
}