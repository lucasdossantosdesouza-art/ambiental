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
 * Entidade que representa os grupos de usuários associados ao centro de informação
 */
@Entity
@Table(name = "f_CentroInformacaoVisibilidade")
@NamedQueries({
	@NamedQuery(name = "CentroInformacaoVisibilidade.findAllByCentroInformacao", query = "Select a1 From CentroInformacaoVisibilidade a1 Where a1.centroInformacao = :centroInformacao"),
	@NamedQuery(name = "CentroInformacaoVisibilidade.findAllCentroInformacaoByGrupo", query = "Select a1.centroInformacao From CentroInformacaoVisibilidade a1 Where a1.grupo = :grupo")
})
public class CentroInformacaoVisibilidade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa os Centros de Informação definidos como estruturas hierárquicas de uma organização. Por exemplo: SEMAC - IMASUL - Diretoria da Presidência.
	 */
	@JoinColumn(name = "centroInformacao_id")
	@ManyToOne(targetEntity = CentroInformacao.class)
	private CentroInformacao centroInformacao;
				
	/**
	 * Entidade que representa os grupos de usuários do sistema
	 */
	@JoinColumn(name = "grupo_id")
	@ManyToOne(targetEntity = Grupo.class)
	private Grupo grupo;
				
	/**
	 * 
	 */
	public CentroInformacaoVisibilidade() {
	}
	
	/**
	 * 
	 */
	public CentroInformacaoVisibilidade(CentroInformacao centroInformacao, Grupo grupo) {
		this.centroInformacao = centroInformacao;
		this.grupo = grupo;
	}
	
	/**
	 * 
	 */
	public CentroInformacao getCentroInformacao() {
		return this.centroInformacao;
	}

	/**
	 * 
	 */
	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}
					
	/**
	 * 
	 */
	public Grupo getGrupo() {
		return this.grupo;
	}

	/**
	 * 
	 */
	public void setGrupo(Grupo grupo) {
		this.grupo = grupo;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private CentroInformacao owner;
		private List<Grupo> members;
		
		public CollectionBuilder owner(CentroInformacao owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Grupo> members) {
			this.members = members;
			return this;
		}
		
		public List<CentroInformacaoVisibilidade> build() {
			List<CentroInformacaoVisibilidade> list = new ArrayList<CentroInformacaoVisibilidade>();
			for (Grupo member : this.members) {
				list.add(new CentroInformacaoVisibilidade(owner, member));
			}
			return list;
		}

	}
	
}
		