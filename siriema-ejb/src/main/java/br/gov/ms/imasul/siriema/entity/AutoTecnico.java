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

/**
 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL que emitiram o Auto de Infração.
 */
@Entity
@Table(name = "f_AutoTecnico")
@NamedQueries({
	@NamedQuery(name = "AutoTecnico.findAllByAutoInfracao", query = "Select a1 From AutoTecnico a1 Where a1.autoInfracao = :autoInfracao")
})
public class AutoTecnico extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa os Autos de Infração emitidos.
	 */
	@JoinColumn(name = "autoInfracao_id")
	@ManyToOne(targetEntity = AutoInfracao.class)
	private AutoInfracao autoInfracao;
				
	/**
	 * Entidade que representa as Pessoas Físicas que são Técnicos do ÓRGÃO AMBIENTAL.
	 */
	@JoinColumn(name = "tecnico_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnico;
				
	/**
	 * 
	 */
	public AutoTecnico() {
	}
	
	/**
	 * 
	 */
	public AutoTecnico(AutoInfracao autoInfracao, PessoaFisica tecnico) {
		this.autoInfracao = autoInfracao;
		this.tecnico = tecnico;
	}
	
	/**
	 * 
	 */
	public AutoInfracao getAutoInfracao() {
		return this.autoInfracao;
	}

	/**
	 * 
	 */
	public void setAutoInfracao(AutoInfracao autoInfracao) {
		this.autoInfracao = autoInfracao;
	}
					
	/**
	 * 
	 */
	public PessoaFisica getTecnico() {
		return this.tecnico;
	}

	/**
	 * 
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private AutoInfracao owner;
		private List<PessoaFisica> members;
		
		public CollectionBuilder owner(AutoInfracao owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<PessoaFisica> members) {
			this.members = members;
			return this;
		}
		
		public List<AutoTecnico> build() {
			List<AutoTecnico> list = new ArrayList<AutoTecnico>();
			for (PessoaFisica member : this.members) {
				list.add(new AutoTecnico(owner, member));
			}
			return list;
		}

	}
	
}
		