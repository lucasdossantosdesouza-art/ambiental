package br.gov.ms.imasul.siriema.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_DeclaracaoUsoImpeditivaCalculoAjusante")
@NamedQueries({
	@NamedQuery(name = "DeclaracaoUsoImpeditivaCalculoAjusante.findAllByMemoriaCalculoSuperficial", query = "Select a1 From DeclaracaoUsoImpeditivaCalculoAjusante a1 Where a1.memoriaCalculoSuperficial = :memoriaCalculoSuperficial")
})
public class DeclaracaoUsoImpeditivaCalculoAjusante extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Entidade que representa a memória de cálculo de uma Declaração de Uso Superficial.
	 */
	@JoinColumn(name = "memoriaCalculoSuperficial_id")
	@ManyToOne(targetEntity = MemoriaCalculoDisponibilidadeHidrica.class, cascade={CascadeType.PERSIST, CascadeType.MERGE})
	private MemoriaCalculoDisponibilidadeHidrica memoriaCalculoSuperficial;
				
	/**
	 * 
	 */
	@JoinColumn(name = "processoOutorgaDeclaracaoUso_id")
	@ManyToOne(targetEntity = ProcessoOutorgaDeclaracaoUso.class, cascade={CascadeType.PERSIST, CascadeType.MERGE})
	private ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso;
				
	/**
	 * 
	 */
	public DeclaracaoUsoImpeditivaCalculoAjusante() {
	}
	
	/**
	 * 
	 */
	public DeclaracaoUsoImpeditivaCalculoAjusante(MemoriaCalculoSuperficial memoriaCalculoSuperficial, ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso) {
		this.memoriaCalculoSuperficial = memoriaCalculoSuperficial;
		this.processoOutorgaDeclaracaoUso = processoOutorgaDeclaracaoUso;
	}
	
	/**
	 * 
	 */
	public MemoriaCalculoDisponibilidadeHidrica getMemoriaCalculoSuperficial() {
		return this.memoriaCalculoSuperficial;
	}

	/**
	 * 
	 */
	public void setMemoriaCalculoSuperficial(MemoriaCalculoDisponibilidadeHidrica memoriaCalculoSuperficial) {
		this.memoriaCalculoSuperficial = memoriaCalculoSuperficial;
	}
					
	/**
	 * 
	 */
	public ProcessoOutorgaDeclaracaoUso getProcessoOutorgaDeclaracaoUso() {
		return this.processoOutorgaDeclaracaoUso;
	}

	/**
	 * 
	 */
	public void setProcessoOutorgaDeclaracaoUso(ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso) {
		this.processoOutorgaDeclaracaoUso = processoOutorgaDeclaracaoUso;
	}
	
}
		