
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Municípios englobados pelo Eixo de Desenvolvimento.
 */
@Entity
@Table(name = "f_EixoMunicipio")
@NamedQueries({
	@NamedQuery(name = "EixoMunicipio.findAllByEixoDesenvolvimento", query = "Select a1 From EixoMunicipio a1 Where a1.eixoDesenvolvimento = :eixoDesenvolvimento")
})
public class EixoMunicipio extends BaseEntity {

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
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
				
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
	public Municipio getMunicipio() {
		return this.municipio;
	}

	/**
	 * 
	 */
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}
					
}
		