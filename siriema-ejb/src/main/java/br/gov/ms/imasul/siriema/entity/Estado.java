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
 * <p>
 * Title: Model de representação da entidade EstadoCrud.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um EstadoCrud de um determinado país. .
 * </p>
 */

@Entity
@NamedQueries({
		@NamedQuery(name = "Estado.findAllByPais", query = "Select e From Estado e Where e.pais = :pais"),
		@NamedQuery(name = "Estado.findByEstadoId", query = "Select e From Estado e Where e.id = :id"),
		@NamedQuery(name = "Estado.findByUf", query = "Select e From Estado e Where e.uf = :uf"),
		@NamedQuery(name = "Estado.findAllByNomePais", query = "Select e From Estado e Where e.pais.nome = :nome") })
@Table(name = "f_Estado")
@AttributeOverride(name = "id", column = @Column(name = "pkEstado"))
public class Estado extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do estado..
	 */
	private String nome;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pais.class)
	@JoinColumn(name = "fkPais")
	private Pais pais;

	/**
	 * Uf do estado..
	 */
	private String uf;

	/**
	 * Retorna o valor do pkEstado.
	 * 
	 * @return int
	 */
	public Integer getPkEstado() {
		return this.id;
	}

	/**
	 * Define o valor do atributo pkEstado.
	 * 
	 * @param pkEstado
	 *            Integer
	 */
	public void setPkEstado(Integer pkEstado) {
		this.id = pkEstado;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return int
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return int
	 */
	public String getNomePais() {
		return this.pais.getNome();
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            int
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Define o valor do atributo/objeto pais.
	 * 
	 * @param pais
	 *            Pais
	 */
	public void setPais(Pais pais) {
		this.pais = pais;
	}

	/**
	 * Retorna o valor do atributo uf.
	 * 
	 * @return String
	 */
	public String getUf() {
		return uf;
	}

	/**
	 * Define o valor do atributo uf.
	 * 
	 * @param uf
	 *            String
	 */
	public void setUf(String uf) {
		this.uf = uf;
	}

	/**
	 * Retorna o valor do objeto pais.
	 * 
	 * @return Pais
	 */
	public Pais getPais() {
		return this.pais;
	}
}
