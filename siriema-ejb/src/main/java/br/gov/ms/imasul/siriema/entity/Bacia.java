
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

/**
 * Entidade para representação das Bacias e Sub-Bacias Hidrográficas.
 */
@Entity
@Table(name = "f_Bacia")
@NamedQueries({
	@NamedQuery(name = "Bacia.findAllWithSubbacia", query = "Select a From Bacia a Where a.bacia.id != 1"),
	@NamedQuery(name = "Bacia.findAllByBaciaId", query = "SELECT a from Bacia a Where a.bacia.id = :id And a.id != a.bacia.id"),
	@NamedQuery(name = "Bacia.findRootNodes", query = "SELECT a from Bacia a Where a.bacia IS NULL"),
	@NamedQuery(name = "Bacia.getChildren", query = "SELECT a From Bacia a Where a.bacia = :bacia And a.bacia != a")
})
@AttributeOverride(name = "id", column = @Column(name = "pkBacia"))
public class Bacia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome da Bacia ou Sub-Bacia Hidrográfica.
	 */
	private String nome;


	private Integer idBacia;

	private Integer idBaciaH;

	/**
	 * Representa a Bacia pai
	 */
	@JoinColumn(name = "fkBacia")
	@ManyToOne(targetEntity = Bacia.class)
	private Bacia bacia;
	
	
		
	public Bacia getBacia() {
		return bacia;
	}

	public void setBacia(Bacia bacia) {
		this.bacia = bacia;
	}

	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}
		
	
	public Integer getPkBacia(){
		return this.id;
	}

	public Integer getIdBacia() {
		return idBacia;
	}

	public void setIdBacia(Integer idBacia) {
		this.idBacia = idBacia;
	}

	public Integer getIdBaciaH() {
		return idBaciaH;
	}

	public void setIdBaciaH(Integer idBaciaH) {
		this.idBaciaH = idBaciaH;
	}
}
		