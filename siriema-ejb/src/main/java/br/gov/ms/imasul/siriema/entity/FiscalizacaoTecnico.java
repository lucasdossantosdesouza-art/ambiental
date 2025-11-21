
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL que realizaram a Fiscalização.
 */
@Entity
@Table(name = "f_FiscalizacaoTecnico")
@NamedQueries({
	@NamedQuery(name = "FiscalizacaoTecnico.findAllByFiscalizacao", query = "Select a1 From FiscalizacaoTecnico a1 Where a1.fiscalizacao = :fiscalizacao")
})
public class FiscalizacaoTecnico extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa as Fiscalizações ambientais realizadas no estado.
	 */
	@JoinColumn(name = "fiscalizacao_id")
	@ManyToOne(targetEntity = Fiscalizacao.class)
	private Fiscalizacao fiscalizacao;
				
	/**
	 * Entidade que representa as Pessoas Físicas que são Técnicos do ÓRGÃO AMBIENTAL.
	 */
	@JoinColumn(name = "tecnico_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnico;
				
	/**
	 * 
	 */
	public Fiscalizacao getFiscalizacao() {
		return this.fiscalizacao;
	}

	/**
	 * 
	 */
	public void setFiscalizacao(Fiscalizacao fiscalizacao) {
		this.fiscalizacao = fiscalizacao;
	}
					
	/**
	 * 
	 */
	public PessoaFisica getTecnico() {
		return this.tecnico;
	}

	/**
	 * 
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}
					
}
		