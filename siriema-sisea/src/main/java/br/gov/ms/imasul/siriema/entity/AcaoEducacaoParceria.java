
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Empresas Parceiras de uma Ação de Educação Ambiental.
 */
@Entity
@Table(name = "f_AcaoEducacaoParceria")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoParceria.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoParceria a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoParceria extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Entidade que representa uma Ação de Educação Ambiental
	 */
	@JoinColumn(name = "acaoEducacao_id")
	@ManyToOne(targetEntity = AcaoEducacao.class)
	private AcaoEducacao acaoEducacao;

	/**
	 * Entidade representa a especialização de Pessoa para Pessoa Jurídica.
	 */
	@JoinColumn(name = "pessoaJuridica_id")
	@ManyToOne(targetEntity = PessoaJuridica.class)
	private PessoaJuridica pessoaJuridica;

	/**
	 *
	 */
	public AcaoEducacao getAcaoEducacao() {
		return this.acaoEducacao;
	}

	/**
	 *
	 */
	public void setAcaoEducacao(AcaoEducacao acaoEducacao) {
		this.acaoEducacao = acaoEducacao;
	}

	/**
	 *
	 */
	public PessoaJuridica getPessoaJuridica() {
		return this.pessoaJuridica;
	}

	/**
	 *
	 */
	public void setPessoaJuridica(PessoaJuridica pessoaJuridica) {
		this.pessoaJuridica = pessoaJuridica;
	}

}
