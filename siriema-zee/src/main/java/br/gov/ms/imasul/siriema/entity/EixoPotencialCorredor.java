
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Potenciais Corredores de Biodiversidade englobados pelo Eixo de Desenvolvimento.
 */
@Entity
@Table(name = "f_EixoPotencialCorredor")
@NamedQueries({
	@NamedQuery(name = "EixoPotencialCorredor.findAllByEixoDesenvolvimento", query = "Select a1 From EixoPotencialCorredor a1 Where a1.eixoDesenvolvimento = :eixoDesenvolvimento"),
	@NamedQuery(name = "EixoPotencialCorredor.findAllByPotencialCorredorBiodiversidade", query = "Select a1 From EixoPotencialCorredor a1 Where a1.potencialCorredorBiodiversidade = :potencialCorredorBiodiversidade")
})
public class EixoPotencialCorredor extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa os Eixos de Desenvolvimento, definidos como os arranjos territoriais responsáveis pela organização espacial dos vetores de investimentos em determinada cadeia produtiva.
	 */
	@JoinColumn(name = "eixoDesenvolvimento_id")
	@ManyToOne(targetEntity = EixoDesenvolvimento.class)
	private EixoDesenvolvimento eixoDesenvolvimento;
				
	/**
	 * Entidade que representa os Potenciais Corredores de Biodiversidade, definidos como as áreas territoriais prioritárias para conservação da biodiversidade.
	 */
	@JoinColumn(name = "potencialCorredorBiodiversidade_id")
	@ManyToOne(targetEntity = PotencialCorredorBiodiversidade.class)
	private PotencialCorredorBiodiversidade potencialCorredorBiodiversidade;
				
	/**
	 * 
	 */
	public EixoDesenvolvimento getEixoDesenvolvimento() {
		return this.eixoDesenvolvimento;
	}

	/**
	 * 
	 */
	public void setEixoDesenvolvimento(EixoDesenvolvimento eixoDesenvolvimento) {
		this.eixoDesenvolvimento = eixoDesenvolvimento;
	}
					
	/**
	 * 
	 */
	public PotencialCorredorBiodiversidade getPotencialCorredorBiodiversidade() {
		return this.potencialCorredorBiodiversidade;
	}

	/**
	 * 
	 */
	public void setPotencialCorredorBiodiversidade(PotencialCorredorBiodiversidade potencialCorredorBiodiversidade) {
		this.potencialCorredorBiodiversidade = potencialCorredorBiodiversidade;
	}
					
}
		