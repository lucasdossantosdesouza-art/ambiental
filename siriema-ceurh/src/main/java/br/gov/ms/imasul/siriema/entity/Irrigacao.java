package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 * 
 */
@Entity
@Table(name = "f_Irrigacao")
@DiscriminatorValue(value = "irrig")
public class Irrigacao extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa os Sistemas vinculados a uma Declaração de Uso do tipo Irrigação.
	 */
	@OneToMany(mappedBy = "irrigacao", cascade={CascadeType.ALL}, orphanRemoval = true)
	private List<IrrigacaoSistemasIrrigacao> irrigacaoSistemasIrrigacoes = new ArrayList<IrrigacaoSistemasIrrigacao>();
	
	/**
	 * 
	 */
	public List<IrrigacaoSistemasIrrigacao> getIrrigacaoSistemasIrrigacoes() {
		return irrigacaoSistemasIrrigacoes;
	}
		
}
		