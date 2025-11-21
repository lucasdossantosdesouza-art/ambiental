
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Extrações de Minério de uma Declaração da TFRM.
 */
@Entity
@Table(name = "f_DeclaracaoMinerio")
@NamedQueries({
	@NamedQuery(name = "DeclaracaoMinerio.findAllByDeclaracaoTFRM", query = "Select a1 From DeclaracaoMinerio a1 Where a1.declaracaoTFRM = :declaracaoTFRM ORDER BY a1.minerio.nome ASC")
})
public class DeclaracaoMinerio extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Quantidade de Minério Extraída e Destinada para Dentro do Estado.
	 */
	private Double quantidadeDentroEstado;
		
	/**
	 * Quantidade de Minério Extraída e Destinada para Fora do Estado.
	 */
	private Double quantidadeForaEstado;
		
	/**
	 * Entidade que representa uma Declaração da TFRM - Taxa de Controle, Acompanhamento e Fiscalização das Atividades de Pesquisa, Lavra, Extração, Transporte e de Aproveitamento de Recursos Minerários.
	 */
	@JoinColumn(name = "declaracaoTFRM_id")
	@ManyToOne(targetEntity = DeclaracaoTFRM.class)
	private DeclaracaoTFRM declaracaoTFRM;
				
	/**
	 * Entidade que representa os Minérios.
	 */
	@JoinColumn(name = "minerio_id")
	@ManyToOne(targetEntity = Minerio.class)
	private Minerio minerio;
				
	/**
	 * 
	 */
	public Double getQuantidadeDentroEstado() {
		return this.quantidadeDentroEstado;
	}

	/**
	 * 
	 */
	public void setQuantidadeDentroEstado(Double quantidadeDentroEstado) {
		this.quantidadeDentroEstado = quantidadeDentroEstado;
	}
		
	/**
	 * 
	 */
	public Double getQuantidadeForaEstado() {
		return this.quantidadeForaEstado;
	}

	/**
	 * 
	 */
	public void setQuantidadeForaEstado(Double quantidadeForaEstado) {
		this.quantidadeForaEstado = quantidadeForaEstado;
	}
		
	/**
	 * 
	 */
	public DeclaracaoTFRM getDeclaracaoTFRM() {
		return this.declaracaoTFRM;
	}

	/**
	 * 
	 */
	public void setDeclaracaoTFRM(DeclaracaoTFRM declaracaoTFRM) {
		this.declaracaoTFRM = declaracaoTFRM;
	}
					
	/**
	 * 
	 */
	public Minerio getMinerio() {
		return this.minerio;
	}

	/**
	 * 
	 */
	public void setMinerio(Minerio minerio) {
		this.minerio = minerio;
	}
					
}
		