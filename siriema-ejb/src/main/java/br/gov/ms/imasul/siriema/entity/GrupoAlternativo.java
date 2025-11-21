package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "x_alt_grp")
@AttributeOverride(name = "id", column = @Column(name = "pk_x_alt_grp"))
@NamedQueries({
		@NamedQuery(name = "GrupoAlternativo.findAllByUsuario", query = "Select a From GrupoAlternativo a Where a.usuario = :usuario"),
		@NamedQuery(name = "GrupoAlternativo.findAllByGrupo", query = "Select a From GrupoAlternativo a Where a.grupo = :grupo")
})
public class GrupoAlternativo extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@ManyToOne(optional = false, targetEntity = Usuario.class)
	@JoinColumn(name = "fk_x_usr")
	private Usuario usuario;

	@ManyToOne(optional = false, targetEntity = Grupo.class)
	@JoinColumn(name = "fk_x_grp")
	private Grupo grupo;

	public GrupoAlternativo() {

	}

	public GrupoAlternativo(Usuario usuario, Grupo grupo) {
		this();
		this.usuario = usuario;
		this.grupo = grupo;
	}

	public Integer getPkAlternativeGroup() {
		return id;
	}

	public void setPkAlternativeGroup(Integer pkAlternativeGroup) {
		this.id = pkAlternativeGroup;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUser(Usuario usuario) {
		this.usuario = usuario;
	}

	public Grupo getGrupo() {
		return grupo;
	}

	public void setGroup(Grupo grupo) {
		this.grupo = grupo;
	}

}
