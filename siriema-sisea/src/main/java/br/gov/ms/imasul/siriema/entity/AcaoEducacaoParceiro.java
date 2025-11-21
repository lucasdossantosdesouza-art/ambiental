package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa um Parceiro de uma ação de Educação Ambiental
 */
@Entity
@Table(name = "f_AcaoEducacaoParceiro")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoParceiro.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoParceiro a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoParceiro extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome do Parceiro
	 */
	private String nome;
		
	/**
	 * Identifica os parceiros de uma Ação de Educação Ambiental.
	 */
	@JoinColumn(name = "acaoEducacao_id")
	@ManyToOne(targetEntity = AcaoEducacao.class)
	public AcaoEducacao acaoEducacao;
				
	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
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
					
}
		