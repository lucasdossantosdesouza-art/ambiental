
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL que emitiram o Laudo de Constatação.
 */
@Entity
@Table(name = "f_LaudoTecnico")
@NamedQueries({
	@NamedQuery(name = "LaudoTecnico.findAllByLaudoConstatacao", query = "Select a1 From LaudoTecnico a1 Where a1.laudoConstatacao = :laudoConstatacao")
})
public class LaudoTecnico extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa os Laudos de Constatação emitidos.
	 */
	@JoinColumn(name = "laudoConstatacao_id")
	@ManyToOne(targetEntity = LaudoConstatacao.class)
	private LaudoConstatacao laudoConstatacao;
				
	/**
	 * Entidade que representa as Pessoas Físicas que são Técnicos do ÓRGÃO AMBIENTAL.
	 */
	@JoinColumn(name = "tecnico_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnico;
				
	/**
	 * 
	 */
	public LaudoConstatacao getLaudoConstatacao() {
		return this.laudoConstatacao;
	}

	/**
	 * 
	 */
	public void setLaudoConstatacao(LaudoConstatacao laudoConstatacao) {
		this.laudoConstatacao = laudoConstatacao;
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
		