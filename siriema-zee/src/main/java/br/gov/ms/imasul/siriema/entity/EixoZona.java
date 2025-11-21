
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Zonas Ecológicas Econômicas englobadas pelo Eixo de Desenvolvimento.
 */
@Entity
@Table(name = "f_EixoZona")
@NamedQueries({
	@NamedQuery(name = "EixoZona.findAllByEixoDesenvolvimento", query = "Select a1 From EixoZona a1 Where a1.eixoDesenvolvimento = :eixoDesenvolvimento"),
	@NamedQuery(name = "EixoZona.findAllByZonaEcologicaEconomica", query = "SELECT ez FROM EixoZona ez WHERE ez.zonaEcologicaEconomica = :zonaEcologicaEconomica")
})
public class EixoZona extends BaseEntity {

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
	 * Entidade que representa as Zonas Ecológicas Econômicas, entendidas como áreas territoriais definidas em função dos fatores ecológicos e da ocupação do solo.
	 */
	@JoinColumn(name = "zonaEcologicaEconomica_id")
	@ManyToOne(targetEntity = ZonaEcologicaEconomica.class)
	private ZonaEcologicaEconomica zonaEcologicaEconomica;
				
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
	public ZonaEcologicaEconomica getZonaEcologicaEconomica() {
		return this.zonaEcologicaEconomica;
	}

	/**
	 * 
	 */
	public void setZonaEcologicaEconomica(ZonaEcologicaEconomica zonaEcologicaEconomica) {
		this.zonaEcologicaEconomica = zonaEcologicaEconomica;
	}
					
}
		