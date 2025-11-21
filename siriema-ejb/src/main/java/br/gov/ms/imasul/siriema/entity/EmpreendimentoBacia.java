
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
 * Entidade que representa as Bacias e Sub-Bacias que o Empreendimento faz parte.
 */
@Entity
@Table(name = "f_EmpreendimentoBacia")
@NamedQueries({
	@NamedQuery(name = "EmpreendimentoBacia.findAllByEmpreendimento", query = "Select a1 From EmpreendimentoBacia a1 Where a1.empreendimento = :empreendimento")
})
@AttributeOverride(name = "id", column = @Column(name = "pkEmpreendimentoBacia"))
public class EmpreendimentoBacia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public Integer getPkEmpreendimentoBacia() {
		return this.id;
	}
	/**
	 * Entidade para representação das Bacias e Sub-Bacias Hidrográficas.
	 */
	@JoinColumn(name = "fkBacia")
	@ManyToOne(targetEntity = Bacia.class)
	private Bacia bacia;
				
	/**
	 * Entidade que representa um Empreendimento definido como toda e qualquer ação física com objetivos sociais ou econômicos específicos, seja de cunho público ou privado, que cause intervenções sobre o território, envolvendo determinadas condições de ocupação e manejo dos recursos naturais e altera-ção sobre as peculiaridades ambientais.
	 */
	@JoinColumn(name = "fkEmpreendimento")
	@ManyToOne(targetEntity = Empreendimento.class)
	private Empreendimento empreendimento;
				
	/**
	 * 
	 */
	public Bacia getBacia() {
		return this.bacia;
	}

	/**
	 * 
	 */
	public void setBacia(Bacia bacia) {
		this.bacia = bacia;
	}
					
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
					
}
		