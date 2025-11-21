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
 * 
 */
@Entity
@Table(name = "f_ListaVerificacoesBioma")
@NamedQueries({
	@NamedQuery(name = "ListaVerificacoesBioma.findAllByListaVerificacoes", query = "Select a1 From ListaVerificacoesBioma a1 Where a1.listaVerificacoes = :listaVerificacoes")
})
public class ListaVerificacoesBioma extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Enum que identifica a qual Bioma uma Ação de Educação Ambiental pode pertencer.
	 */
	@JoinColumn(name = "bioma_id")
	@ManyToOne(targetEntity = Bioma.class)
	private Bioma bioma;
				
	/**
	 * Entidade que representa as repostas da etapa Lista de Verificações da análise Técnica de CAR
	 */
	@JoinColumn(name = "listaVerificacoes_id")
	@ManyToOne(targetEntity = ListaVerificacoes.class)
	private ListaVerificacoes listaVerificacoes;
				
	/**
	 * 
	 */
	public ListaVerificacoesBioma() {
	}
	
	/**
	 * 
	 */
	public ListaVerificacoesBioma(ListaVerificacoes listaVerificacoes, Bioma bioma) {
		this.listaVerificacoes = listaVerificacoes;
		this.bioma = bioma;
	}
	
	/**
	 * 
	 */
	public Bioma getBioma() {
		return this.bioma;
	}

	/**
	 * 
	 */
	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
	}
					
	/**
	 * 
	 */
	public ListaVerificacoes getListaVerificacoes() {
		return this.listaVerificacoes;
	}

	/**
	 * 
	 */
	public void setListaVerificacoes(ListaVerificacoes listaVerificacoes) {
		this.listaVerificacoes = listaVerificacoes;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private ListaVerificacoes owner;
		private List<Bioma> members;
		
		public CollectionBuilder owner(ListaVerificacoes owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Bioma> members) {
			this.members = members;
			return this;
		}
		
		public List<ListaVerificacoesBioma> build() {
			List<ListaVerificacoesBioma> list = new ArrayList<ListaVerificacoesBioma>();
			for (Bioma member : this.members) {
				list.add(new ListaVerificacoesBioma(owner, member));
			}
			return list;
		}

	}
	
}
		