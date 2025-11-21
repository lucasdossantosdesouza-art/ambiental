package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TempoUso;

/**
 * Entidade que representa a Finalidade de Uso do tipo Consumo Humano.
 */
@Entity
@Table(name = "f_ConsumoHumano")
@DiscriminatorValue(value = "consu")
public class ConsumoHumano extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Período Previsto (anos) de Consumo. Deve ser preenchido quando Tempo de Uso = Temporário.
	 */
	private Integer periodoPrevisto;

	/**
	 * Município onde o Consumo é realizado.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
		
	/**
	 * Enum que representa o Tempo de Uso da Água para Consumo Humano.
	 */
	@Column(name = "tempoUso_id")
	@Enumerated(EnumType.ORDINAL)
	private TempoUso tempoUso;
		
	/**
	 * 
	 */
	public Integer getPeriodoPrevisto() {
		return this.periodoPrevisto;
	}

	/**
	 * 
	 */
	public void setPeriodoPrevisto(Integer periodoPrevisto) {
		this.periodoPrevisto = periodoPrevisto;
	}

	/**
	 * 
	 */
	public Municipio getMunicipio() {
		return this.municipio;
	}

	/**
	 * 
	 */
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}
		
	/**
	 * 
	 */
	public TempoUso getTempoUso() {
		return this.tempoUso;
	}

	/**
	 * 
	 */
	public void setTempoUso(TempoUso tempoUso) {
		this.tempoUso = tempoUso;
	}
		
	/**
	 * Referência de ConsumoHumano na associação PopulacaoAtendida.
	 */
	@OneToMany(mappedBy = "consumoHumano", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PopulacaoAtendida> populacaoAtendidas = new ArrayList<PopulacaoAtendida>();
	
	/**
	 * 
	 */
	public List<PopulacaoAtendida> getPopulacaoAtendidas() {
		return populacaoAtendidas;
	}

}