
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
 * Entidade que representa os Ramos de Atividade que uma Pessoa realiza.
 */
@Entity
@AttributeOverride(name = "id", column = @Column(name = "pkPessoaRamoAtividade"))
@Table(name = "f_PessoaRamoAtividade")
@NamedQueries({
	@NamedQuery(name = "PessoaRamoAtividade.findAllByPessoa", query = "Select a1 From PessoaRamoAtividade a1 Where a1.pessoa = :pessoa")
})
public class PessoaRamoAtividade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa a Pessoa, seja ela Física ou Jurídica, que possue relação com ÓRGÃO AMBIENTAL.
	 */
	@JoinColumn(name = "fkpessoa")
	@ManyToOne(targetEntity = Pessoa.class)
	@JsonBackReference(value = "Pessoa.pessoaRamoAtividade")
	private Pessoa pessoa;
				
	/**
	 * Entidade que representa os Ramos de Atividade Econômica do CNAE.
	 */
	@JoinColumn(name = "fkramoatividade")
	@ManyToOne(targetEntity = RamoAtividade.class)
	private RamoAtividade ramoAtividade;
				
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
	 * 
	 */
	public RamoAtividade getRamoAtividade() {
		return this.ramoAtividade;
	}

	/**
	 * 
	 */
	public void setRamoAtividade(RamoAtividade ramoAtividade) {
		this.ramoAtividade = ramoAtividade;
	}
					
}
		