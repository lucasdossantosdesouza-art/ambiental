
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * Entidade que representa a Finalidade de Uso do tipo Atividades Turísticas.
 */
@Entity
@Table(name = "f_AtividadesTuristicas")
@DiscriminatorValue(value = "ativi")
public class AtividadesTuristicas extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Número de Usuários suportado.
	 */
	private Integer numeroUsuarios;

	/**
	 * Ramo de Atividade desempenhado.
	 */
	@JoinColumn(name = "ramoAtividade_id")
	@ManyToOne(targetEntity = RamoAtividade.class)
	private RamoAtividade ramoAtividade;
		
	/**
	 * 
	 */
	public Integer getNumeroUsuarios() {
		return this.numeroUsuarios;
	}

	/**
	 * 
	 */
	public void setNumeroUsuarios(Integer numeroUsuarios) {
		this.numeroUsuarios = numeroUsuarios;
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
	