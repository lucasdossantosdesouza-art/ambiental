/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * @author Helton M. Leite
 * @version 1.0
 * @see Imovel
 * @see Pessoa
 */

@Entity
@Table(name = "f_PessoaImovel")
@AttributeOverride(name = "id", column = @Column(name = "pkPessoaImovel"))
@NamedQueries( {
	@NamedQuery(name = "PessoaImovel.findAllByImovel", query = "Select a From PessoaImovel a Where a.imovelPessoa = :imovel"),
	@NamedQuery(name = "PessoaImovel.findPessoaImovelByImovel", query = "Select pi From PessoaImovel pi "
		+ " Where pi.imovelPessoa.id = :fkImovel"),
	@NamedQuery(name = "findPessoaImovelByImovelAndPessoa", query = "Select pi From PessoaImovel pi "
		+ " Where pi.imovelPessoa.id = :fkImovel" + " And pi.pessoa.id = :fkPessoa") })
public class PessoaImovel extends BaseEntity {

	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Imovel.class, cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "fkImovel")
	@JsonBackReference(value = "Imovel.pessoaImoveis")
	private Imovel imovelPessoa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	@JsonBackReference(value = "Pessoa.pessoaImoveis")
	private Pessoa pessoa;

	public static final int YES = 1;

	/**
	 * Representa o tipo de imóvel Urbano.
	 */
	public static final int NO = 0;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = RelacaoPosse.class)
	@JoinColumn(name = "fkRelacaoPosse")
	private RelacaoPosse relacaoPosse;

	@Transient
	private Boolean delete;
	
	public RelacaoPosse getRelacaoPosse() {
		return relacaoPosse;
	}

	public void setRelacaoPosse(RelacaoPosse relacaoPosse) {
		this.relacaoPosse = relacaoPosse;
	}

	/**
	 * Retorna o valor do pkPessoaImovel.
	 * 
	 * @return Integer
	 */
	public Integer getPkPessoaImovel() {
		return id;
	}

	/**
	 * Define o valor do atributo pkPessoaImovel.
	 * 
	 * @param pkPessoaImovel
	 *            Integer
	 */
	public void setPkPessoaImovel(Integer pkPessoaImovel) {
		this.id = pkPessoaImovel;
	}



	/**
	 * Define o valor do atributo/objeto pessoa.
	 * 
	 * @param pessoa
	 *            Pessoa
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	/**
	 * Retorna o valor do objeto pessoa.
	 * 
	 * @return Pessoa
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}
	
	public String getPessoaRelacaoPosse() {
		return this.pessoa.getPkPessoa().toString()+"#"+this.relacaoPosse.getPkRelacaoPosse().toString();
	}
	
	public String getNomePessoaRelacaoPosse() {
		return this.pessoa.getNomeCompleto()+" - "+this.relacaoPosse.getNome();
	}

	public Imovel getImovelPessoa() {
		return imovelPessoa;
	}

	public void setImovelPessoa(Imovel imovelPessoa) {
		this.imovelPessoa = imovelPessoa;
	}

	public Boolean getDelete() {
		return delete;
	}

	public void setDelete(Boolean delete) {
		this.delete = delete;
	}
}
