package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.MargemLancamento;

/**
 * Entidade que representa um Ponto de Interferência do tipo Lançamento, Transporte e Disposição Final de Efluentes.
 */
@Entity
@Table(name = "f_Lancamento")
@DiscriminatorValue(value = "lanca")
public class Lancamento extends PontoInterferencia {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Boolean captarDeBarramento;
		
	/**
	 * 
	 */
	private Boolean barramentoMesmoRequerente;
		
	/**
	 * Nome do reservatório em que é realizado o barramento
	 */
	private String nomeReservatorio;
		
	/**
	 * 
	 */
	@JoinColumn(name = "durhBarramento_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	public DeclaracaoUso durhBarramento;
	
	/**
	 * Margem do Corpo D'água que o Ponto de Interferência está realizando o Lançamento.
	 */
	@Column(name = "margemLancamento_id")
	@Enumerated(EnumType.ORDINAL)
	private MargemLancamento margemLancamento;
	
	
	public MargemLancamento getMargemLancamento() {
		return this.margemLancamento;
	}
	 
	public void setMargemLancamento(MargemLancamento margemLancamento) {
		this.margemLancamento = margemLancamento;
	}

	public String getNomeReservatorio() {
		return nomeReservatorio;
	}

	public void setNomeReservatorio(String nomeReservatorio) {
		this.nomeReservatorio = nomeReservatorio;
	}

	public Boolean getBarramentoMesmoRequerente() {
		return barramentoMesmoRequerente;
	}

	public void setBarramentoMesmoRequerente(Boolean barramentoMesmoRequerente) {
		this.barramentoMesmoRequerente = barramentoMesmoRequerente;
	}

	public Boolean getCaptarDeBarramento() {
		return captarDeBarramento;
	}

	public void setCaptarDeBarramento(Boolean captarDeBarramento) {
		this.captarDeBarramento = captarDeBarramento;
	}

	public DeclaracaoUso getDurhBarramento() {
		return durhBarramento;
	}
	
	public void setDurhBarramento(DeclaracaoUso durhBarramento) {
		this.durhBarramento = durhBarramento;
	}
}