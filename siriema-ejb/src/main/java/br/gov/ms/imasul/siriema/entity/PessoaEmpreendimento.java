/**
 *
 */
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Classe de modelo para Pessoa/Empreendimento
 *
 * @author Helton M. Leite
 * @since 03/05/2012
 */
@Entity
@NamedQueries( {
		@NamedQuery(name = "PessoaEmpreendimento.getImoveis", query = "Select pe From PessoaEmpreendimento pe"),
		@NamedQuery(name = "PessoaEmpreendimento.findAllByEmpreendimento", query = "Select pe From PessoaEmpreendimento pe Where pe.empreendimento = :empreendimento"),
		@NamedQuery(name = "PessoaEmpreendimento.findByPessoaAndEmpreendimento", query = "Select pe From PessoaEmpreendimento pe Where pe.empreendimento.id = :pkEmpreendimento "
				+ " and pe.pessoa.id = :pkPessoa "),
		@NamedQuery(name = "PessoaEmpreendimento.findByRequerenteEmpreendimento",
			query="Select pe From PessoaEmpreendimento pe Where pe.pessoa.id = :pkPessoa and pe.papel.nome = :papelPessoa "),
		@NamedQuery(name = "PessoaEmpreendimento.findByRequerente",
			query="Select pe From PessoaEmpreendimento pe Where pe.pessoa.id = :pkPessoa and (pe.papel.nome = 'REQUERENTE' or pe.papel.nome = 'PROCURADOR')"),
		@NamedQuery(name = "PessoaEmpreendimento.findPessoaByEmpreendimentoIdAndPapel",
		query = " Select p From Empreendimento e, PessoaEmpreendimento pe, Pessoa p, Papel pa " +
				"	Where pe.empreendimento.id = e.id " +
				"     and pe.pessoa.id = p.id" +
				"     and pe.papel.id = pa.id "+
				"     and e.id= :e_id " +
				"     and pa.codigo = :pa_codigo ")
})
@Table(name = "f_PessoaEmpreendimento")
@AttributeOverride(name = "id", column = @Column(name = "pkPessoaEmpreendimento"))
public class PessoaEmpreendimento extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Pessoa responsável
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	@JsonBackReference(value = "Pessoa.pessoaEmpreendimentos")
	private Pessoa pessoa;

	/**
	 * Empreendimento
	 */
	@ManyToOne(targetEntity = Empreendimento.class)
	@JoinColumn(name = "fkEmpreendimento")
	@JsonBackReference(value = "pessoaEmpreendimento_Empreendimento")
	private Empreendimento empreendimento;

	/**
	 * Papel do responsável
	 */
	@ManyToOne(targetEntity = Papel.class)
	@JoinColumn(name = "fkPapel")
	private Papel papel;

	public Integer getPkPessoaEmpreendimento() {
		return id;
	}

	public void setPkPessoaEmpreendimento(Integer pkPessoaEmpreendimento) {
		this.id = pkPessoaEmpreendimento;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Empreendimento getEmpreendimento() {
		return empreendimento;
	}

	public void setEmpreendimento(Empreendimento empreendimento) {
		this.empreendimento = empreendimento;
	}

	public Papel getPapel() {
		return papel;
	}

	public void setPapel(Papel papel) {
		this.papel = papel;
	}

}