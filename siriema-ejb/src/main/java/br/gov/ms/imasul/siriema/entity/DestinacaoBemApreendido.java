package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.TipoDestinacaoBem;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as destinações realizadas nos Bens Apreendidos.
 */
@Entity
@Table(name = "f_DestinacaoBemApreendido")
@NamedQueries({
	@NamedQuery(name = "DestinacaoBemApreendido.findAllByBemApreendido", query = "Select a1 From DestinacaoBemApreendido a1 Where a1.bemApreendido = :bemApreendido Order By a1.data DESC"),
	@NamedQuery(name = "DestinacaoBemApreendido.getOrderedList", query = "SELECT dest FROM DestinacaoBemApreendido dest ORDER BY dest.data DESC, dest.id DESC"),
	@NamedQuery(name = "DestinacaoBemApreendido.quantidadeByBemApreendido", query = "SELECT SUM(dest.quantidade) AS soma FROM DestinacaoBemApreendido dest WHERE dest.valida = true AND dest.bemApreendido = :bemApreendido")
})
public class DestinacaoBemApreendido extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Identifica a Destinação está válida.
	 */
	private Boolean valida;
		
	/**
	 * Quantidade doada do Bem Apreendido.
	 */
	private Double quantidade;
		
	/**
	 * Data de realização da Destinação.
	 */
	@SQLDate(message = "Data da Destinação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;
		
	/**
	 * Bem Apreendido que foi destinado.
	 */
	@JoinColumn(name = "bemApreendido_id")
	@ManyToOne(targetEntity = BemApreendido.class)
	private BemApreendido bemApreendido;
				
	/**
	 * Pessoa física ou jurídica que recebeu doação dos Bens Apreendidos.
	 */
	@JoinColumn(name = "donatario_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa donatario;
				
	/**
	 * Tipo da Destinação.
	 */
	@Column(name = "tipoDestinacao_id")
	@Enumerated(EnumType.ORDINAL)
	public TipoDestinacaoBem tipoDestinacao;
				
	/**
	 * 
	 */
	public Boolean getValida() {
		return this.valida;
	}

	/**
	 * 
	 */
	public void setValida(Boolean valida) {
		this.valida = valida;
	}
		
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
	public Date getData() {
		return this.data;
	}

	/**
	 * 
	 */
	public void setData(Date data) {
		this.data = data;
	}
		
	/**
	 * 
	 */
	public BemApreendido getBemApreendido() {
		return this.bemApreendido;
	}

	/**
	 * 
	 */
	public void setBemApreendido(BemApreendido bemApreendido) {
		this.bemApreendido = bemApreendido;
	}
					
	/**
	 * 
	 */
	public Pessoa getDonatario() {
		return this.donatario;
	}

	/**
	 * 
	 */
	public void setDonatario(Pessoa donatario) {
		this.donatario = donatario;
	}
					
	/**
	 * 
	 */
	public TipoDestinacaoBem getTipoDestinacao() {
		return this.tipoDestinacao;
	}

	/**
	 * 
	 */
	public void setTipoDestinacao(TipoDestinacaoBem tipoDestinacao) {
		this.tipoDestinacao = tipoDestinacao;
	}
					
}
		