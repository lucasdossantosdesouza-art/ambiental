package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoBemApreendido;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Bens Apreendidos nas Fiscalizações ambientais realizadas no estado.
 */
@Entity
@Table(name = "f_BemApreendido")
@NamedQueries({
	@NamedQuery(name = "BemApreendido.findAll", query = "Select a1 From BemApreendido a1 Order By a1.id DESC"),
	@NamedQuery(name = "BemApreendido.findAllByTermoApreensaoParalisacao", query = "Select a1 From BemApreendido a1 Where a1.termoApreensaoParalisacao = :termoApreensaoParalisacao")
})
public class BemApreendido extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Quantidade do Bem Apreendido.
	 */
	private Double quantidade;
		
	/**
	 * Descrição do Bem Apreendido.
	 */
	private String descricao;
		
	/**
	 * Termo de Apreensão/Paralisação emitido na apreensão dos bens.
	 */
	@JoinColumn(name = "termoApreensaoParalisacao_id")
	@ManyToOne(targetEntity = TermoApreensaoParalisacao.class)
	private TermoApreensaoParalisacao termoApreensaoParalisacao;
				
	/**
	 * Tipo do Bem Apreendido.
	 */
	@Column(name = "tipoBemApreendido_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoBemApreendido tipoBemApreendido;

	private Double valorAvaliacao ;

	private String situacao ;

	@JoinColumn(name = "unidade_id")
	@ManyToOne(targetEntity = Unidade.class)
	private Unidade unidade;

	/**
	 * Entidade que representa as destinações realizadas nos Bens Apreendidos.
	 */
	@OneToMany(mappedBy = "bemApreendido", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<DestinacaoBemApreendido> destinacaoBemApreendidos = new ArrayList<DestinacaoBemApreendido>();

	/**
	 * 
	 */
	public Double getQuantidade() {
		return this.quantidade;
	}

	/**
	 * 
	 */
	public void setQuantidade(Double quantidade) {
		this.quantidade = quantidade;
	}
		
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
	/**
	 * 
	 */
	public TermoApreensaoParalisacao getTermoApreensaoParalisacao() {
		return this.termoApreensaoParalisacao;
	}

	/**
	 * 
	 */
	public void setTermoApreensaoParalisacao(TermoApreensaoParalisacao termoApreensaoParalisacao) {
		this.termoApreensaoParalisacao = termoApreensaoParalisacao;
	}
					
	/**
	 * 
	 */
	public TipoBemApreendido getTipoBemApreendido() {
		return this.tipoBemApreendido;
	}

	/**
	 * 
	 */
	public void setTipoBemApreendido(TipoBemApreendido tipoBemApreendido) {
		this.tipoBemApreendido = tipoBemApreendido;
	}
					
	/**
	 * 
	 */
	public List<DestinacaoBemApreendido> getDestinacaoBemApreendidos() {
		return destinacaoBemApreendidos;
	}

	public Double getValorAvaliacao() {
		return valorAvaliacao;
	}

	public void setValorAvaliacao(Double valorAvaliacao) {
		this.valorAvaliacao = valorAvaliacao;
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public Unidade getUnidade() {
		return unidade;
	}

	public void setUnidade(Unidade unidade) {
		this.unidade = unidade;
	}

	public void setDestinacaoBemApreendidos(List<DestinacaoBemApreendido> destinacaoBemApreendidos) {
		this.destinacaoBemApreendidos = destinacaoBemApreendidos;
	}
}
		