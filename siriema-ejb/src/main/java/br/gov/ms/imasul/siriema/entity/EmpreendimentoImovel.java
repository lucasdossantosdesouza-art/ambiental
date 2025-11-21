
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que identifica os Imóveis que o Empreendimento faz parte.
 */
@Entity
@Table(name = "f_EmpreendimentoImovel")
@NamedQueries({
	@NamedQuery(name = "EmpreendimentoImovel.findAllByEmpreendimento", query = "Select a1 From EmpreendimentoImovel a1 Where a1.empreendimento = :empreendimento")
})
@AttributeOverride(name = "id", column = @Column(name = "pkEmpreendimentoImovel"))
public class EmpreendimentoImovel extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	public Integer getPkEmpreendimentoImovel() {
		return this.id;
	}
	/**
	 * Entidade que representa um Empreendimento definido como toda e qualquer ação física com objetivos sociais ou econômicos específicos, seja de cunho público ou privado, que cause intervenções sobre o território, envolvendo determinadas condições de ocupação e manejo dos recursos naturais e altera-ção sobre as peculiaridades ambientais.
	 */
	@JoinColumn(name = "fkEmpreendimento")
	@ManyToOne(targetEntity = Empreendimento.class)
	@JsonBackReference(value = "Empreendimento.empreendimentoImoveis")
	private Empreendimento empreendimento;
				
	/**
	 * Entidade que representa um Imóvel rural ou urbano.
	 */
	@JoinColumn(name = "fkImovel")
	@ManyToOne(targetEntity = Imovel.class)
	private Imovel imovel;
				
	/**
	 * Identifica o Papel que o Imóvel possui no Empreendimento.
	 */
	@JoinColumn(name = "fkPapelEmpreendimentoImovel")
	@ManyToOne(targetEntity = PapelEmpreendimentoImovel.class)
	private PapelEmpreendimentoImovel papelEmpreendimentoImovel;
				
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
	public Imovel getImovel() {
		return this.imovel;
	}

	/**
	 * 
	 */
	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}
					
	/**
	 * 
	 */
	public PapelEmpreendimentoImovel getPapelEmpreendimentoImovel() {
		return this.papelEmpreendimentoImovel;
	}

	/**
	 * 
	 */
	public void setPapelEmpreendimentoImovel(PapelEmpreendimentoImovel papelEmpreendimentoImovel) {
		this.papelEmpreendimentoImovel = papelEmpreendimentoImovel;
	}
					
}
		