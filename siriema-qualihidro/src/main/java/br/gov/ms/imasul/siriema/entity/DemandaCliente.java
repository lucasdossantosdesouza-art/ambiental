
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Clientes que solicitaram a Demanda.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "DemandaCliente.findAllByDemanda", query = "SELECT a from DemandaCliente a Where a.demanda = :demanda")
})
@Table(name = "f_DemandaCliente")
public class DemandaCliente extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa as Demandas definidas como as finalidade de monitoramento dos Pontos de Monitoramento, por exemplo: Rede Básica de Monitoramento do Estado. 
	 */
	@JoinColumn(name = "demanda_id")
	@ManyToOne(targetEntity = Demanda.class)
	private Demanda demanda;
				
	/**
	 * Essa entidade representa uma pessoa, com os dados básicos.
	 */
	@JoinColumn(name = "pessoa_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoa;
	
	@Transient
	private String cpfOrCnpj;

	@Transient
	private String nomeOrRazaoSocial;
	
				
	/**
	 * 
	 */
	public Demanda getDemanda() {
		return this.demanda;
	}

	/**
	 * 
	 */
	public void setDemanda(Demanda demanda) {
		this.demanda = demanda;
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

	public String getCpfOrCnpj() {
		if (getPessoa() instanceof PessoaFisica) {
			cpfOrCnpj = ((PessoaFisica) getPessoa()).getCpf();
		} else {
			cpfOrCnpj = ((PessoaJuridica) getPessoa()).getCnpj();
		}
		return cpfOrCnpj;
	}

	public void setCpfOrCnpj(String cpfOrCnpj) {
		this.cpfOrCnpj = cpfOrCnpj;
	}

	public String getNomeOrRazaoSocial() {
		if (getPessoa() instanceof PessoaFisica) {
			nomeOrRazaoSocial = ((PessoaFisica) getPessoa()).getNome();
		} else {
			nomeOrRazaoSocial = ((PessoaJuridica) getPessoa()).getRazaoSocial();
		}
		
		return nomeOrRazaoSocial;
	}

	public void setNomeOrRazaoSocial(String nomeOrRazaoSocial) {
		this.nomeOrRazaoSocial = nomeOrRazaoSocial;
	}
					
}
		