
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que identifica os Municípios que o Empreendimento faz parte.
 */
@Entity
@Table(name = "f_EmpreendimentoMunicipio")
@NamedQueries({
	@NamedQuery(name = "EmpreendimentoMunicipio.findAllByEmpreendimento", query = "Select a1 From EmpreendimentoMunicipio a1 Where a1.empreendimento = :empreendimento")
})
@AttributeOverride(name = "id", column = @Column(name = "pkEmpreendimentoMunicipio"))
public class EmpreendimentoMunicipio extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public Integer getPkEmpreendimentoMunicipio() {
		return this.id;
	}
	
	/**
	 * Entidade que representa um Empreendimento definido como toda e qualquer ação física com objetivos sociais ou econômicos específicos, seja de cunho público ou privado, que cause intervenções sobre o território, envolvendo determinadas condições de ocupação e manejo dos recursos naturais e altera-ção sobre as peculiaridades ambientais.
	 */
	@JoinColumn(name = "fkEmpreendimento")
	@ManyToOne(targetEntity = Empreendimento.class)
	private Empreendimento empreendimento;
				
	/**
	 * Entidade que representa os Municípios de um determinado Estado.
	 */
	@JoinColumn(name = "fkMunicipio")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio = new Municipio();
				
	/**
	 * 
	 */
	public Empreendimento getEmpreendimento() {
		return this.empreendimento;
	}

	/**
	 * 
	 */
	public void setEmpreendimento(Empreendimento empreendimento) {
		this.empreendimento = empreendimento;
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
		