
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Laudos de Constatação digitalizados.
 */
@Entity
@Table(name = "f_LaudoDigitalizado")
@NamedQueries({
	@NamedQuery(name = "LaudoDigitalizado.findAllByLaudoConstatacao", query = "Select a1 From LaudoDigitalizado a1 Where a1.laudoConstatacao = :laudoConstatacao")
})
public class LaudoDigitalizado extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Número de série do Laudo de Constatação.
	 */
	private String numeroSerie;
		
	/**
	 * Arquivo correspondente ao Laudo de Constatação digitalizado.
	 */
	private String arquivo;
		
	/**
	 * Laudo de Constatação referente ao arquivo digitalizado.
	 */
	@JoinColumn(name = "laudoConstatacao_id")
	@ManyToOne(targetEntity = LaudoConstatacao.class)
	private LaudoConstatacao laudoConstatacao;
				
	/**
	 * 
	 */
	public String getNumeroSerie() {
		return this.numeroSerie;
	}

	/**
	 * 
	 */
	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}
		
	/**
	 * 
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * 
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
		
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
					
}
		