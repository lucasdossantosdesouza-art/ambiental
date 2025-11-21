package br.gov.ms.imasul.siriema.entity;

import java.util.*;
import javax.persistence.*;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Direcionamentos de uma Ação de Educação Ambiental.
 */
@Entity
@Table(name = "f_AcaoEducacaoDirecionamento")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoDirecionamento.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoDirecionamento a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoDirecionamento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa uma Ação de Educação Ambiental
	 */
	@JoinColumn(name = "acaoEducacao_id")
	@ManyToOne(targetEntity = AcaoEducacao.class)
	private AcaoEducacao acaoEducacao;
				
	/**
	 * Enum que identifica os o direcionamento de uma Ação de Educação Ambiental.
	 */
	@Column(name = "direcionamentoAcao_id")
	@Enumerated(EnumType.ORDINAL)
	private DirecionamentoAcao direcionamentoAcao;
				
	/**
	 * 
	 */
	public AcaoEducacaoDirecionamento() {
	}
	
	/**
	 * 
	 */
	public AcaoEducacaoDirecionamento(AcaoEducacao acaoEducacao, DirecionamentoAcao direcionamentoAcao) {
		this.acaoEducacao = acaoEducacao;
		this.direcionamentoAcao = direcionamentoAcao;
	}
	
	/**
	 * 
	 */
	public AcaoEducacao getAcaoEducacao() {
		return this.acaoEducacao;
	}

	/**
	 * 
	 */
	public void setAcaoEducacao(AcaoEducacao acaoEducacao) {
		this.acaoEducacao = acaoEducacao;
	}
					
	/**
	 * 
	 */
	public DirecionamentoAcao getDirecionamentoAcao() {
		return this.direcionamentoAcao;
	}

	/**
	 * 
	 */
	public void setDirecionamentoAcao(DirecionamentoAcao direcionamentoAcao) {
		this.direcionamentoAcao = direcionamentoAcao;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private AcaoEducacao owner;
		private List<DirecionamentoAcao> members;
		
		public CollectionBuilder owner(AcaoEducacao owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<DirecionamentoAcao> members) {
			this.members = members;
			return this;
		}
		
		public List<AcaoEducacaoDirecionamento> build() {
			List<AcaoEducacaoDirecionamento> list = new ArrayList<AcaoEducacaoDirecionamento>();
			for (DirecionamentoAcao member : this.members) {
				list.add(new AcaoEducacaoDirecionamento(owner, member));
			}
			return list;
		}

	}
	
}
		