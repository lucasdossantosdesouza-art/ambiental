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

@Entity
@Table( name = "f_PessoaProcesso" )
@AttributeOverride(name = "id", column = @Column(name = "pkPessoaProcesso"))
@NamedQueries({
	@NamedQuery(name = "PessoaProcesso.findAllProcessosByPessoa", query = "Select pp From PessoaProcesso pp Where pp.pessoa = :pessoa AND pp.papel.nome = 'REQUERENTE' "),
	@NamedQuery(name = "PessoaProcesso.findPessoasByProcesso", query = "Select pp From PessoaProcesso pp Where pp.processo = :processo "),
	@NamedQuery(name = "PessoaProcesso.findAllByProcessoAdministrativo", query = "Select a1 From PessoaProcesso a1 Where a1.processo = :processo ORDER BY a1.papel.nome ")
})
public class PessoaProcesso extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkProcesso" )
	private Processo processo;

	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne( targetEntity = Papel.class )
	@JoinColumn( name = "fkPapel" )
	private Papel papel;

	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne( targetEntity = Pessoa.class )
	@JoinColumn( name = "fkPessoa" )
	private Pessoa pessoa;

	/**
	 * @return the pkPessoaProcesso
	 */
	public Integer getPkPessoaProcesso() {
		return id;
	}

	/**
	 * @param pkPessoaProcesso the pkPessoaProcesso to set
	 */
	public void setPkPessoaProcesso(Integer pkPessoaProcesso) {
		this.id = pkPessoaProcesso;
	}

	/**
	 * @return the processo
	 */
	public Processo getProcesso() {
		return processo;
	}

	/**
	 * @param processo the processo to set
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	/**
	 * @return the papel
	 */
	public Papel getPapel() {
		return papel;
	}

	/**
	 * @param papel the papel to set
	 */
	public void setPapel(Papel papel) {
		this.papel = papel;
	}

	/**
	 * @return the pessoa
	 */
	public Pessoa getPessoa() {
		return pessoa;
	}

	/**
	 * @param pessoa the pessoa to set
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}
}