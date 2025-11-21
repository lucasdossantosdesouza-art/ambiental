package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "x_sys")
@AttributeOverride(name = "id", column = @Column(name = "pk_x_sys"))
@NamedQuery(name = "Sistema.findAllSystems", query = "Select s From Sistema s Where s.active = :active Order By s.name")
public class Sistema  extends BaseEntity {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Column(length = 80)
	private String name;

	@Column(length = 4000)
	private String description;

	private String icone;

	private String path;

	private String code;

	private String version;

	private Short active = 1;
	
	public static final short ACTIVE = 1;
	
	public static final short INACTIVE = 0;

	/**
	 * @return the pkSystem
	 */
	public Integer getPkSystem() {
		return id;
	}

	/**
	 * @param pkSystem the pkSystem to set
	 */
	public void setPkSystem(Integer pkSystem) {
		this.id = pkSystem;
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
	 * @return the icone
	 */
	public String getIcone() {
		return icone;
	}

	/**
	 * @param icone the icone to set
	 */
	public void setIcone(String icone) {
		this.icone = icone;
	}

	/**
	 * @return the path
	 */
	public String getPath() {
		return path;
	}

	/**
	 * @param path the path to set
	 */
	public void setPath(String path) {
		this.path = path;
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
	 * @return the version
	 */
	public String getVersion() {
		return version;
	}

	/**
	 * @param version the version to set
	 */
	public void setVersion(String version) {
		this.version = version;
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
