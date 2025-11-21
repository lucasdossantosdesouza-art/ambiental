package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Essa entidade representa um Centro de Informação .
 */

@Entity
@Table(name = "f_CentroInformacao")
@NamedQueries({
	@NamedQuery(name = "CentroInformacao.findAllByCentroInformacaoId", query = "SELECT a FROM CentroInformacao a WHERE a.centroInformacao.id = :id And a.id != a.centroInformacao.id"),
	@NamedQuery(name = "CentroInformacao.findRootNodes", query = "SELECT a FROM CentroInformacao a WHERE a.centroInformacao IS NULL"),
	@NamedQuery(name = "CentroInformacao.findBySigla", query = "SELECT a FROM CentroInformacao a WHERE UPPER(a.sigla) = UPPER(:sigla)"),
	@NamedQuery(name = "CentroInformacao.getChildren", query = "SELECT a FROM CentroInformacao a WHERE a.centroInformacao = :centroInformacao And a.centroInformacao != a")
})
@AttributeOverride(name = "id", column = @Column(name = "pkCentroInformacao"))
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class CentroInformacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Centro de Informação..
	 */
	private String nome;

	/**
	 * Sigla do Centro de Informação..
	 */
	private String sigla;

	/**
	 * Código do Centro de Informação..
	 */
	private Integer codigo;

	@JsonIgnore
	@ManyToOne(targetEntity = CentroInformacao.class)
	@JoinColumn(name = "fkCentroInformacao")
	private CentroInformacao centroInformacao;
	
	/**
	 * Técnico gerente do Centro de Informação.
	 */
	@JoinColumn(name = "gerente_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica gerente;

	/**
	 * @return the pkCentroInformacao
	 */
	public Integer getPkCentroInformacao() {
		return this.id;
	}

	/**
	 * @param pkCentroInformacao
	 *            the pkCentroInformacao to set
	 */
	public void setPkCentroInformacao(Integer pkCentroInformacao) {
		this.id = pkCentroInformacao;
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
	 * @return the sigla
	 */
	public String getSigla() {
		return sigla;
	}

	/**
	 * @param sigla
	 *            the sigla to set
	 */
	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	/**
	 * @return the codigo
	 */
	public Integer getCodigo() {
		return codigo;
	}

	/**
	 * @param codigo
	 *            the codigo to set
	 */
	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	/**
	 * @return the centroInformacao
	 */
	public CentroInformacao getCentroInformacao() {
		return centroInformacao;
	}

	/**
	 * @param centroInformacao
	 *            the centroInformacao to set
	 */
	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	/**
	 * @return the gerente
	 */
	public PessoaFisica getGerente() {
		return gerente;
	}

	/**
	 * @param gerente the gerente to set
	 */
	public void setGerente(PessoaFisica gerente) {
		this.gerente = gerente;
	}
	
	public String getNomeAndSigla(){
		return this.sigla != null ? this.sigla+" - "+this.nome : this.nome;
	}
	
	/**
	 * Entidade que representa os grupos de usuários associados ao centro de informação
	 */
	@OneToMany(mappedBy = "centroInformacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<CentroInformacaoVisibilidade> centroInformacaoVisibilidades = new ArrayList<CentroInformacaoVisibilidade>();
	
	/**
	 * 
	 */
	public List<CentroInformacaoVisibilidade> getCentroInformacaoVisibilidades() {
		return centroInformacaoVisibilidades;
	}
}