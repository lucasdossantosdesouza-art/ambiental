
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Arcos de Expansão englobados pelo Eixo de Desenvolvimento.
 */
@Entity
@Table(name = "f_EixoArco")
@NamedQueries({
	@NamedQuery(name = "EixoArco.findAllByEixoDesenvolvimento", query = "Select a1 From EixoArco a1 Where a1.eixoDesenvolvimento = :eixoDesenvolvimento"),
	@NamedQuery(name = "EixoArco.findAllByArcoExpansao", query = "SELECT ea FROM EixoArco ea WHERE ea.arcoExpansao = :arcoExpansao")
})
public class EixoArco extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa os Arcos de Expansão, definidos como os arranjos territoriais voltados à expansão da capacidade produtiva e que possuem determinada definição produtiva indutora e ações governamentais propostas (socioeconômicas e ecológicas).
	 */
	@JoinColumn(name = "arcoExpansao_id")
	@ManyToOne(targetEntity = ArcoExpansao.class)
	private ArcoExpansao arcoExpansao;
				
	/**
	 * Entidade que representa os Eixos de Desenvolvimento, definidos como os arranjos territoriais responsáveis pela organização espacial dos vetores de investimentos em determinada cadeia produtiva.
	 */
	@JoinColumn(name = "eixoDesenvolvimento_id")
	@ManyToOne(targetEntity = EixoDesenvolvimento.class)
	private EixoDesenvolvimento eixoDesenvolvimento;
				
	/**
	 * 
	 */
	public ArcoExpansao getArcoExpansao() {
		return this.arcoExpansao;
	}

	/**
	 * 
	 */
	public void setArcoExpansao(ArcoExpansao arcoExpansao) {
		this.arcoExpansao = arcoExpansao;
	}
					
	/**
	 * 
	 */
	public EixoDesenvolvimento getEixoDesenvolvimento() {
		return this.eixoDesenvolvimento;
	}

	/**
	 * 
	 */
	public void setEixoDesenvolvimento(EixoDesenvolvimento eixoDesenvolvimento) {
		this.eixoDesenvolvimento = eixoDesenvolvimento;
	}
					
}
		