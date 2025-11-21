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
 * Title: Model de representação da entidade Municipio.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um Município de um determinado
 * EstadoCrud. .
 * </p>
 */

@Entity
@NamedQueries({
		@NamedQuery(name = "Municipio.findAllByEstado", query = "Select m From Municipio m Where m.estado = :estado and m.ativo = true ORDER BY m.nome ASC"),
		@NamedQuery(name = "Municipio.findAllByEstadoId", query = "SELECT a from Municipio a Where a.estado.id = :id ORDER BY a.nome ASC"),
		@NamedQuery(name = "Municipio.findAllByEstadoUf", query = "Select m From Municipio m Where m.estado.uf = :uf ORDER BY m.nome ASC"),
		@NamedQuery(name = "Municipio.findAllByNomeAndEstadoId", query = "SELECT a from Municipio a Where a.nome = :nome AND a.estado.id = :estadoId ORDER BY a.nome ASC"),
		@NamedQuery(name = "Municipio.findAllByCodigoIBGEAndEstadoId", query = "SELECT a from Municipio a Where a.codigoIBGE = :codigoIBGE AND a.estado.id = :estadoId ORDER BY a.nome ASC"),
		@NamedQuery(name = "Municipio.findAllByNomeAndEstado", query = "SELECT a From Municipio a Where a.nome Like :nome AND a.estado = :estado ORDER BY a.nome ASC"),
		@NamedQuery(name = "Municipio.findByCodigoIBGE", query = "SELECT a from Municipio a Where a.codigoIBGE = :codigoIBGE"),
		})
@Table(name = "f_Municipio")
@AttributeOverride(name = "id", column = @Column(name = "pkMunicipio"))
public class Municipio extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do município..
	 */
	private String nome;

	/**
	 * Tamanho do Módulo Fiscal (ha)
	 */
	private Double tamanhoModuloFiscal;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Estado.class)
	@JoinColumn(name = "fkEstado")
	private Estado estado;

	/**
	 * Código do IBGE.
	 */
	private String codigoIBGE;

	private Boolean ativo = true;

	public Municipio() {

	}

	public Municipio(Integer pkMunicipio, String nome) {
		this.setPkMunicipio(pkMunicipio);
		this.setNome(nome);
	}

	/**
	 * Retorna o valor do pkMunicipio.
	 *
	 * @return Integer
	 */
	public Integer getPkMunicipio() {
		return this.id;
	}

	/**
	 * Define o valor do atributo pkMunicipio.
	 *
	 * @param pkMunicipio
	 *            Integer
	 */
	public void setPkMunicipio(Integer pkMunicipio) {
		this.id = pkMunicipio;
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
	 * Define o valor do atributo/objeto estado.
	 *
	 * @param estado
	 *            EstadoCrud
	 */
	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	/**
	 * Retorna o valor do objeto estado.
	 *
	 * @return EstadoCrud
	 */
	public Estado getEstado() {
		return this.estado;
	}

	/**
	 * Retorna o nome do município concatenado com o uf do estado
	 *
	 * @return String
	 */
	public String getNomeCompleto() {
		return this.getNome() + " - " + this.estado.getUf();
	}

	public void setNomeCompleto(String nomeCompleto){}

	/**
	 * Retorna o nome do estado
	 *
	 * @return String
	 */
	public String getNomeEstado() {
		return this.estado.getNome();
	}

	public Double getTamanhoModuloFiscal() {
		return tamanhoModuloFiscal;
	}

	public void setTamanhoModuloFiscal(Double tamanhoModuloFiscal) {
		this.tamanhoModuloFiscal = tamanhoModuloFiscal;
	}

	public String getCodigoIBGE() {
		return codigoIBGE;
	}

	public void setCodigoIBGE(String codigoIBGE) {
		this.codigoIBGE = codigoIBGE;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

}