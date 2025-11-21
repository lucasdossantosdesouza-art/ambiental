package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "x_mod")
@AttributeOverride(name = "id", column = @Column(name = "pk_x_mod"))
@NamedQueries( {
		@NamedQuery(name = "Modulo.findAllModules", query = "Select m From Modulo m Order By m.name"),
		@NamedQuery(name = "Modulo.findAllModulesByModule", query = "Select m From Modulo m Where m.active = :active and m.fatherModule.id = :fkModule Order By m.name"),
		@NamedQuery(name = "Modulo.findRootModule", query = "Select m From Modulo m Where m.fatherModule is null"),
		@NamedQuery(name = "Modulo.findAllModulesByModuleAndName", query = "Select m From Modulo m Where m.fatherModule.id = :fkModule and m.name like :name Order By m.name"),
		@NamedQuery(name = "Modulo.findAllModulesBySystem", query = "Select m From Modulo m Where m.system.id = :fkSystem Order By m.name"),
		@NamedQuery(name = "Modulo.findModuleByCode", query = "Select m From Modulo m Where m.code = :code")})
public class Modulo extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Column(length = 80)
	private String name;

	@Column(length = 20)
	private String code;

	@Column(length = 4000)
	private String description;

	@ManyToOne(targetEntity = Modulo.class)
	@JoinColumn(name = "fk_x_mod")
	private Modulo fatherModule;
	
	@ManyToOne(targetEntity = Sistema.class)
	@JoinColumn(name = "fk_x_sys")
	private Sistema system;
	private Short active = 1;

	@Transient
	public static final Short ACTIVE = 1;
	@Transient
	public static final Short INACTIVE = 0;
	/**
	 * @return the pkModule
	 */
	public Integer getPkModule() {
		return id;
	}
	/**
	 * @param pkModule the pkModule to set
	 */
	public void setPkModule(Integer pkModule) {
		this.id = pkModule;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the code
	 */
	public String getCode() {
		return code;
	}
	/**
	 * @param code the code to set
	 */
	public void setCode(String code) {
		this.code = code;
	}
	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}
	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}
	/**
	 * @return the fatherModule
	 */
	public Modulo getFatherModule() {
		return fatherModule;
	}
	/**
	 * @param fatherModule the fatherModule to set
	 */
	public void setFatherModule(Modulo fatherModule) {
		this.fatherModule = fatherModule;
	}
	/**
	 * @return the system
	 */
	public Sistema getSystem() {
		return system;
	}
	/**
	 * @param system the system to set
	 */
	public void setSystem(Sistema system) {
		this.system = system;
	}
	/**
	 * @return the active
	 */
	public Short getActive() {
		return active;
	}
	/**
	 * @param active the active to set
	 */
	public void setActive(Short active) {
		this.active = active;
	}
	
	
	
	
}
