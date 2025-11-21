package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "x_grp")
@NamedQueries( {
		@NamedQuery(name = "Grupo.findAllGroups", query = "Select g From Grupo g Order By g.name"),
		@NamedQuery(name = "Grupo.findGroupByPrimaryKey", query = "Select g From Grupo g Where g.id = :pkGroup"),
		@NamedQuery(name = "Grupo.findAllGroupsByName", query = "Select g From Grupo g Where g.name in :groupNames  Order By g.name"),
		@NamedQuery(name = "Grupo.findGroupByName", query = "Select g From Grupo g Where g.name = :groupName")
})
@AttributeOverride(name = "id", column = @Column(name = "pk_x_grp"))
public class Grupo extends BaseEntity {
	
	private static final long serialVersionUID = 1L;

	public static final Integer ACTIVE = new Integer(1);
	public static final Integer INACTIVE = new Integer(0);

	private String description;

	private Integer active;

	private String name;

	public Integer getPkGroup() {
		return this.id;
	}

	public void setPkGroup(Integer param) {
		this.id = param;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String param) {
		this.description = param;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String param) {
		this.name = param;
	}

	public Integer getActive() {
		return active;
	}

	public void setActive(Integer active) {
		this.active = active;
	}

}
