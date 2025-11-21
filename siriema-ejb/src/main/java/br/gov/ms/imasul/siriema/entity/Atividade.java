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
 * Essa entidade representa uma atividade florestal.
 */
@Entity
@Table(name = "f_Atividade")
@NamedQueries({
	@NamedQuery(name = "Atividade.findAllWithSubatividade", query = "Select a From Atividade a Where a.atividade.id != 1"),
	@NamedQuery(name = "Atividade.findAllByAtividadeId", query = "SELECT a from Atividade a Where a.atividade.id = :id And a.id != a.atividade.id"),
	@NamedQuery(name = "Atividade.findRootNodes", query = "SELECT a from Atividade a Where a.id = 1"),
	@NamedQuery(name = "Atividade.getChildren", query = "SELECT a From Atividade a Where a.atividade = :atividade And a.atividade != a")
})
@AttributeOverride(name = "id", column = @Column(name = "pkAtividade"))
public class Atividade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Esse campo representa o código da atividade florestal, correspondente ao código na tabela de atividades vigente.
	 */
	private String codigo;
		
	/**
	 * Esse campo representa o nome da atividade florestal.
	 */
	private String nome;
		
	/**
	 * 
	 */
	@JoinColumn(name = "fkAtividade")
	@ManyToOne(targetEntity = Atividade.class)
	public Atividade atividade;
				
	/**
	 * 
	 */
	public String getCodigo() {
		return this.codigo;
	}

	/**
	 * 
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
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
		
	/**
	 * 
	 */
	public Atividade getAtividade() {
		return this.atividade;
	}

	/**
	 * 
	 */
	public void setAtividade(Atividade atividade) {
		this.atividade = atividade;
	}
					
}
		