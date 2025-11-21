package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Entidade que representa os Empreendimentos vinculados a uma Declaração de Uso de Recursos Hídricos.
 */
@Entity
@Table(name = "f_DeclaracaoUsoEmpreendimento")
@NamedQueries({
	@NamedQuery(name = "DeclaracaoUsoEmpreendimento.findAllByDeclaracaoUso", query = "Select a1 From DeclaracaoUsoEmpreendimento a1 Where a1.declaracaoUso = :declaracaoUso Order By a1.empreendimento.nome ASC")
})
public class DeclaracaoUsoEmpreendimento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@JoinColumn(name = "declaracaoUso_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoUso;
				
	/**
	 * Entidade que representa um Empreendimento definido como toda e qualquer ação física com objetivos sociais ou econômicos específicos, seja de cunho público ou privado, que cause intervenções sobre o território, envolvendo determinadas condições de ocupação e manejo dos recursos naturais e altera-ção sobre as peculiaridades ambientais.
	 */
	@JoinColumn(name = "empreendimento_id")
	@ManyToOne(targetEntity = Empreendimento.class)
	@JsonBackReference
	private Empreendimento empreendimento;
				
	/**
	 * 
	 */
	public DeclaracaoUsoEmpreendimento() {
	}
	
	/**
	 * 
	 */
	public DeclaracaoUsoEmpreendimento(DeclaracaoUso declaracaoUso, Empreendimento empreendimento) {
		this.declaracaoUso = declaracaoUso;
		this.empreendimento = empreendimento;
	}
	
	/**
	 * 
	 */
	@JsonIgnore
	public DeclaracaoUso getDeclaracaoUso() {
		return this.declaracaoUso;
	}

	/**
	 * 
	 */
	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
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
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private DeclaracaoUso owner;
		private List<Empreendimento> members;
		
		public CollectionBuilder owner(DeclaracaoUso owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Empreendimento> members) {
			this.members = members;
			return this;
		}
		
		public List<DeclaracaoUsoEmpreendimento> build() {
			List<DeclaracaoUsoEmpreendimento> list = new ArrayList<DeclaracaoUsoEmpreendimento>();
			for (Empreendimento member : this.members) {
				list.add(new DeclaracaoUsoEmpreendimento(owner, member));
			}
			return list;
		}

	}
	
}
		