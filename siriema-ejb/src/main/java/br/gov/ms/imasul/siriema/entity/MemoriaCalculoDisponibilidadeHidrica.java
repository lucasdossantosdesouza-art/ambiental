package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a memória de cálculo de uma Declaração de Uso na analise de Disponibilidade Hídrica.
 */
@Entity
@Table(name = "f_MemoriaCalculoDisponibilidadeHidrica")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.CHAR, length = 20)
@DiscriminatorValue(value = "mcdh")
public abstract class MemoriaCalculoDisponibilidadeHidrica extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Data de Criação da Memória de Cálculo.
	 */
	@SQLDate(message = "Data de Criação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;


	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEnvioFila;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRetornoFila;

	private Boolean statusFila;

	/**
	 * 
	 */
	@JoinColumn(name = "tecnico_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa tecnico;

	@Transient
	private StringBuilder logBuilder;

	@Transient
	private String logCalculo;
				
	/**
	 * 
	 */
	public Date getDataCriacao() {
		return this.dataCriacao;
	}

	/**
	 * 
	 */
	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
		
	/**
	 * 
	 */
	public Pessoa getTecnico() {
		return this.tecnico;
	}

	/**
	 * 
	 */
	public void setTecnico(Pessoa tecnico) {
		this.tecnico = tecnico;
	}

	public String getLogCalculo() {
		return logCalculo;
	}

	public void setLogCalculo(String logCalculo) {
		this.logCalculo = logCalculo;
	}

	public StringBuilder getLogBuilder() {
		if (logBuilder == null) {
			logBuilder = new StringBuilder();
		}
		return logBuilder;
	}

	public void setLogBuilder(StringBuilder logBuilder) {
		this.logBuilder = logBuilder;
	}

	public Date getDataEnvioFila() {
		return dataEnvioFila;
	}

	public void setDataEnvioFila(Date dataEnvioFila) {
		this.dataEnvioFila = dataEnvioFila;
	}

	public Date getDataRetornoFila() {
		return dataRetornoFila;
	}

	public void setDataRetornoFila(Date dataRetornoFila) {
		this.dataRetornoFila = dataRetornoFila;
	}

	public Boolean getStatusFila() {
		return statusFila;
	}

	public void setStatusFila(Boolean statusFila) {
		this.statusFila = statusFila;
	}


	public String getDataEnvioFilaFMT() {
		if (getDataEnvioFila() != null) {
			return DateUtil.format( getDataEnvioFila(), DateUtil.DEFAULT_DATETIME_FORMAT );
		}
		return "";
	}

	public String getDataRetornoFilaFMT() {
		if (getDataRetornoFila() != null) {
			return DateUtil.format( getDataRetornoFila(), DateUtil.DEFAULT_DATETIME_FORMAT );
		}
		return "";
	}

	public String getStatusFilaFMT(){
		if(getStatusFila() != null && getStatusFila()){
			return "Processado";
		}else if(getDataEnvioFila() != null ){
			return "Em fila de processamento";
		}else{
			return "Não enviado para fila de processamento";
		}
	}
}
		