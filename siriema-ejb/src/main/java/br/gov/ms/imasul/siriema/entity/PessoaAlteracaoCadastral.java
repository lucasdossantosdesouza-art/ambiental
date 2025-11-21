package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa o histórico de alteração cadastral de pessoa
 */
@Entity
@Table(name = "f_PessoaAlteracaoCadastral")
@NamedQueries({
	@NamedQuery(name = "PessoaAlteracaoCadastral.findAllByPessoa", query = "Select a1 From PessoaAlteracaoCadastral a1 Where a1.pessoa = :pessoa ORDER BY a1.data DESC"),
	@NamedQuery(name = "PessoaAlteracaoCadastral.findLastByPessoa", query = "Select pac From PessoaAlteracaoCadastral pac Where pac.id = (Select MAX(pac2.id) From PessoaAlteracaoCadastral pac2 " +
			"Where pac2.pessoa = :pessoa)")
})
public class PessoaAlteracaoCadastral extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome atual
	 */
	private String nomeAtual;
		
	/**
	 * Nome anterior
	 */
	private String nomeAnterior;
		
	/**
	 * Data em que foi realizada a alteração do nome ou razão social
	 */
	@SQLDate(message = "Data da alteração - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;
		
	/**
	 * Histórico de alteração cadastral do nome ou razão social de pessoa fisica e/ou juridica.
	 */
	@JoinColumn(name = "pessoa_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoa;
				
	/**
	 * 
	 */
	public String getNomeAtual() {
		return this.nomeAtual;
	}

	/**
	 * 
	 */
	public void setNomeAtual(String nomeAtual) {
		this.nomeAtual = nomeAtual;
	}
		
	/**
	 * 
	 */
	public String getNomeAnterior() {
		return this.nomeAnterior;
	}

	/**
	 * 
	 */
	public void setNomeAnterior(String nomeAnterior) {
		this.nomeAnterior = nomeAnterior;
	}
		
	/**
	 * 
	 */
	public Date getData() {
		return this.data;
	}

	/**
	 * 
	 */
	public void setData(Date data) {
		this.data = data;
	}
		
	/**
	 * 
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}

	/**
	 * 
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}
					
	/**
	 * Entidade que representa a associação de pessoa com documentos(tipos de documentos) 
	 */
	@OneToMany(mappedBy = "pessoaAlteracaoCadastral", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PessoaDocumento> pessoaDocumentos = new ArrayList<PessoaDocumento>();
	
	/**
	 * 
	 */
	public List<PessoaDocumento> getPessoaDocumentos() {
		return pessoaDocumentos;
	}
		
}
		