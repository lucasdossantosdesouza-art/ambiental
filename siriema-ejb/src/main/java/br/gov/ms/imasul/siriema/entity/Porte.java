package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Essa entidade representa o porte da pessoa jurídica. Ex: Entidade Associativa
 * sem fins lucrativos, Microempresa, Empresa de Grande Porte, etc.
 */
@Entity
@Table(name = "f_Porte")
@AttributeOverride(name = "id", column = @Column(name = "pkPorte"))
public class Porte extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Esse campo representa o código da porte, correspondente ao código no
	 * IBAMA.
	 */
	private String codigo;

	/**
	 * Nome do porte.
	 */
	private String nome;

	/**
	 * o limite consumo
	 */
	private Double limiteConsumo;

	/**
	 * unidade de medida.
	 */
	@ManyToOne(targetEntity = Unidade.class)
	@JoinColumn(name = "fkUnidade")
	private Unidade unidade;

	/**
	 * @return the pkPorte
	 */
	public Integer getPkPorte() {
		return this.id;
	}

	/**
	 * @param pkPorte
	 *            the pkPorte to set
	 */
	public void setPkPorte(Integer pkPorte) {
		this.id = pkPorte;
	}

	/**
	 * @return the codigo
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * @param codigo
	 *            the codigo to set
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * @param nome
	 *            the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * @return the limiteConsumo
	 */
	public Double getLimiteConsumo() {
		return limiteConsumo;
	}

	/**
	 * @param limiteConsumo
	 *            the limiteConsumo to set
	 */
	public void setLimiteConsumo(Double limiteConsumo) {
		this.limiteConsumo = limiteConsumo;
	}

	/**
	 * @return the unidade
	 */
	public Unidade getUnidade() {
		return unidade;
	}

	/**
	 * @param unidade
	 *            the unidade to set
	 */
	public void setUnidade(Unidade unidade) {
		this.unidade = unidade;
	}
}
