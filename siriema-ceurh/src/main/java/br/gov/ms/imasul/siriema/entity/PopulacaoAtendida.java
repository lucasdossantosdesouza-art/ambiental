package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a associação População x Consumo x Tempo.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "PopulacaoAtendida.findAllByConsumoHumano", query = "SELECT a from PopulacaoAtendida a Where a.consumoHumano = :consumoHumano ORDER BY a.mesesAno ASC")	
})
@Table(name = "f_PopulacaoAtendida")
public class PopulacaoAtendida extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Consumo (l/hab. dia).
	 */
	private Double consumo;

	/**
	 * Quantidade de Pessoas atendidas.
	 */
	private Integer quantidadePessoas;

	/**
	 * Referência de ConsumoHumano na associação PopulacaoAtendida.
	 */
	@JoinColumn(name = "consumoHumano_id")
	@ManyToOne(targetEntity = ConsumoHumano.class)
	private ConsumoHumano consumoHumano;
		
	/**
	 * Meses do Ano em que a População apresenta aquele consumo.
	 */
	@Column(name = "mesesAno_id")
	@Enumerated(EnumType.ORDINAL)
	private MesesAno mesesAno;
		
	/**
	 * 
	 */
	public Double getConsumo() {
		return this.consumo;
	}

	/**
	 * 
	 */
	public void setConsumo(Double consumo) {
		this.consumo = consumo;
	}

	/**
	 * 
	 */
	public Integer getQuantidadePessoas() {
		return this.quantidadePessoas;
	}

	/**
	 * 
	 */
	public void setQuantidadePessoas(Integer quantidadePessoas) {
		this.quantidadePessoas = quantidadePessoas;
	}

	/**
	 * 
	 */
	public ConsumoHumano getConsumoHumano() {
		return this.consumoHumano;
	}

	/**
	 * 
	 */
	public void setConsumoHumano(ConsumoHumano consumoHumano) {
		this.consumoHumano = consumoHumano;
	}
		
	/**
	 * 
	 */
	public MesesAno getMesesAno() {
		return this.mesesAno;
	}

	/**
	 * 
	 */
	public void setMesesAno(MesesAno mesesAno) {
		this.mesesAno = mesesAno;
	}
		
}