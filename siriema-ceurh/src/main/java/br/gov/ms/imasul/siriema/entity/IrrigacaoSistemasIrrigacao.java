package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Sistemas vinculados a uma Declaração de Uso do tipo Irrigação.
 */
@Entity
@Table(name = "f_IrrigacaoSistemasIrrigacao")
@NamedQueries({
	@NamedQuery(name = "IrrigacaoSistemasIrrigacao.findAllByIrrigacao", query = "Select a1 From IrrigacaoSistemasIrrigacao a1 Where a1.irrigacao = :irrigacao")
})
public class IrrigacaoSistemasIrrigacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@JoinColumn(name = "irrigacao_id")
	@OneToOne(targetEntity = Irrigacao.class)
	private Irrigacao irrigacao;
				
	/**
	 * Entidade que representa os sistemas que um finalidade de Uso tipo Irrigação pode ter.
	 */
	@JoinColumn(name = "sistemaIrrigacao_id")
	@ManyToOne(targetEntity = SistemaIrrigacao.class)
	private SistemaIrrigacao sistemaIrrigacao;
				
	/**
	 * 
	 */
	public IrrigacaoSistemasIrrigacao() {
	}
	
	/**
	 * 
	 */
	public IrrigacaoSistemasIrrigacao(Irrigacao irrigacao, SistemaIrrigacao sistemaIrrigacao) {
		this.irrigacao = irrigacao;
		this.sistemaIrrigacao = sistemaIrrigacao;
	}
	
	/**
	 * 
	 */
	public Irrigacao getIrrigacao() {
		return this.irrigacao;
	}

	/**
	 * 
	 */
	public void setIrrigacao(Irrigacao irrigacao) {
		this.irrigacao = irrigacao;
	}
					
	/**
	 * 
	 */
	public SistemaIrrigacao getSistemaIrrigacao() {
		return this.sistemaIrrigacao;
	}

	/**
	 * 
	 */
	public void setSistemaIrrigacao(SistemaIrrigacao sistemaIrrigacao) {
		this.sistemaIrrigacao = sistemaIrrigacao;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Irrigacao owner;
		private List<SistemaIrrigacao> members;
		
		public CollectionBuilder owner(Irrigacao owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<SistemaIrrigacao> members) {
			this.members = members;
			return this;
		}
		
		public List<IrrigacaoSistemasIrrigacao> build() {
			List<IrrigacaoSistemasIrrigacao> list = new ArrayList<IrrigacaoSistemasIrrigacao>();
			for (SistemaIrrigacao member : this.members) {
				list.add(new IrrigacaoSistemasIrrigacao(owner, member));
			}
			return list;
		}

	}
	
}
		