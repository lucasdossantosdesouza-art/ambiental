package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Itens de um Laudo de Constatação.
 */
@Entity
@Table(name = "f_ItemLaudoConstatacao")
@NamedQueries({
	@NamedQuery(name = "ItemLaudoConstatacao.findAllByLaudoConstatacao", query = "Select a1 From ItemLaudoConstatacao a1 Where a1.laudoConstatacao = :laudoConstatacao ORDER BY a1.numero ASC")
})
public class ItemLaudoConstatacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Número de identificação do Item.Esse número é gerado e atribuído automaticamente pelo sistema no momento da criação do Item.
	 */
	private Integer numero;
		
	/**
	 * Descritivo do Item.
	 */
	private String descritivo;
		
	/**
	 * Itens do Laudo.
	 */
	@JoinColumn(name = "laudoConstatacao_id")
	@ManyToOne(targetEntity = LaudoConstatacao.class)
	private LaudoConstatacao laudoConstatacao;
				
	/**
	 * 
	 */
	public Integer getNumero() {
		return this.numero;
	}

	/**
	 * 
	 */
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
		
	/**
	 * 
	 */
	public String getDescritivo() {
		return this.descritivo;
	}

	/**
	 * 
	 */
	public void setDescritivo(String descritivo) {
		this.descritivo = descritivo;
	}
		
	/**
	 * 
	 */
	public LaudoConstatacao getLaudoConstatacao() {
		return this.laudoConstatacao;
	}

	/**
	 * 
	 */
	public void setLaudoConstatacao(LaudoConstatacao laudoConstatacao) {
		this.laudoConstatacao = laudoConstatacao;
	}
					
}
		