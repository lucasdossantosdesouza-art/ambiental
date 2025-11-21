package br.gov.ms.imasul.siriema.entity;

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
@Table(name = "f_VariavelAnaliseColeta")
@NamedQueries({
	@NamedQuery(name = "VariavelAnaliseColeta.findAllByAnaliseLaboratorial", query = "Select a1 From VariavelAnaliseColeta a1 Where a1.analise = :analise")
})
public class VariavelAnaliseColeta extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome da Variável.
	 */
	private String nomeVariavel;
		
	/**
	 * Valor da Variável.
	 */
	private String valorVariavel;
		
	/**
	 * Análise Laboratorial do Parâmetro da qual a Variável pertence.
	 */
	@JoinColumn(name = "analise_id")
	@ManyToOne(targetEntity = Analise.class)
	private Analise analise;
				
	/**
	 * 
	 */
	public String getNomeVariavel() {
		return this.nomeVariavel;
	}

	/**
	 * 
	 */
	public void setNomeVariavel(String nomeVariavel) {
		this.nomeVariavel = nomeVariavel;
	}
		
	/**
	 * 
	 */
	public String getValorVariavel() {
		return this.valorVariavel;
	}

	/**
	 * 
	 */
	public void setValorVariavel(String valorVariavel) {
		this.valorVariavel = valorVariavel;
	}
		
	/**
	 * 
	 */
	public Analise getAnalise() {
		return this.analise;
	}

	/**
	 * 
	 */
	public void setAnalise(Analise analise) {
		this.analise = analise;
	}
					
}
		