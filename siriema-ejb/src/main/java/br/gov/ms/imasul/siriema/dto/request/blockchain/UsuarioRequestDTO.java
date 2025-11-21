package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.entity.Grupo;

public class UsuarioRequestDTO {

	private Short administrator;

	private Short administradorAplicativoFiscalizacao;

	private Short active = 1;

	private String description;

	private String email;

	private String login;

	private String name;

	private String password;

	private Grupo group;

	private ModuloRequestDTO module;

	private Integer changePassword;

	private Integer bloqueado;

	public static final Short ACTIVE = 1;

	public static final Short INACTIVE = 0;

	public static final Integer CHANGEPASSWORD_YES = 1;

	public static final Integer CHANGEPASSWORD_NO = 0;

	public static final Integer BLOQUEADO_YES = 1;

	public static final Integer BLOQUEADO_NO = 0;


	public Short getAdministrator() {
		return administrator;
	}

	public void setAdministrator(Short administrator) {
		this.administrator = administrator;
	}

	public Short getAdministradorAplicativoFiscalizacao() {
		return administradorAplicativoFiscalizacao;
	}

	public void setAdministradorAplicativoFiscalizacao(Short administradorAplicativoFiscalizacao) {
		this.administradorAplicativoFiscalizacao = administradorAplicativoFiscalizacao;
	}

	public Short getActive() {
		return active;
	}

	public void setActive(Short active) {
		this.active = active;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Grupo getGroup() {
		return group;
	}

	public void setGroup(Grupo group) {
		this.group = group;
	}

	public ModuloRequestDTO getModule() {
		return module;
	}

	public void setModule(ModuloRequestDTO module) {
		this.module = module;
	}

	public Integer getChangePassword() {
		return changePassword;
	}

	public void setChangePassword(Integer changePassword) {
		this.changePassword = changePassword;
	}

	public Integer getBloqueado() {
		return bloqueado;
	}

	public void setBloqueado(Integer bloqueado) {
		this.bloqueado = bloqueado;
	}

	public static Short getACTIVE() {
		return ACTIVE;
	}

	public static Short getINACTIVE() {
		return INACTIVE;
	}

	public static Integer getChangepasswordYes() {
		return CHANGEPASSWORD_YES;
	}

	public static Integer getChangepasswordNo() {
		return CHANGEPASSWORD_NO;
	}

	public static Integer getBloqueadoYes() {
		return BLOQUEADO_YES;
	}

	public static Integer getBloqueadoNo() {
		return BLOQUEADO_NO;
	}
}