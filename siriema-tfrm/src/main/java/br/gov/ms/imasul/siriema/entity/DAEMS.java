package br.gov.ms.imasul.siriema.entity;

import java.text.ParseException;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.SituacaoDAEMS;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa o Documento de Arrecadação Estadual (DAEMS).
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "DAEMS.findByNumeroDocumento", query = "SELECT a from DAEMS a WHERE a.numeroDocumento = :numeroDocumento"),										
})
@Table(name = "f_DAEMS")
public class DAEMS extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Código do Tributo do DAEMS.
	 */
	private Integer codigoTributo;
		
	/**
	 * Data de Vencimento do Tributo.
	 */
	@SQLDate(message = "Data de Vencimento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimento;
		
	/**
	 * Mês e Ano de Referência do DAEMS.
	 */
	private String mesAnoReferencia;
		
	/**
	 * Número de Documento do DAEMS.
	 */
	private String numeroDocumento;
		
	/**
	 * Identificação do Contribuinte do DAEMS.
	 */
	private String identificacaoContribuinte;
		
	/**
	 * Valor Principal do DAEMS.
	 */
	private Double valorPrincipal;
		
	/**
	 * Valor de Multa do DAEMS.
	 */
	private Double multa;
		
	/**
	 * Valor de Juros do DAEMS.
	 */
	private Double juros;
		
	/**
	 * Valor de Atualização Monetária do DAEMS.
	 */
	private Double atualizacaoMonetaria;
	
	/**
	 * Valor Total do DAEMS.
	 */
	private Double valorTotal;
		
	/**
	 * Data Prevista de Pagamento do DAEMS.
	 */
	@SQLDate(message = "Data Prevista de Pagamento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPagamento;
		
	/**
	 * Data que o pagamento do DAEMS foi realizado.
	 */
	@SQLDate(message = "Data de Realização do Pagamento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPagamentoRealizado;
		
	/**
	 * Valor pago do DAEMS.
	 */
	private Double valorPagamento;
		
	/**
	 * Identifica se o DAEMS está válido.
	 */
	private Boolean valido;
		
	/**
	 * Identifica a situação de pagamento do DAEMS.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	public SituacaoDAEMS situacao;
				
	@Transient
	private String codigoBarras;
	
	@Transient
	private String nomeContribuinte;
	
	@Transient
	private Boolean vencida;
	
	@Transient
	private String observacaoLinha1;

	@Transient
	private String observacaoLinha2;

	@Transient
	private String observacaoLinha3;

	@Transient
	private String observacaoLinha4;

	
	/**
	 * 
	 */
	public Integer getCodigoTributo() {
		return this.codigoTributo;
	}

	/**
	 * 
	 */
	public void setCodigoTributo(Integer codigoTributo) {
		this.codigoTributo = codigoTributo;
	}
		
	/**
	 * 
	 */
	public Date getDataVencimento() {
		return this.dataVencimento;
	}

	/**
	 * 
	 */
	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}
		
	/**
	 * 
	 */
	public String getMesAnoReferencia() {
		return this.mesAnoReferencia;
	}

	/**
	 * 
	 */
	public void setMesAnoReferencia(String mesAnoReferencia) {
		this.mesAnoReferencia = mesAnoReferencia;
	}
		
	/**
	 * 
	 */
	public String getNumeroDocumento() {
		return this.numeroDocumento;
	}

	/**
	 * 
	 */
	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}
		
	/**
	 * 
	 */
	public String getIdentificacaoContribuinte() {
		return this.identificacaoContribuinte;
	}

	/**
	 * 
	 */
	public void setIdentificacaoContribuinte(String identificacaoContribuinte) {
		this.identificacaoContribuinte = identificacaoContribuinte;
	}
		
	/**
	 * 
	 */
	public Double getValorPrincipal() {
		return this.valorPrincipal;
	}

	/**
	 * 
	 */
	public void setValorPrincipal(Double valorPrincipal) {
		this.valorPrincipal = valorPrincipal;
	}
		
	/**
	 * 
	 */
	public Double getMulta() {
		return this.multa;
	}

	/**
	 * 
	 */
	public void setMulta(Double multa) {
		this.multa = multa;
	}
		
	/**
	 * 
	 */
	public Double getJuros() {
		return this.juros;
	}

	/**
	 * 
	 */
	public void setJuros(Double juros) {
		this.juros = juros;
	}
		
	/**
	 * 
	 */
	public Double getAtualizacaoMonetaria() {
		return this.atualizacaoMonetaria;
	}

	/**
	 * 
	 */
	public void setAtualizacaoMonetaria(Double atualizacaoMonetaria) {
		this.atualizacaoMonetaria = atualizacaoMonetaria;
	}
		
	/**
	 * 
	 */
	public Date getDataPagamento() {
		return this.dataPagamento;
	}

	/**
	 * 
	 */
	public void setDataPagamento(Date dataPagamento) {
		this.dataPagamento = dataPagamento;
	}

	/**
	 * @return the codigoBarras
	 */
	public String getCodigoBarras() {
		return codigoBarras;
	}

	/**
	 * @param codigoBarras the codigoBarras to set
	 */
	public void setCodigoBarras(String codigoBarras) {
		this.codigoBarras = codigoBarras;
	}

	/**
	 * @return the nomeContribuinte
	 */
	public String getNomeContribuinte() {
		return nomeContribuinte;
	}

	/**
	 * @param nomeContribuinte the nomeContribuinte to set
	 */
	public void setNomeContribuinte(String nomeContribuinte) {
		this.nomeContribuinte = nomeContribuinte;
	}

	/**
	 * 
	 */
	public Double getValorTotal() {
		return this.valorTotal;
	}

	/**
	 * 
	 */
	public void setValorTotal(Double valorTotal) {
		this.valorTotal = valorTotal;
	}

	/**
	 * 
	 */
	public Date getDataPagamentoRealizado() {
		return this.dataPagamentoRealizado;
	}

	/**
	 * 
	 */
	public void setDataPagamentoRealizado(Date dataPagamentoRealizado) {
		this.dataPagamentoRealizado = dataPagamentoRealizado;
	}
		
	/**
	 * 
	 */
	public Double getValorPagamento() {
		return this.valorPagamento;
	}

	/**
	 * 
	 */
	public void setValorPagamento(Double valorPagamento) {
		this.valorPagamento = valorPagamento;
	}
		
	/**
	 * 
	 */
	public Boolean getValido() {
		return this.valido;
	}

	/**
	 * 
	 */
	public void setValido(Boolean valido) {
		this.valido = valido;
	}
		
	/**
	 * 
	 */
	public SituacaoDAEMS getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoDAEMS situacao) {
		this.situacao = situacao;
	}

	/**
	 * @return the vencida
	 * @throws ParseException 
	 */
	public Boolean getVencida() throws ParseException {
		if (getDataVencimento() != null
				&& DateUtil.today().after(getDataVencimento())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * @param vencida the vencida to set
	 */
	public void setVencida(Boolean vencida) {
		this.vencida = vencida;
	}

	/**
	 * @return the observacaoLinha1
	 */
	public String getObservacaoLinha1() {
		return observacaoLinha1;
	}

	/**
	 * @param observacaoLinha1 the observacaoLinha1 to set
	 */
	public void setObservacaoLinha1(String observacaoLinha1) {
		this.observacaoLinha1 = observacaoLinha1;
	}

	/**
	 * @return the observacaoLinha2
	 */
	public String getObservacaoLinha2() {
		return observacaoLinha2;
	}

	/**
	 * @param observacaoLinha2 the observacaoLinha2 to set
	 */
	public void setObservacaoLinha2(String observacaoLinha2) {
		this.observacaoLinha2 = observacaoLinha2;
	}

	/**
	 * @return the observacaoLinha3
	 */
	public String getObservacaoLinha3() {
		return observacaoLinha3;
	}

	/**
	 * @param observacaoLinha3 the observacaoLinha3 to set
	 */
	public void setObservacaoLinha3(String observacaoLinha3) {
		this.observacaoLinha3 = observacaoLinha3;
	}

	/**
	 * @return the observacaoLinha4
	 */
	public String getObservacaoLinha4() {
		return observacaoLinha4;
	}

	/**
	 * @param observacaoLinha4 the observacaoLinha4 to set
	 */
	public void setObservacaoLinha4(String observacaoLinha4) {
		this.observacaoLinha4 = observacaoLinha4;
	}

}
	