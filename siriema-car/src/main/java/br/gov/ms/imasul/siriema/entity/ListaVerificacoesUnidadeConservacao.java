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
@Table(name = "f_ListaVerificacoesUnidadeConservacao")
@NamedQueries({
	@NamedQuery(name = "ListaVerificacoesUnidadeConservacao.findAllByListaVerificacoes", query = "Select a1 From ListaVerificacoesUnidadeConservacao a1 Where a1.listaVerificacoes = :listaVerificacoes")
})
public class ListaVerificacoesUnidadeConservacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	

	/**
	 * Entidade que representa as repostas da etapa Lista de Verificações da análise Técnica de CAR
	 */
	@JoinColumn(name = "listaVerificacoes_id")
	@ManyToOne(targetEntity = ListaVerificacoes.class)
	private ListaVerificacoes listaVerificacoes;
				
	/**
	 * 
	 */
	@JoinColumn(name = "unidadeConservacao_id")
	@ManyToOne(targetEntity = UnidadeConservacao.class)
	private UnidadeConservacao unidadeConservacao;
				
	/**
	 * 
	 */
	public ListaVerificacoesUnidadeConservacao() {
	}
	
	/**
	 * 
	 */
	public ListaVerificacoesUnidadeConservacao(ListaVerificacoes listaVerificacoes, UnidadeConservacao unidadeConservacao) {
		this.listaVerificacoes = listaVerificacoes;
		this.unidadeConservacao = unidadeConservacao;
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
	 * 
	 */
	public UnidadeConservacao getUnidadeConservacao() {
		return this.unidadeConservacao;
	}

	/**
	 * 
	 */
	public void setUnidadeConservacao(UnidadeConservacao unidadeConservacao) {
		this.unidadeConservacao = unidadeConservacao;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private ListaVerificacoes owner;
		private List<UnidadeConservacao> members;
		
		public CollectionBuilder owner(ListaVerificacoes owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<UnidadeConservacao> members) {
			this.members = members;
			return this;
		}
		
		public List<ListaVerificacoesUnidadeConservacao> build() {
			List<ListaVerificacoesUnidadeConservacao> list = new ArrayList<ListaVerificacoesUnidadeConservacao>();
			for (UnidadeConservacao member : this.members) {
				list.add(new ListaVerificacoesUnidadeConservacao(owner, member));
			}
			return list;
		}

	}
	
}
		