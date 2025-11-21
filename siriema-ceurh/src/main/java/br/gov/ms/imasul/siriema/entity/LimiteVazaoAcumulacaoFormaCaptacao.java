package br.gov.ms.imasul.siriema.entity;

import java.util.*;
import javax.persistence.*;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Formas de Captacao  vinculados a um Limite Vazao Acumulacao.
 */
@Entity
@Table(name = "f_LimiteVazaoAcumulacaoFormaCaptacao")
@NamedQueries({
	@NamedQuery(name = "LimiteVazaoAcumulacaoFormaCaptacao.findAllByLimiteVazaoAcumulacao", query = "Select a1 From LimiteVazaoAcumulacaoFormaCaptacao a1 Where a1.limiteVazaoAcumulacao = :limiteVazaoAcumulacao")
})
public class LimiteVazaoAcumulacaoFormaCaptacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@Column(name = "formaCaptacao_id")
	@Enumerated(EnumType.ORDINAL)
	private FormaCaptacao formaCaptacao;
				
	/**
	 * Entidade que possibilita a configuração dos Limites de Vazão/Acumulação para identificar se uma Declaração de Uso de Recursos Hídricos é sujeita a Outorga ou não.
	 */
	@JoinColumn(name = "limiteVazaoAcumulacao_id")
	@ManyToOne(targetEntity = LimiteVazaoAcumulacao.class)
	private LimiteVazaoAcumulacao limiteVazaoAcumulacao;
				
	/**
	 * 
	 */
	public LimiteVazaoAcumulacaoFormaCaptacao() {
	}
	
	/**
	 * 
	 */
	public LimiteVazaoAcumulacaoFormaCaptacao(LimiteVazaoAcumulacao limiteVazaoAcumulacao, FormaCaptacao formaCaptacao) {
		this.limiteVazaoAcumulacao = limiteVazaoAcumulacao;
		this.formaCaptacao = formaCaptacao;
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
					
	/**
	 * 
	 */
	public LimiteVazaoAcumulacao getLimiteVazaoAcumulacao() {
		return this.limiteVazaoAcumulacao;
	}

	/**
	 * 
	 */
	public void setLimiteVazaoAcumulacao(LimiteVazaoAcumulacao limiteVazaoAcumulacao) {
		this.limiteVazaoAcumulacao = limiteVazaoAcumulacao;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private LimiteVazaoAcumulacao owner;
		private List<FormaCaptacao> members;
		
		public CollectionBuilder owner(LimiteVazaoAcumulacao owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<FormaCaptacao> members) {
			this.members = members;
			return this;
		}
		
		public List<LimiteVazaoAcumulacaoFormaCaptacao> build() {
			List<LimiteVazaoAcumulacaoFormaCaptacao> list = new ArrayList<LimiteVazaoAcumulacaoFormaCaptacao>();
			for (FormaCaptacao member : this.members) {
				list.add(new LimiteVazaoAcumulacaoFormaCaptacao(owner, member));
			}
			return list;
		}

	}
	
}
		