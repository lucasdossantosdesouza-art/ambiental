/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;
import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.MappedSuperclass;

import br.gov.ms.imasul.siriema.domain.FormaCaptacao;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;

/**
 * Entidade Captacao
 * @author Helton M. Leite
 * @since 22/03/2012
 * @version 1.0
 *
 */
@MappedSuperclass
public abstract class Captacao extends PontoInterferencia {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private Double capacidadeEquipamento;

	/**
	 * 
	 */
	@Column(name = "formaCaptacao_id")
	@Enumerated(EnumType.ORDINAL)
	private FormaCaptacao formaCaptacao;
	
	/**
	 * Unidade de medida referente a Capacidade do Equipamento do Ponto de Interferência.
	 */
	@Column(name = "unidadeCapacidadeEquipamento_id")
	@Enumerated(EnumType.ORDINAL)
	private UnidadeVazao unidadeCapacidadeEquipamento;
		
	/**
	 * 
	 */
	public Double getCapacidadeEquipamento() {
		return this.capacidadeEquipamento;
	}

	/**
	 * 
	 */
	public void setCapacidadeEquipamento(Double capacidadeEquipamento) {
		this.capacidadeEquipamento = capacidadeEquipamento;
	}

	/**
	 * 
	 */
	public FormaCaptacao getFormaCaptacao() {
		return this.formaCaptacao;
	}

	/**
	 * 
	 */
	public void setFormaCaptacao(FormaCaptacao formaCaptacao) {
		this.formaCaptacao = formaCaptacao;
	}

	public UnidadeVazao getUnidadeCapacidadeEquipamento() {
		return unidadeCapacidadeEquipamento;
	}

	public void setUnidadeCapacidadeEquipamento(
			UnidadeVazao unidadeCapacidadeEquipamento) {
		this.unidadeCapacidadeEquipamento = unidadeCapacidadeEquipamento;
	}
}
