
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * Entidade que representa Outras Finalidades de Uso.
 */
@Entity
@Table(name = "f_OutrasFinalidades")
@DiscriminatorValue(value="outra")
public class OutrasFinalidades extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Descrição da Atividade.
	 */
	private String descricao;
	
	/**
	 * Tipo de Tratamento utilizado no Efluente lançado no Ponto de Interferência.
	 */
	@JoinColumn(name = "tipoTratamento_id")
	@ManyToOne(targetEntity = TipoTratamentoEfluente.class)
	private TipoTratamentoEfluente tipoTratamento;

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

	public TipoTratamentoEfluente getTipoTratamento() {
		return tipoTratamento;
	}

	public void setTipoTratamento(TipoTratamentoEfluente tipoTratamento) {
		this.tipoTratamento = tipoTratamento;
	}

}
	