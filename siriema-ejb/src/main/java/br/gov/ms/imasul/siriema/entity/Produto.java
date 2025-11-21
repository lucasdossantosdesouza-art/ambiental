package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@NamedQueries({
	@NamedQuery(name = "Produto.findAllByStatus", query = "SELECT a from Produto a Where a.status = :status")	
})
@Table(name = "f_Produto")
@AttributeOverride(name = "id", column = @Column(name = "pkProduto"))
public class Produto extends BaseEntity{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Produto.
	 */
	private String nome;

	/**
	 * Representa se o produto está habilitado ou desabilitado.
	 */
	@Enumerated(EnumType.ORDINAL)
	private Status status;

	@Enumerated(EnumType.ORDINAL)
	private Tipo tipo;

	public enum Tipo {
		Primario, Derivado, Final
	}

	public enum Status {
		Desabilitado, Habilitado
	}

	/**
	 * Retorna o valor do pkProduto.
	 * 
	 * @return Integer
	 */
	public Integer getPkProduto() {
		return this.id;
	}


	/**
	 * @return the status
	 */
	public Status getStatus() {
		return status;
	}


	/**
	 * @param status the status to set
	 */
	public void setStatus(Status status) {
		this.status = status;
	}


	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do tipo.
	 * 
	 * @return Integer
	 */
	public Tipo getTipo() {
		return tipo;
	}

	/**
	 * Define o valor do atributo tipo.
	 * 
	 * @param tipo
	 *            Integer
	 */
	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}


}
